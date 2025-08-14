package com.reactnativenavigation.views.element.animators;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastImageBoundsAnimator.kt */
final class FastImageBoundsAnimator$create$1 extends Lambda implements Function1 {
    final /* synthetic */ FastImageBoundsAnimator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FastImageBoundsAnimator$create$1(FastImageBoundsAnimator fastImageBoundsAnimator) {
        super(1);
        this.this$0 = fastImageBoundsAnimator;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Rect) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "it");
        this.this$0.getTo().setClipBounds(rect);
        this.this$0.getTo().invalidate();
    }
}
