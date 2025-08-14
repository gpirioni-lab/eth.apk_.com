package com.facebook.fbreact.specs;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

public abstract class NativeAnimationsDebugModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "AnimationsDebugModule";

    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void startRecordingFps();

    @DoNotStrip
    @ReactMethod
    public abstract void stopRecordingFps(double d);

    public NativeAnimationsDebugModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }
}
