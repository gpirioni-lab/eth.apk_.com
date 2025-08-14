package com.reactnativenavigation.views.element.animators;

import com.facebook.react.views.view.ReactViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReactViewBorderRadiusAnimator.kt */
final class ReactViewBorderRadiusAnimator$create$1 extends Lambda implements Function1 {
    final /* synthetic */ ReactViewBorderRadiusAnimator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ReactViewBorderRadiusAnimator$create$1(ReactViewBorderRadiusAnimator reactViewBorderRadiusAnimator) {
        super(1);
        this.this$0 = reactViewBorderRadiusAnimator;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        ((ReactViewGroup) this.this$0.getTo()).setBorderRadius(f);
    }
}
