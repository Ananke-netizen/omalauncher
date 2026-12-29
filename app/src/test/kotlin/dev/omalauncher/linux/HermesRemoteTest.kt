package dev.omalauncher.linux

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HermesRemoteTest {
    private val remote = AGENTS.first { it.bin == HERMES_REMOTE_BIN }

    @Test
    fun remoteAgentUsesTheHeadlessWrapper() {
        assertTrue(remote.remote)
        assertEquals("", remote.pkg)
        assertEquals("$HERMES_REMOTE_BIN -q 'fix the build'", agentInvocation(remote.bin, "fix the build"))
        assertFalse(AGENTS.first { it.bin == "claude" }.remote)
    }

    @Test
    fun wrapperHasTheShebangAtColumnZeroAndUsesHermesDelivery() {
        assertTrue(HERMES_WRAPPER.startsWith("#!/bin/bash\n"))
        assertTrue(HERMES_WRAPPER.contains("BatchMode=yes"))
        assertTrue(HERMES_WRAPPER.contains("omalauncher-ask.sh"))
        assertTrue(HERMES_WRAPPER.contains("HERMES_SSH_HOST"))
        assertTrue(HERMES_WRAPPER.contains("setsid"))
        assertTrue(HERMES_WRAPPER.contains("sent to Hermes"))
        assertFalse(HERMES_WRAPPER.lines().any { it.startsWith("export PATH=") })
    }
}
