package com.facebook.react.defaults;

import android.content.Context;
import com.facebook.react.JSEngineResolutionAlgorithm;
import com.facebook.react.ReactHost;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.ReactNativeConfig;
import com.facebook.react.runtime.BindingsInstaller;
import com.facebook.react.runtime.JSCInstance;
import com.facebook.react.runtime.JSEngineInstance;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultReactHost.kt */
public final class DefaultReactHost {
    public static final DefaultReactHost INSTANCE = new DefaultReactHost();
    private static ReactHost reactHost;

    private DefaultReactHost() {
    }

    /* access modifiers changed from: private */
    public static final void getDefaultReactHost$lambda$0(ReadableMapBuffer readableMapBuffer) {
    }

    public static final ReactHost getDefaultReactHost(Context context, List list, String str, String str2, boolean z) {
        JSEngineResolutionAlgorithm jSEngineResolutionAlgorithm;
        Context context2 = context;
        String str3 = str2;
        Intrinsics.checkNotNullParameter(context, "context");
        List list2 = list;
        Intrinsics.checkNotNullParameter(list, "packageList");
        Intrinsics.checkNotNullParameter(str, "jsMainModulePath");
        Intrinsics.checkNotNullParameter(str3, "jsBundleAssetPath");
        if (reactHost == null) {
            JSBundleLoader createAssetLoader = JSBundleLoader.createAssetLoader(context, "assets://" + str3, true);
            JSEngineInstance hermesInstance = z ? new HermesInstance() : new JSCInstance();
            Intrinsics.checkNotNullExpressionValue(createAssetLoader, "jsBundleLoader");
            DefaultReactHostDelegate defaultReactHostDelegate = new DefaultReactHostDelegate(str, createAssetLoader, list, hermesInstance, (BindingsInstaller) null, (ReactNativeConfig) null, (Function1) null, new DefaultTurboModuleManagerDelegate.Builder(), 112, (DefaultConstructorMarker) null);
            DefaultReactHost$$ExternalSyntheticLambda0 defaultReactHost$$ExternalSyntheticLambda0 = new DefaultReactHost$$ExternalSyntheticLambda0();
            ComponentFactory componentFactory = new ComponentFactory();
            DefaultComponentsRegistry.Companion.register(componentFactory);
            ReactHostImpl reactHostImpl = new ReactHostImpl(context, defaultReactHostDelegate, componentFactory, true, defaultReactHost$$ExternalSyntheticLambda0, true);
            if (z) {
                jSEngineResolutionAlgorithm = JSEngineResolutionAlgorithm.HERMES;
            } else {
                jSEngineResolutionAlgorithm = JSEngineResolutionAlgorithm.JSC;
            }
            reactHostImpl.setJSEngineResolutionAlgorithm(jSEngineResolutionAlgorithm);
            reactHost = reactHostImpl;
        }
        ReactHost reactHost2 = reactHost;
        Intrinsics.checkNotNull(reactHost2, "null cannot be cast to non-null type com.facebook.react.ReactHost");
        return reactHost2;
    }
}
