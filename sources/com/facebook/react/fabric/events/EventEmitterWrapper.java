package com.facebook.react.fabric.events;

import android.annotation.SuppressLint;
import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.FabricSoLoader;

@DoNotStrip
@SuppressLint({"MissingNativeLoadLibrary"})
public class EventEmitterWrapper {
    @DoNotStrip
    private final HybridData mHybridData;

    private native void dispatchEvent(String str, NativeMap nativeMap, int i);

    private native void dispatchUniqueEvent(String str, NativeMap nativeMap);

    static {
        FabricSoLoader.staticInit();
    }

    @DoNotStrip
    private EventEmitterWrapper(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public synchronized void dispatch(String str, WritableMap writableMap, int i) {
        if (isValid()) {
            dispatchEvent(str, (NativeMap) writableMap, i);
        }
    }

    public synchronized void dispatchUnique(String str, WritableMap writableMap) {
        if (isValid()) {
            dispatchUniqueEvent(str, (NativeMap) writableMap);
        }
    }

    public synchronized void destroy() {
        HybridData hybridData = this.mHybridData;
        if (hybridData != null) {
            hybridData.resetNative();
        }
    }

    private boolean isValid() {
        HybridData hybridData = this.mHybridData;
        if (hybridData != null) {
            return hybridData.isValid();
        }
        return false;
    }
}
