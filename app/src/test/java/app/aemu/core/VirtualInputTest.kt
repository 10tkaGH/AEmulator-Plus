package app.aemu.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class VirtualInputTest {
    @Test fun touchpadEmitsEventsAndSuppressesUnchangedContacts() {
        val pad = TouchpadProtocol()
        val contact = listOf(TouchpadProtocol.Contact(1, 100, 200))
        val first = pad.frame(contact, 1L)
        assertTrue(first.isNotEmpty())
        assertEquals(0, pad.frame(contact, 2L).size)
        assertTrue(pad.frame(emptyList(), 3L).isNotEmpty())
    }

    @Test fun keyboardModifierIsReleasedAfterNextKey() {
        val events = mutableListOf<Pair<Int, Boolean>>()
        val keyboard = KeyboardLatch { code, down -> events += code to down }
        keyboard.tapModifier(VirtualKeys.SHIFT)
        keyboard.down(30)
        keyboard.up(30)
        assertEquals(
            listOf(VirtualKeys.SHIFT to true, 30 to true, 30 to false, VirtualKeys.SHIFT to false),
            events
        )
        assertTrue(keyboard.latchedModifiers.isEmpty())
    }

    @Test fun stylusHoverCanEnterAndLeaveRange() {
        val pen = SPenProtocol()
        assertTrue(pen.hover(100, 200, false, 1L).isNotEmpty())
        assertTrue(pen.frame(emptyList(), false, 2L).isNotEmpty())
        assertTrue(pen.frame(emptyList(), false, 3L).isEmpty())
    }
}
