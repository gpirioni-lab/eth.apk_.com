package com.reactnativenavigation.react.modal;

import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalContentLayout.kt */
public final class ModalContentLayout$updateFirstChildView$1 extends GuardedRunnable {
    final /* synthetic */ int $viewTag;
    final /* synthetic */ ModalContentLayout this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ModalContentLayout$updateFirstChildView$1(ReactContext reactContext, ModalContentLayout modalContentLayout, int i) {
        super(reactContext);
        this.this$0 = modalContentLayout;
        this.$viewTag = i;
    }

    public void runGuarded() {
        NativeModule nativeModule = this.this$0.getReactContext().getNativeModule(UIManagerModule.class);
        Intrinsics.checkNotNull(nativeModule, "null cannot be cast to non-null type com.facebook.react.uimanager.UIManagerModule");
        ((UIManagerModule) nativeModule).updateNodeSize(this.$viewTag, this.this$0.viewWidth, this.this$0.viewHeight);
    }
}
