package app.aemu.core

import android.os.Environment
import java.io.File
import java.nio.file.Files

/**
 * Internal storage/AemuCold/firmware: firmware files dropped there show up in the library for one-tap import.
 * Same folder as "AemuCold" (the shared storage is case-insensitive), next to the systems' memory cards.
 */
object FirmwareFolder {
    private val EXT = Regex("""(?i).*\.(zip|7z|rar|tar|md5|tgz|gz|xz|bz2|tbz2?|lz4|br|img|win|ext4|pac|ftf|sin|bin|iso|yaffs2|rfs|simg|ozip|ofp|kdz|dz)$""")

    val dir: File get() = File(Environment.getExternalStorageDirectory(), "AemuCold/firmware")

    /** Firmware files, newest first; empty when there is no all-files access. */
    fun list(): List<File> = runCatching {
        if (!Environment.isExternalStorageManager()) return emptyList()
        val legacy = File(Environment.getExternalStorageDirectory(), "aemulator/firmware")
        if (!dir.exists() && legacy.isDirectory) {
            runCatching { dir.parentFile?.mkdirs(); Files.move(legacy.toPath(), dir.toPath()) }
        }
        dir.mkdirs()
        (dir.listFiles().orEmpty() + legacy.listFiles().orEmpty()).distinctBy { it.absolutePath }
            .filter { it.isFile && it.length() > 1_000_000 && EXT.matches(it.name) }
            .sortedByDescending { it.lastModified() }
    }.getOrDefault(emptyList())
}
