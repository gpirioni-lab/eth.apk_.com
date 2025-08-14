package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.soloader.SoLoader;

public abstract class JSEngineInstance {
    @DoNotStrip
    private final HybridData mHybridData;

    static {
        SoLoader.loadLibrary("rninstance");
    }

    protected JSEngineInstance(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
