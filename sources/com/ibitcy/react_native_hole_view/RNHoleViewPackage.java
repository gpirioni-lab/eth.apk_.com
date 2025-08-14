package com.ibitcy.react_native_hole_view;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNHoleViewPackage.kt */
public final class RNHoleViewPackage implements ReactPackage {
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        return CollectionsKt__CollectionsJVMKt.listOf(new RNHoleViewManager(reactApplicationContext));
    }

    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
