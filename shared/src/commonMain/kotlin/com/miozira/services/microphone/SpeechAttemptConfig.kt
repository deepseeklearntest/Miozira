package com.miozira.services.microphone

data class SpeechAttemptConfig(
    val version: String = "prototype-0.1-v2",
    val windowDurationMs: Long = DEFAULT_WINDOW_DURATION_MS,
    val frameDurationMs: Int = 25,
    val noiseCalibrationMs: Long = 200L,
    val thresholdMargin: Double = 3.0,
    val minimumActiveDurationMs: Int = 250,
    val maximumSilenceGapMs: Int = 150,
) {
    init {
        require(windowDurationMs > 0)
        require(frameDurationMs in 20..40)
        require(noiseCalibrationMs >= frameDurationMs)
        require(thresholdMargin > 1.0)
        require(minimumActiveDurationMs >= frameDurationMs)
        require(maximumSilenceGapMs >= 0)
    }

    companion object {
        const val DEFAULT_WINDOW_DURATION_MS = 4_000L
    }

    val calibrationFrameCount: Int
        get() = (noiseCalibrationMs / frameDurationMs).toInt().coerceAtLeast(1)
}
