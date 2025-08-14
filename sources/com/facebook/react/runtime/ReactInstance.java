package com.facebook.react.runtime;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.soloader.SoLoader;

abstract class ReactInstance {
    private static volatile boolean sIsLibraryLoaded;

    @DoNotStrip
    private static native JSTimerExecutor createJSTimerExecutor();

    static {
        loadLibraryIfNeeded();
    }

    private static synchronized void loadLibraryIfNeeded() {
        synchronized (ReactInstance.class) {
            if (!sIsLibraryLoaded) {
                SoLoader.loadLibrary("rninstance");
                sIsLibraryLoaded = true;
            }
        }
    }
}
