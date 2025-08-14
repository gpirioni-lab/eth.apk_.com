package im.status.ethereum.module;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import statusgo.SignalHandler;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
public final class StatusModule extends ReactContextBaseJavaModule implements LifecycleEventListener, SignalHandler {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG = "StatusModule";
    /* access modifiers changed from: private */
    public static StatusModule module;
    private boolean background;
    private final ReactApplicationContext reactContext;
    private final boolean rootedDevice;
    private final Utils utils;

    public String getName() {
        return "Status";
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StatusModule(ReactApplicationContext reactApplicationContext, boolean z) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.rootedDevice = z;
        this.utils = new Utils(reactApplicationContext);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    /* compiled from: StatusModule.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StatusModule getInstance() {
            return StatusModule.module;
        }
    }

    public void onHostResume() {
        module = this;
        this.background = false;
        Statusgo.setMobileSignalHandler(this);
    }

    public void onHostPause() {
        this.background = true;
    }

    public void onHostDestroy() {
        Log.d(TAG, "******************* ON HOST DESTROY *************************");
    }

    public void handleSignal(String str) {
        Intrinsics.checkNotNullParameter(str, "jsonEventString");
        WritableMap createMap = Arguments.createMap();
        createMap.putString("jsonEvent", str);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("gethEvent", createMap);
    }

    @ReactMethod
    public final void closeApplication() {
        System.exit(0);
    }

    @ReactMethod
    public final void connectionChange(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "type");
        Log.d(TAG, "ConnectionChange: " + str + ", is expensive " + z);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str);
        jSONObject.put("expensive", z);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequest("ConnectionChangeV2", jSONObject2, new StatusModule$connectionChange$1(jSONObject2));
    }

    @ReactMethod
    public final void appStateChange(String str) {
        Intrinsics.checkNotNullParameter(str, "state");
        Log.d(TAG, "AppStateChange: " + str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", str);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequest("AppStateChangeV2", jSONObject2, new StatusModule$appStateChange$1(jSONObject2));
    }

    @ReactMethod
    public final void startLocalNotifications() {
        Log.d(TAG, "startLocalNotifications");
        StatusBackendClient.Companion.executeStatusGoRequest("StartLocalNotifications", "", StatusModule$startLocalNotifications$1.INSTANCE);
    }

    @ReactMethod
    public final void getNodeConfig(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("GetNodeConfig", "", StatusModule$getNodeConfig$1.INSTANCE, callback);
    }

    @ReactMethod
    public final void intendedPanic(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        StatusBackendClient.Companion.executeStatusGoRequest("IntendedPanic", str, new StatusModule$intendedPanic$1(str));
    }

    @ReactMethod
    public final void addCentralizedMetric(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("AddCentralizedMetric", str, new StatusModule$addCentralizedMetric$1(str), callback);
    }

    @ReactMethod
    public final void toggleCentralizedMetrics(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("ToggleCentralizedMetrics", str, new StatusModule$toggleCentralizedMetrics$1(str), callback);
    }

    @ReactMethod
    public final void deleteImportedKey(String str, String str2, String str3, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "keyUID");
        Intrinsics.checkNotNullParameter(str2, "address");
        Intrinsics.checkNotNullParameter(str3, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String keyStorePath = this.utils.getKeyStorePath(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("address", str2);
        jSONObject.put("password", str3);
        jSONObject.put("keyStoreDir", keyStorePath);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("DeleteImportedKeyV2", jSONObject2, new StatusModule$deleteImportedKey$1(jSONObject2), callback);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String fleets() {
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("Fleets", "", StatusModule$fleets$1.INSTANCE);
    }

    public Map<String, Object> getConstants() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("is24Hour", Boolean.valueOf(this.utils.is24Hour())), TuplesKt.to("model", Build.MODEL), TuplesKt.to("brand", Build.BRAND), TuplesKt.to("buildId", Build.ID), TuplesKt.to("deviceId", Build.BOARD));
    }

    @ReactMethod
    public final void isDeviceRooted(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(Boolean.valueOf(this.rootedDevice));
    }

    @ReactMethod
    public final void deactivateKeepAwake() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new StatusModule$$ExternalSyntheticLambda0(currentActivity));
        }
    }

    /* access modifiers changed from: private */
    public static final void deactivateKeepAwake$lambda$3(Activity activity) {
        activity.getWindow().clearFlags(128);
    }
}
