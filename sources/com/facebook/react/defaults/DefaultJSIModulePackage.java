package com.facebook.react.defaults;

import com.facebook.react.ReactNativeHost;
import com.facebook.react.bridge.JSIModulePackage;
import com.facebook.react.bridge.JSIModuleProvider;
import com.facebook.react.bridge.JSIModuleSpec;
import com.facebook.react.bridge.JSIModuleType;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricJSIModuleProvider;
import com.facebook.react.fabric.ReactNativeConfig;
import com.facebook.react.uimanager.ViewManagerRegistry;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultJSIModulePackage.kt */
public final class DefaultJSIModulePackage implements JSIModulePackage {
    private final ReactNativeHost reactNativeHost;

    public DefaultJSIModulePackage(ReactNativeHost reactNativeHost2) {
        Intrinsics.checkNotNullParameter(reactNativeHost2, "reactNativeHost");
        this.reactNativeHost = reactNativeHost2;
    }

    public List getJSIModules(ReactApplicationContext reactApplicationContext, JavaScriptContextHolder javaScriptContextHolder) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactApplicationContext");
        Intrinsics.checkNotNullParameter(javaScriptContextHolder, "jsContext");
        return CollectionsKt__CollectionsJVMKt.listOf(new JSIModuleForFabric(this, reactApplicationContext, this.reactNativeHost));
    }

    /* compiled from: DefaultJSIModulePackage.kt */
    private final class JSIModuleForFabric implements JSIModuleSpec {
        private final ReactApplicationContext reactApplicationContext;
        private final ReactNativeHost reactNativeHost;
        final /* synthetic */ DefaultJSIModulePackage this$0;

        public JSIModuleForFabric(DefaultJSIModulePackage defaultJSIModulePackage, ReactApplicationContext reactApplicationContext2, ReactNativeHost reactNativeHost2) {
            Intrinsics.checkNotNullParameter(reactApplicationContext2, "reactApplicationContext");
            Intrinsics.checkNotNullParameter(reactNativeHost2, "reactNativeHost");
            this.this$0 = defaultJSIModulePackage;
            this.reactApplicationContext = reactApplicationContext2;
            this.reactNativeHost = reactNativeHost2;
        }

        public JSIModuleType getJSIModuleType() {
            return JSIModuleType.UIManager;
        }

        public JSIModuleProvider getJSIModuleProvider() {
            ComponentFactory componentFactory = new ComponentFactory();
            DefaultComponentsRegistry.Companion.register(componentFactory);
            return new FabricJSIModuleProvider(this.reactApplicationContext, componentFactory, ReactNativeConfig.DEFAULT_CONFIG, new ViewManagerRegistry(this.reactNativeHost.getReactInstanceManager().getOrCreateViewManagers(this.reactApplicationContext)));
        }
    }
}
