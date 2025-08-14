package org.wonday.orientation;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.HashMap;
import java.util.Map;

public class OrientationModule extends ReactContextBaseJavaModule implements OrientationListeners {
    final ReactApplicationContext ctx;
    private boolean isLocked = false;
    /* access modifiers changed from: private */
    public String lastDeviceOrientationValue = "";
    /* access modifiers changed from: private */
    public String lastOrientationValue = "";
    final OrientationEventListener mOrientationListener;
    final BroadcastReceiver mReceiver;

    @ReactMethod
    public void addListener(String str) {
    }

    public String getName() {
        return "Orientation";
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }

    public OrientationModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.ctx = reactApplicationContext;
        AnonymousClass1 r0 = new OrientationEventListener(reactApplicationContext, 2) {
            public void onOrientationChanged(int i) {
                FLog.d("ReactNative", "DeviceOrientation changed to " + i);
                String r0 = OrientationModule.this.lastDeviceOrientationValue;
                if (i == -1) {
                    r0 = "UNKNOWN";
                } else if (i > 355 || i < 5) {
                    r0 = "PORTRAIT";
                } else if (i > 85 && i < 95) {
                    r0 = "LANDSCAPE-RIGHT";
                } else if (i > 175 && i < 185) {
                    r0 = "PORTRAIT-UPSIDEDOWN";
                } else if (i > 265 && i < 275) {
                    r0 = "LANDSCAPE-LEFT";
                }
                Class cls = DeviceEventManagerModule.RCTDeviceEventEmitter.class;
                if (!OrientationModule.this.lastDeviceOrientationValue.equals(r0)) {
                    OrientationModule.this.lastDeviceOrientationValue = r0;
                    WritableMap createMap = Arguments.createMap();
                    createMap.putString("deviceOrientation", r0);
                    if (OrientationModule.this.ctx.hasActiveCatalystInstance()) {
                        ((DeviceEventManagerModule.RCTDeviceEventEmitter) OrientationModule.this.ctx.getJSModule(cls)).emit("deviceOrientationDidChange", createMap);
                    }
                }
                String r5 = OrientationModule.this.getCurrentOrientation();
                if (!OrientationModule.this.lastOrientationValue.equals(r5)) {
                    OrientationModule.this.lastOrientationValue = r5;
                    FLog.d("ReactNative", "Orientation changed to " + r5);
                    WritableMap createMap2 = Arguments.createMap();
                    createMap2.putString("orientation", r5);
                    if (OrientationModule.this.ctx.hasActiveCatalystInstance()) {
                        ((DeviceEventManagerModule.RCTDeviceEventEmitter) OrientationModule.this.ctx.getJSModule(cls)).emit("orientationDidChange", createMap2);
                    }
                }
            }
        };
        this.mOrientationListener = r0;
        if (r0.canDetectOrientation()) {
            FLog.d("ReactNative", "orientation detect enabled.");
            r0.enable();
        } else {
            FLog.d("ReactNative", "orientation detect disabled.");
            r0.disable();
        }
        this.mReceiver = new BroadcastReceiver() {
            public void onReceive(Context context, Intent intent) {
                String r2 = OrientationModule.this.getCurrentOrientation();
                OrientationModule.this.lastOrientationValue = r2;
                FLog.d("ReactNative", "Orientation changed to " + r2);
                WritableMap createMap = Arguments.createMap();
                createMap.putString("orientation", r2);
                if (OrientationModule.this.ctx.hasActiveCatalystInstance()) {
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) OrientationModule.this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("orientationDidChange", createMap);
                }
            }
        };
        OrientationActivityLifecycle.getInstance().registerListeners(this);
    }

    /* access modifiers changed from: private */
    public String getCurrentOrientation() {
        int rotation = ((WindowManager) getReactApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return "PORTRAIT";
        }
        if (rotation == 1) {
            return "LANDSCAPE-LEFT";
        }
        if (rotation != 2) {
            return rotation != 3 ? "UNKNOWN" : "LANDSCAPE-RIGHT";
        }
        return "PORTRAIT-UPSIDEDOWN";
    }

    @ReactMethod
    public void getOrientation(Callback callback) {
        callback.invoke(getCurrentOrientation());
    }

    @ReactMethod
    public void getDeviceOrientation(Callback callback) {
        callback.invoke(this.lastDeviceOrientationValue);
    }

    @ReactMethod
    public void lockToPortrait() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(1);
            this.isLocked = true;
            this.lastOrientationValue = "PORTRAIT";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            Class cls = DeviceEventManagerModule.RCTDeviceEventEmitter.class;
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void lockToPortraitUpsideDown() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(9);
            this.isLocked = true;
            this.lastOrientationValue = "PORTRAIT-UPSIDEDOWN";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            Class cls = DeviceEventManagerModule.RCTDeviceEventEmitter.class;
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void lockToLandscape() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(6);
            this.isLocked = true;
            this.lastOrientationValue = "LANDSCAPE-LEFT";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            Class cls = DeviceEventManagerModule.RCTDeviceEventEmitter.class;
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void lockToLandscapeLeft() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(0);
            this.isLocked = true;
            this.lastOrientationValue = "LANDSCAPE-LEFT";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            Class cls = DeviceEventManagerModule.RCTDeviceEventEmitter.class;
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void lockToLandscapeRight() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(8);
            this.isLocked = true;
            this.lastOrientationValue = "LANDSCAPE-RIGHT";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            Class cls = DeviceEventManagerModule.RCTDeviceEventEmitter.class;
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void unlockAllOrientations() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(4);
            this.isLocked = false;
            this.lastOrientationValue = this.lastDeviceOrientationValue;
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            Class cls = DeviceEventManagerModule.RCTDeviceEventEmitter.class;
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", "UNKNOWN");
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(cls)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void getAutoRotateState(Callback callback) {
        boolean z = false;
        if (Settings.System.getInt(this.ctx.getContentResolver(), "accelerometer_rotation", 0) == 1) {
            z = true;
        }
        callback.invoke(Boolean.valueOf(z));
    }

    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("initialOrientation", getCurrentOrientation());
        return hashMap;
    }

    public void start() {
        FLog.i("ReactNative", "orientation detect enabled.");
        this.mOrientationListener.enable();
        this.ctx.registerReceiver(this.mReceiver, new IntentFilter("onConfigurationChanged"));
    }

    public void stop() {
        FLog.d("ReactNative", "orientation detect disabled.");
        this.mOrientationListener.disable();
        try {
            this.ctx.unregisterReceiver(this.mReceiver);
        } catch (IllegalArgumentException e) {
            FLog.w("ReactNative", "Receiver already unregistered", (Throwable) e);
        }
    }

    public void release() {
        FLog.d("ReactNative", "orientation detect disabled.");
        this.mOrientationListener.disable();
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            try {
                currentActivity.unregisterReceiver(this.mReceiver);
            } catch (IllegalArgumentException e) {
                FLog.w("ReactNative", "Receiver already unregistered", (Throwable) e);
            }
        }
    }
}
