package com.miozira.services.microphone

import com.miozira.domain.session.SessionTimings
import kotlin.test.Test
import kotlin.test.assertEquals

class SpeechAttemptConfigTest {
    @Test
    fun defaultConfig_isVersioned_andUsesShortMemoryOnlyWindow() {
        val config = SpeechAttemptConfig()
        assertEquals("prototype-0.1-v2", config.version)
        assertEquals(4_000L, config.windowDurationMs)
        assertEquals(SessionTimings().turnMs, config.windowDurationMs)
        assertEquals(8, config.calibrationFrameCount)
    }
}
