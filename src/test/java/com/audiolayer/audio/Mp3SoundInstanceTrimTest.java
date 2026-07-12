package com.audiolayer.audio;

import com.audiolayer.testsupport.TestAssertions;

public final class Mp3SoundInstanceTrimTest {
    public static void run() {
        short[] pcm = new short[400];

        // 100 stereo samples = 200 shorts kept
        short[] trimmed = AudioChunkTrimmer.trimToLoopBoundary(pcm, 2, 100, 1f);
        TestAssertions.assertEquals(200, trimmed.length);

        // exact fit should not allocate a new array
        short[] exact = new short[200];
        TestAssertions.assertTrue(exact == AudioChunkTrimmer.trimToLoopBoundary(exact, 2, 100, 1f));

        // zero or infinite remaining time means "do not trim"
        TestAssertions.assertTrue(pcm == AudioChunkTrimmer.trimToLoopBoundary(pcm, 2, 100, 0f));
        TestAssertions.assertTrue(pcm == AudioChunkTrimmer.trimToLoopBoundary(pcm, 2, 100, Float.MAX_VALUE));

        // tiny remaining duration still keeps at least one sample per channel
        short[] tiny = AudioChunkTrimmer.trimToLoopBoundary(pcm, 2, 100, 0.001f);
        TestAssertions.assertEquals(2, tiny.length);
    }
}
