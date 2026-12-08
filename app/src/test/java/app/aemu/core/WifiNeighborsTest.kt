package app.aemu.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WifiNeighborsTest {
    @Test fun signalBarsMapToStableRssiValues() {
        assertEquals(-84, WifiEmu.rssiFor(1))
        assertEquals(-74, WifiEmu.rssiFor(2))
        assertEquals(-63, WifiEmu.rssiFor(3))
        assertEquals(-48, WifiEmu.rssiFor(4))
        assertEquals(-84, WifiEmu.rssiFor(0))
        assertEquals(-48, WifiEmu.rssiFor(99))
    }

    @Test fun ssidIsLimitedToGuestByteBudget() {
        val ssid = WifiEmu.cleanSsid("A".repeat(80))
        assertEquals(32, ssid.length)
        assertTrue(WifiEmu.cleanSsid("Home\u0000WiFi").contains("Home"))
    }
}
