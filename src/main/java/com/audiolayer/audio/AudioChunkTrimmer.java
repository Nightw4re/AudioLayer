package com.audiolayer.audio;

final class AudioChunkTrimmer {
    private AudioChunkTrimmer() {
    }

    static short[] trimToLoopBoundary(short[] pcm, int channels, int sampleRate, float remainingSeconds) {
        if (remainingSeconds == Float.MAX_VALUE || remainingSeconds <= 0f) {
            return pcm;
        }
        int maxSamplesPerChannel = Math.max(1, (int) Math.ceil(remainingSeconds * sampleRate));
        int maxSamples = maxSamplesPerChannel * channels;
        if (pcm.length <= maxSamples) {
            return pcm;
        }
        short[] trimmed = new short[maxSamples];
        System.arraycopy(pcm, 0, trimmed, 0, maxSamples);
        return trimmed;
    }
}
