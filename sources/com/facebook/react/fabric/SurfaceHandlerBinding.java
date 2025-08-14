package com.facebook.react.fabric;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.interfaces.fabric.SurfaceHandler;

public class SurfaceHandlerBinding implements SurfaceHandler {
    @DoNotStrip
    private final HybridData mHybridData;

    private native String getModuleNameNative();

    private native int getSurfaceIdNative();

    private static native HybridData initHybrid(int i, String str);

    private native boolean isRunningNative();

    private native void setDisplayModeNative(int i);

    private native void setLayoutConstraintsNative(float f, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2, float f7);

    private native void setPropsNative(NativeMap nativeMap);

    private native void setSurfaceIdNative(int i);

    private native void startNative();

    private native void stopNative();

    static {
        FabricSoLoader.staticInit();
    }

    public int getSurfaceId() {
        return getSurfaceIdNative();
    }

    public void setSurfaceId(int i) {
        setSurfaceIdNative(i);
    }

    public String getModuleName() {
        return getModuleNameNative();
    }

    public void start() {
        startNative();
    }

    public void stop() {
        stopNative();
    }

    public boolean isRunning() {
        return isRunningNative();
    }

    public void setMountable(boolean z) {
        setDisplayModeNative(z ^ true ? 1 : 0);
    }
}
