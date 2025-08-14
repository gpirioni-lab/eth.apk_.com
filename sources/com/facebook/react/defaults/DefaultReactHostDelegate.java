package com.facebook.react.defaults;

import com.facebook.react.ReactPackageTurboModuleManagerDelegate;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.fabric.ReactNativeConfig;
import com.facebook.react.runtime.BindingsInstaller;
import com.facebook.react.runtime.JSEngineInstance;
import com.facebook.react.runtime.ReactHostDelegate;
import im.status.ethereum.BuildConfig;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultReactHostDelegate.kt */
public final class DefaultReactHostDelegate implements ReactHostDelegate {
    private final BindingsInstaller bindingsInstaller;
    private final Function1 exceptionHandler;
    private final JSBundleLoader jsBundleLoader;
    private final JSEngineInstance jsEngineInstance;
    private final String jsMainModulePath;
    private final ReactNativeConfig reactNativeConfig;
    private final List reactPackages;
    private final ReactPackageTurboModuleManagerDelegate.Builder turboModuleManagerDelegateBuilder;

    public DefaultReactHostDelegate(String str, JSBundleLoader jSBundleLoader, List list, JSEngineInstance jSEngineInstance, BindingsInstaller bindingsInstaller2, ReactNativeConfig reactNativeConfig2, Function1 function1, ReactPackageTurboModuleManagerDelegate.Builder builder) {
        Intrinsics.checkNotNullParameter(str, "jsMainModulePath");
        Intrinsics.checkNotNullParameter(jSBundleLoader, "jsBundleLoader");
        Intrinsics.checkNotNullParameter(list, "reactPackages");
        Intrinsics.checkNotNullParameter(jSEngineInstance, "jsEngineInstance");
        Intrinsics.checkNotNullParameter(bindingsInstaller2, "bindingsInstaller");
        Intrinsics.checkNotNullParameter(reactNativeConfig2, "reactNativeConfig");
        Intrinsics.checkNotNullParameter(function1, "exceptionHandler");
        Intrinsics.checkNotNullParameter(builder, "turboModuleManagerDelegateBuilder");
        this.jsMainModulePath = str;
        this.jsBundleLoader = jSBundleLoader;
        this.reactPackages = list;
        this.jsEngineInstance = jSEngineInstance;
        this.bindingsInstaller = bindingsInstaller2;
        this.reactNativeConfig = reactNativeConfig2;
        this.exceptionHandler = function1;
        this.turboModuleManagerDelegateBuilder = builder;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DefaultReactHostDelegate(java.lang.String r11, com.facebook.react.bridge.JSBundleLoader r12, java.util.List r13, com.facebook.react.runtime.JSEngineInstance r14, com.facebook.react.runtime.BindingsInstaller r15, com.facebook.react.fabric.ReactNativeConfig r16, kotlin.jvm.functions.Function1 r17, com.facebook.react.ReactPackageTurboModuleManagerDelegate.Builder r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
        /*
            r10 = this;
            r0 = r19 & 4
            if (r0 == 0) goto L_0x000a
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            r4 = r0
            goto L_0x000b
        L_0x000a:
            r4 = r13
        L_0x000b:
            r0 = r19 & 8
            if (r0 == 0) goto L_0x0016
            com.facebook.react.runtime.hermes.HermesInstance r0 = new com.facebook.react.runtime.hermes.HermesInstance
            r0.<init>()
            r5 = r0
            goto L_0x0017
        L_0x0016:
            r5 = r14
        L_0x0017:
            r0 = r19 & 16
            if (r0 == 0) goto L_0x0022
            com.facebook.react.defaults.DefaultBindingsInstaller r0 = new com.facebook.react.defaults.DefaultBindingsInstaller
            r0.<init>()
            r6 = r0
            goto L_0x0023
        L_0x0022:
            r6 = r15
        L_0x0023:
            r0 = r19 & 32
            if (r0 == 0) goto L_0x002b
            com.facebook.react.fabric.ReactNativeConfig r0 = com.facebook.react.fabric.ReactNativeConfig.DEFAULT_CONFIG
            r7 = r0
            goto L_0x002d
        L_0x002b:
            r7 = r16
        L_0x002d:
            r0 = r19 & 64
            if (r0 == 0) goto L_0x0035
            com.facebook.react.defaults.DefaultReactHostDelegate$1 r0 = com.facebook.react.defaults.DefaultReactHostDelegate.AnonymousClass1.INSTANCE
            r8 = r0
            goto L_0x0037
        L_0x0035:
            r8 = r17
        L_0x0037:
            r1 = r10
            r2 = r11
            r3 = r12
            r9 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.defaults.DefaultReactHostDelegate.<init>(java.lang.String, com.facebook.react.bridge.JSBundleLoader, java.util.List, com.facebook.react.runtime.JSEngineInstance, com.facebook.react.runtime.BindingsInstaller, com.facebook.react.fabric.ReactNativeConfig, kotlin.jvm.functions.Function1, com.facebook.react.ReactPackageTurboModuleManagerDelegate$Builder, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public void handleInstanceException(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, BuildConfig.LOG_LEVEL);
        this.exceptionHandler.invoke(exc);
    }
}
