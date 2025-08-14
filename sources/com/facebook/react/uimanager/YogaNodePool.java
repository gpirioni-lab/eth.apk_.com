package com.facebook.react.uimanager;

import com.facebook.react.common.ClearableSynchronizedPool;

public abstract class YogaNodePool {
    private static final Object sInitLock = new Object();
    private static ClearableSynchronizedPool sPool;

    public static ClearableSynchronizedPool get() {
        ClearableSynchronizedPool clearableSynchronizedPool;
        ClearableSynchronizedPool clearableSynchronizedPool2 = sPool;
        if (clearableSynchronizedPool2 != null) {
            return clearableSynchronizedPool2;
        }
        synchronized (sInitLock) {
            if (sPool == null) {
                sPool = new ClearableSynchronizedPool(1024);
            }
            clearableSynchronizedPool = sPool;
        }
        return clearableSynchronizedPool;
    }
}
