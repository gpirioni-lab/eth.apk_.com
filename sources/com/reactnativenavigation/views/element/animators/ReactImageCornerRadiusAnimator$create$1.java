package com.reactnativenavigation.views.element.animators;

import com.reactnativenavigation.utils.BorderRadiusOutlineProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReactImageCornerRadiusAnimator.kt */
final class ReactImageCornerRadiusAnimator$create$1 extends Lambda implements Function1 {
    final /* synthetic */ BorderRadiusOutlineProvider $outlineProvider;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ReactImageCornerRadiusAnimator$create$1(BorderRadiusOutlineProvider borderRadiusOutlineProvider) {
        super(1);
        this.$outlineProvider = borderRadiusOutlineProvider;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        this.$outlineProvider.updateRadius(f);
    }
}
