package im.status.ethereum.module;

import android.app.Activity;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.uimanager.UIManagerModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UIHelper.kt */
public final class UIHelper extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG = "UIHelper";
    private final ReactApplicationContext reactContext;

    /* compiled from: UIHelper.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public String getName() {
        return TAG;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UIHelper(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    @ReactMethod
    public final void setSoftInputMode(int i) {
        Log.d(TAG, "setSoftInputMode");
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new UIHelper$$ExternalSyntheticLambda0(currentActivity, i));
        }
    }

    /* access modifiers changed from: private */
    public static final void setSoftInputMode$lambda$1$lambda$0(Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "$this_run");
        activity.getWindow().setSoftInputMode(i);
    }

    @ReactMethod
    public final void clearCookies() {
        Log.d(TAG, "clearCookies");
        if (getCurrentActivity() != null) {
            CookieManager instance = CookieManager.getInstance();
            instance.removeAllCookies((ValueCallback) null);
            instance.flush();
        }
    }

    @ReactMethod
    public final void toggleWebviewDebug(boolean z) {
        Log.d(TAG, "toggleWebviewDebug");
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new UIHelper$$ExternalSyntheticLambda1(z));
        }
    }

    /* access modifiers changed from: private */
    public static final void toggleWebviewDebug$lambda$7$lambda$6(boolean z) {
        WebView.setWebContentsDebuggingEnabled(z);
    }

    @ReactMethod
    public final void clearStorageAPIs() {
        WebStorage instance;
        Log.d(TAG, "clearStorageAPIs");
        if (getCurrentActivity() != null && (instance = WebStorage.getInstance()) != null) {
            instance.deleteAllData();
        }
    }

    @ReactMethod
    public final void resetKeyboardInputCursor(int i, int i2) {
        UIManagerModule uIManagerModule = (UIManagerModule) getReactApplicationContext().getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.addUIBlock(new UIHelper$resetKeyboardInputCursor$1(this, i, i2));
        }
    }
}
