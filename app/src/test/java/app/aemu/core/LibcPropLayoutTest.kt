package app.aemu.core

import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LibcPropLayoutTest {
    /**
     * Minimal synthetic ELF32/i386 image containing the two instructions the layout detector needs:
     * load the serial from [base+0x80], then form the value pointer at [base+0x84].
     */
    private fun libc(): ByteArray {
        val data = ByteArray(0x3c8)
        val b = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN)
        data[0] = 0x7f
        data[1] = 'E'.code.toByte()
        data[2] = 'L'.code.toByte()
        data[3] = 'F'.code.toByte()
        b.put(4, 1) // ELFCLASS32
        b.put(5, 1) // little endian
        b.putShort(18, 3) // EM_386

        val code = byteArrayOf(
            0x8b.toByte(), 0x85.toByte(), 0x80.toByte(), 0, 0, 0, // mov eax, [ebp+0x80]
            0x8d.toByte(), 0x85.toByte(), 0x84.toByte(), 0, 0, 0  // lea eax, [ebp+0x84]
        )
        code.copyInto(data, 0x100)

        val strings = "\u0000__system_property_read_compat\u0000".toByteArray(Charsets.ISO_8859_1)
        strings.copyInto(data, 0x1c0)
        // One Elf32_Sym after the mandatory null symbol.
        b.putInt(0x190, 1)
        b.putInt(0x194, 0x1000)
        b.putInt(0x198, code.size)
        b.putShort(0x19e, 1)

        val shoff = 0x300
        b.putInt(32, shoff)
        b.putShort(46, 40)
        b.putShort(48, 5)
        fun section(index: Int, type: Int, address: Int, offset: Int, size: Int, link: Int = 0) {
            val o = shoff + index * 40
            b.putInt(o + 4, type)
            b.putInt(o + 12, address)
            b.putInt(o + 16, offset)
            b.putInt(o + 20, size)
            b.putInt(o + 24, link)
        }
        section(1, 1, 0x1000, 0x100, 0x80) // SHT_PROGBITS / executable code
        section(2, 2, 0, 0x180, 0x20, 3)   // SHT_SYMTAB -> section 3
        section(3, 3, 0, 0x1c0, strings.size)
        section(4, 3, 0, 0x240, 1)         // unused section-name string table
        return data
    }

    @Test fun androidX86LibcReadsTheSerialAt0x80() {
        assertEquals(0x80, LibcPropLayout.serialOffset(libc()))
    }

    @Test fun notElf32X86IsUnknown() {
        assertNull(LibcPropLayout.serialOffset(ByteArray(0)))
        assertNull(LibcPropLayout.serialOffset(ByteArray(4096)))
        val arm = libc().also { it[18] = 40 }
        assertNull(LibcPropLayout.serialOffset(arm))
    }

    @Test fun treeWithoutLibcKeepsTheClassicLayout() {
        val root = Files.createTempDirectory("libcprop").toFile()
        assertEquals(LibcPropLayout.CLASSIC_NAME_MAX, LibcPropLayout.nameMaxFor(root))
        File(root, "system/lib").mkdirs()
        File(root, "system/lib/libc.so").writeBytes(libc())
        assertEquals(0x80, LibcPropLayout.nameMaxFor(root))
    }

    /** what __system_property_find_compat + read_compat do: TOC at 0x20, serial at [serial], value after it */
    private fun compatGet(f: File, serial: Int, name: String): String? {
        val b = ByteBuffer.wrap(f.readBytes()).order(ByteOrder.LITTLE_ENDIAN)
        for (i in 0 until b.getInt(0)) {
            val e = b.getInt(0x20 + i * 4)
            if ((e ushr 24) != name.length) continue
            val off = e and 0xffffff
            if (String(ByteArray(name.length) { b.get(off + it) }) != name) continue
            val len = b.getInt(off + serial) ushr 24
            assertTrue("length byte $len would overflow property_get's 92-byte buffer", len < 92)
            return String(ByteArray(len) { b.get(off + serial + 4 + it) })
        }
        return null
    }

    @Test fun areaFollowsTheDetectedLayout() {
        val f = File.createTempFile("props", ".area")
        PropArea.create(f, 22, 0x80).use { a ->
            for (i in 0 until 130) assertTrue(a.put("ro.test.key$i", "value$i"))
            assertTrue(a.put("ro.kernel.qemu", "1"))
        }
        assertEquals("1", compatGet(f, 0x80, "ro.kernel.qemu"))
        assertEquals("value77", compatGet(f, 0x80, "ro.test.key77"))
        PropArea.open(f)!!.use { a ->
            assertEquals("1", a.get("ro.kernel.qemu"))
            assertEquals(131, a.count)
            assertTrue(a.put("ro.kernel.qemu", "0"))
            assertEquals("0", a.get("ro.kernel.qemu"))
        }
        assertEquals("0", compatGet(f, 0x80, "ro.kernel.qemu"))
    }

    @Test fun classicAreaIsUnchanged() {
        val f = File.createTempFile("props", ".area")
        PropArea.create(f, 22).use { a -> assertTrue(a.put("ro.kernel.qemu", "1")) }
        assertEquals("1", compatGet(f, 32, "ro.kernel.qemu"))
        val b = ByteBuffer.wrap(f.readBytes()).order(ByteOrder.LITTLE_ENDIAN)
        assertEquals(0, b.getInt(PropArea.V1_LAYOUT_MARK_AT))
        assertNotNull(PropArea.open(f))
    }
}
