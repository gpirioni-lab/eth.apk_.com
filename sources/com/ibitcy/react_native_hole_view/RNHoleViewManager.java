package com.ibitcy.react_native_hole_view;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNHoleViewManager.kt */
public final class RNHoleViewManager extends ViewGroupManager<RNHoleView> {
    private final RNHoleViewManagerImpl impl;
    private final ReactApplicationContext reactContext;

    public String getName() {
        return "RNHoleView";
    }

    public RNHoleViewManager(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.impl = new RNHoleViewManagerImpl(reactApplicationContext);
    }

    /* access modifiers changed from: protected */
    public RNHoleView createViewInstance(ThemedReactContext themedReactContext) {
        Intrinsics.checkNotNullParameter(themedReactContext, "reactContext");
        RNHoleView rNHoleView = new RNHoleView(themedReactContext);
        rNHoleView.setOnAnimationFinished(new RNHoleViewManager$createViewInstance$1(themedReactContext, rNHoleView));
        return rNHoleView;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> build = MapBuilder.builder().put("onAnimationFinished", MapBuilder.of("registrationName", "onAnimationFinished")).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @ReactProp(name = "animation")
    public final void setAnimation(RNHoleView rNHoleView, ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(rNHoleView, "view");
        this.impl.setAnimation(rNHoleView, readableMap);
    }

    @ReactProp(name = "holes")
    public final void setHoles(RNHoleView rNHoleView, ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(rNHoleView, "view");
        this.impl.setHoles(rNHoleView, readableArray);
    }
}
