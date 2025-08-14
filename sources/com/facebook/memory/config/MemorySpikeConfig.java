package com.facebook.memory.config;

/* compiled from: MemorySpikeConfig.kt */
public final class MemorySpikeConfig {
    public static final MemorySpikeConfig INSTANCE = new MemorySpikeConfig();
    private static boolean _avoidObjectsHashCode;

    private MemorySpikeConfig() {
    }

    public static final boolean avoidObjectsHashCode() {
        return _avoidObjectsHashCode;
    }
}
