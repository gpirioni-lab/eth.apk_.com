package com.reactnativenavigation.views.element.animators;

import com.reactnativenavigation.utils.OutlineProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReactViewOutlineAnimator.kt */
final class ReactViewOutlineAnimator$create$1 extends Lambda implements Function1 {
    final /* synthetic */ OutlineProvider $outlineProvider;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ReactViewOutlineAnimator$create$1(OutlineProvider outlineProvider) {
        super(1);
        this.$outlineProvider = outlineProvider;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ViewOutline) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(ViewOutline viewOutline) {
        Intrinsics.checkNotNullParameter(viewOutline, "it");
        this.$outlineProvider.update(viewOutline);
    }
}
