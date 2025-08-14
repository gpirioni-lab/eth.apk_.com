package com.swmansion.reanimated.nativeProxy;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;

@DoNotStrip
public class KeyboardEventDataUpdater {
    @DoNotStrip
    private final HybridData mHybridData;

    public native void keyboardEventDataUpdater(int i, int i2);

    @DoNotStrip
    private KeyboardEventDataUpdater(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
