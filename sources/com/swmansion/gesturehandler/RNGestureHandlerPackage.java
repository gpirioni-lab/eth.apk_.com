package com.swmansion.gesturehandler;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNGestureHandlerPackage.kt */
public final class RNGestureHandlerPackage implements ReactPackage {
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        return CollectionsKt__CollectionsJVMKt.listOf(new RNGestureHandlerModule(reactApplicationContext));
    }

    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        return CollectionsKt__CollectionsKt.listOf(new RNGestureHandlerRootViewManager(), new RNGestureHandlerButtonViewManager());
    }
}
