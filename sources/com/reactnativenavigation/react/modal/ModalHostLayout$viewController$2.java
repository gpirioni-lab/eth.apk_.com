package com.reactnativenavigation.react.modal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModalHostLayout.kt */
final class ModalHostLayout$viewController$2 extends Lambda implements Function0 {
    final /* synthetic */ ModalHostLayout this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ModalHostLayout$viewController$2(ModalHostLayout modalHostLayout) {
        super(0);
        this.this$0 = modalHostLayout;
    }

    public final Integer invoke() {
        return Integer.valueOf(this.this$0.getId());
    }
}
