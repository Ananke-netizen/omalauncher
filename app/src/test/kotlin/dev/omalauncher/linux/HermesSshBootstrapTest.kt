package dev.omalauncher.linux

import org.junit.Assert.assertTrue
import org.junit.Test

class HermesSshBootstrapTest {
    @Test
    fun scriptUsesThePiHostAndOneTimeKeyAuthorization() {
        val script = hermesSshScript("pi.tail123202.ts.net", "erebus")
        assertTrue(script.contains("HostName %s"))
        assertTrue(script.contains("'pi.tail123202.ts.net' 'erebus'"))
        assertTrue(script.contains("User %s"))
        assertTrue(script.contains("~/.ssh/id_ed25519"))
        assertTrue(script.contains("~/.ssh/authorized_keys"))
        assertTrue(script.contains("cat ~/.ssh/id_ed25519.pub"))
    }
}
