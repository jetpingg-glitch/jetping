package com.whitedns.whiteaesther.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class JetModeTest {
    @Test
    fun jetIsWholeDeviceAndAutomatic() {
        val jet = AppSettings(mode = EngineMode.PROXY, automaticCarrier = false).withJet()
        assertTrue(jet.jetSelected)
        assertEquals(EngineMode.TUN, jet.mode)
        assertTrue(jet.automaticCarrier)
    }

    @Test
    fun leavingJetGivesBackTheChosenMethodAndSplitRules() {
        val originalSplit = SplitTunnel(SplitTunnelMode.ONLY, setOf("com.example.game"))
        val original = AppSettings(automaticCarrier = false, splitTunnel = originalSplit)
        val vpn = original.withJet().withJet().withMode(EngineMode.TUN)
        assertFalse(vpn.jetSelected)
        assertFalse(vpn.automaticCarrier)
        assertEquals(originalSplit, vpn.splitTunnel)
    }

    @Test
    fun switchingToJetChangesRunningConnectionChoice() {
        val proxy = AppSettings(mode = EngineMode.PROXY, automaticCarrier = true)
        val jet = proxy.withJet()
        assertTrue(jet.connectionChoiceChanged(proxy))
    }

    @Test
    fun jetAlwaysUsesWholeDeviceSplitTunnel() {
        val limited = AppSettings(
            splitTunnel = SplitTunnel(SplitTunnelMode.ONLY, setOf("com.example.game")),
        )
        val jet = limited.withJet()
        assertEquals(SplitTunnel(), jet.splitTunnel)
        assertEquals(limited.splitTunnel, jet.withMode(EngineMode.TUN).splitTunnel)
    }
}
