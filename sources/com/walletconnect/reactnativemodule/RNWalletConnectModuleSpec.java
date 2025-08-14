package com.walletconnect.reactnativemodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNWalletConnectModuleSpec.kt */
public abstract class RNWalletConnectModuleSpec extends ReactContextBaseJavaModule {
    /* access modifiers changed from: protected */
    public abstract Map<String, String> getTypedExportedConstants();

    public abstract void isAppInstalled(String str, Promise promise);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RNWalletConnectModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "context");
    }

    public Map<String, String> getConstants() {
        return getTypedExportedConstants();
    }
}
