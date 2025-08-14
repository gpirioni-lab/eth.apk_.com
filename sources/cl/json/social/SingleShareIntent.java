package cl.json.social;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;

public abstract class SingleShareIntent extends ShareIntent {
    protected String appStoreURL = null;
    protected String playStoreURL = null;

    public SingleShareIntent(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public void open(ReadableMap readableMap) {
        String str;
        System.out.println(getPackage());
        if (!(getPackage() == null && getDefaultWebLink() == null && getPlayStoreLink() == null)) {
            if (ShareIntent.isPackageInstalled(getPackage(), this.reactContext)) {
                System.out.println("INSTALLED");
                if (getComponentClass() != null) {
                    getIntent().setComponent(new ComponentName(getPackage(), getComponentClass()));
                } else {
                    getIntent().setPackage(getPackage());
                }
                super.open(readableMap);
                return;
            }
            System.out.println("NOT INSTALLED");
            if (getDefaultWebLink() != null) {
                str = getDefaultWebLink().replace("{url}", ShareIntent.urlEncode(readableMap.getString("url"))).replace("{message}", ShareIntent.urlEncode(readableMap.getString("message")));
            } else {
                str = getPlayStoreLink() != null ? getPlayStoreLink() : "";
            }
            setIntent(new Intent(new Intent("android.intent.action.VIEW", Uri.parse(str))));
        }
        super.open(readableMap);
    }

    /* access modifiers changed from: protected */
    public void openIntentChooser() {
        openIntentChooser((ReadableMap) null);
    }

    /* access modifiers changed from: protected */
    public void openIntentChooser(ReadableMap readableMap) {
        if (!this.options.hasKey("forceDialog") || !this.options.getBoolean("forceDialog")) {
            getIntent().addFlags(268435456);
            this.reactContext.startActivity(getIntent());
            WritableMap createMap = Arguments.createMap();
            createMap.putBoolean("success", true);
            createMap.putString("message", getIntent().getPackage());
            TargetChosenReceiver.callbackResolve(createMap);
            return;
        }
        Activity currentActivity = this.reactContext.getCurrentActivity();
        if (currentActivity == null) {
            TargetChosenReceiver.callbackReject("Something went wrong");
        } else if (readableMap != null && !ShareIntent.hasValidKey("social", readableMap)) {
            throw new IllegalArgumentException("social is empty");
        } else if (TargetChosenReceiver.isSupported()) {
            Intent createChooser = Intent.createChooser(getIntent(), this.chooserTitle, TargetChosenReceiver.getSharingSenderIntent(this.reactContext));
            createChooser.addFlags(1073741824);
            currentActivity.startActivityForResult(createChooser, 16845);
        } else {
            Intent createChooser2 = Intent.createChooser(getIntent(), this.chooserTitle);
            createChooser2.addFlags(1073741824);
            currentActivity.startActivityForResult(createChooser2, 16845);
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putBoolean("success", true);
            createMap2.putString("message", "OK");
            TargetChosenReceiver.callbackResolve(createMap2);
        }
    }
}
