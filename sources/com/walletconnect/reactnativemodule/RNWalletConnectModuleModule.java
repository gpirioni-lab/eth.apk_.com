package com.walletconnect.reactnativemodule;

import android.content.pm.PackageManager;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNWalletConnectModuleModule.kt */
public final class RNWalletConnectModuleModule extends RNWalletConnectModuleSpec {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final String NAME = "RNWalletConnectModule";

    /* compiled from: RNWalletConnectModuleModule.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public String getName() {
        return NAME;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RNWalletConnectModuleModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "context");
    }

    /* access modifiers changed from: protected */
    public Map<String, String> getTypedExportedConstants() {
        String str;
        try {
            str = getReactApplicationContext().getApplicationInfo().loadLabel(getReactApplicationContext().getPackageManager()).toString();
        } catch (Exception unused) {
            str = "unknown";
        }
        HashMap hashMap = new HashMap();
        String packageName = getReactApplicationContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        hashMap.put("applicationId", packageName);
        hashMap.put("applicationName", str);
        return hashMap;
    }

    @ReactMethod
    public void isAppInstalled(String str, Promise promise) {
        boolean z;
        Intrinsics.checkNotNullParameter(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (str != null) {
            try {
                z = isPackageInstalled(str);
            } catch (Exception unused) {
                promise.resolve(Boolean.FALSE);
                return;
            }
        } else {
            z = false;
        }
        promise.resolve(Boolean.valueOf(z));
    }

    private final boolean isPackageInstalled(String str) {
        PackageManager packageManager = getReactApplicationContext().getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        try {
            packageManager.getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
