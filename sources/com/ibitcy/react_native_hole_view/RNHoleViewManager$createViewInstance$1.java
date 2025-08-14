package com.ibitcy.react_native_hole_view;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RNHoleViewManager.kt */
final class RNHoleViewManager$createViewInstance$1 extends Lambda implements Function0 {
    final /* synthetic */ ThemedReactContext $reactContext;
    final /* synthetic */ RNHoleView $v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RNHoleViewManager$createViewInstance$1(ThemedReactContext themedReactContext, RNHoleView rNHoleView) {
        super(0);
        this.$reactContext = themedReactContext;
        this.$v = rNHoleView;
    }

    public final void invoke() {
        ((RCTEventEmitter) this.$reactContext.getJSModule(RCTEventEmitter.class)).receiveEvent(this.$v.getId(), "onAnimationFinished", Arguments.createMap());
    }
}
