package im.status.ethereum.pushnotifications;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import java.security.SecureRandom;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* compiled from: PushNotification.kt */
public final class PushNotification extends ReactContextBaseJavaModule implements ActivityEventListener {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final String LOG_TAG = "PushNotification";
    private final PushNotificationJsDelivery delivery;
    private final SecureRandom mRandomNumberGenerator = new SecureRandom();
    private final PushNotificationHelper pushNotificationHelper;
    private final ReactApplicationContext reactContext;
    private boolean started;

    /* compiled from: PushNotification.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void handleActivityResult(int i, int i2, Intent intent) {
    }

    public String getName() {
        return LOG_TAG;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PushNotification(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
        Context applicationContext = reactApplicationContext.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        this.pushNotificationHelper = new PushNotificationHelper((Application) applicationContext, new IntentFilter());
        this.delivery = new PushNotificationJsDelivery(reactApplicationContext);
    }

    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        handleActivityResult(i, i2, intent);
    }

    private final Bundle getBundleFromIntent(Intent intent) {
        Bundle bundle;
        if (intent.hasExtra("notification")) {
            bundle = intent.getBundleExtra("notification");
        } else if (intent.hasExtra("google.message_id")) {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("data", intent.getExtras());
            bundle = bundle2;
        } else {
            bundle = null;
        }
        if (bundle == null) {
            return null;
        }
        if (!bundle.getBoolean("foreground", false) && !bundle.containsKey("userInteraction")) {
            bundle.putBoolean("userInteraction", true);
        }
        return bundle;
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle bundleFromIntent = getBundleFromIntent(intent);
        if (bundleFromIntent != null) {
            this.delivery.notifyNotification(bundleFromIntent);
        }
    }

    @ReactMethod
    public final void createChannel(ReadableMap readableMap, Callback callback) {
        Intrinsics.checkNotNullParameter(readableMap, "channelInfo");
        boolean createChannel = this.pushNotificationHelper.createChannel(readableMap);
        if (callback != null) {
            callback.invoke(Boolean.valueOf(createChannel));
        }
    }

    @ReactMethod
    public final void presentLocalNotification(ReadableMap readableMap) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(readableMap, ErrorBundle.DETAIL_ENTRY);
        if (this.started && (bundle = Arguments.toBundle(readableMap)) != null) {
            if (bundle.getString("id") == null) {
                bundle.putString("id", String.valueOf(this.mRandomNumberGenerator.nextInt()));
            }
            this.pushNotificationHelper.sendToNotificationCentre(bundle);
        }
    }

    @ReactMethod
    public final void clearMessageNotifications(String str) {
        Intrinsics.checkNotNullParameter(str, "conversationId");
        if (this.started) {
            this.pushNotificationHelper.clearMessageNotifications(str);
        }
    }

    @ReactMethod
    public final void clearAllMessageNotifications() {
        this.pushNotificationHelper.clearAllMessageNotifications();
    }

    @ReactMethod
    public final void enableNotifications() {
        this.started = true;
        this.pushNotificationHelper.start();
    }

    @ReactMethod
    public final void disableNotifications() {
        if (this.started) {
            this.started = false;
            this.pushNotificationHelper.stop();
        }
    }
}
