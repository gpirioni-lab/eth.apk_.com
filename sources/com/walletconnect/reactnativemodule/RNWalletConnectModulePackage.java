package com.walletconnect.reactnativemodule;

import com.facebook.react.TurboReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNWalletConnectModulePackage.kt */
public final class RNWalletConnectModulePackage extends TurboReactPackage {
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new RNWalletConnectModulePackage$$ExternalSyntheticLambda0();
    }

    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        if (Intrinsics.areEqual(str, RNWalletConnectModuleModule.NAME)) {
            return new RNWalletConnectModuleModule(reactApplicationContext);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final Map getReactModuleInfoProvider$lambda$0() {
        HashMap hashMap = new HashMap();
        hashMap.put(RNWalletConnectModuleModule.NAME, new ReactModuleInfo(RNWalletConnectModuleModule.NAME, RNWalletConnectModuleModule.NAME, false, false, true, false, false));
        return hashMap;
    }
}
