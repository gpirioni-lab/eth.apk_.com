package com.reactnativenavigation.react;

import com.facebook.react.ReactNativeHost;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.reactnativenavigation.options.LayoutFactory;
import com.reactnativenavigation.react.modal.ModalViewManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavigationPackage.kt */
public final class NavigationPackage implements ReactPackage {
    private final ReactNativeHost reactNativeHost;

    public /* bridge */ /* synthetic */ NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        return super.getModule(str, reactApplicationContext);
    }

    public NavigationPackage(ReactNativeHost reactNativeHost2) {
        Intrinsics.checkNotNullParameter(reactNativeHost2, "reactNativeHost");
        this.reactNativeHost = reactNativeHost2;
    }

    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        return CollectionsKt__CollectionsJVMKt.listOf(new NavigationModule(reactApplicationContext, this.reactNativeHost.getReactInstanceManager(), new LayoutFactory(this.reactNativeHost.getReactInstanceManager())));
    }

    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        return CollectionsKt__CollectionsJVMKt.listOf(new ModalViewManager(reactApplicationContext));
    }
}
