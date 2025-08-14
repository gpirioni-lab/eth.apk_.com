package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
public final class FastImageMatrixAnimator$create$lambda$1$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    final /* synthetic */ int $originalHeight$inlined;
    final /* synthetic */ ImageView.ScaleType $originalScaleType$inlined;
    final /* synthetic */ int $originalWidth$inlined;
    final /* synthetic */ FastImageMatrixAnimator this$0;

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public FastImageMatrixAnimator$create$lambda$1$$inlined$doOnEnd$1(FastImageMatrixAnimator fastImageMatrixAnimator, int i, int i2, ImageView.ScaleType scaleType) {
        this.this$0 = fastImageMatrixAnimator;
        this.$originalWidth$inlined = i;
        this.$originalHeight$inlined = i2;
        this.$originalScaleType$inlined = scaleType;
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        ((ImageView) this.this$0.getTo()).getLayoutParams().width = this.$originalWidth$inlined;
        ((ImageView) this.this$0.getTo()).getLayoutParams().height = this.$originalHeight$inlined;
        ((ImageView) this.this$0.getTo()).setScaleType(this.$originalScaleType$inlined);
        this.this$0.getTo().invalidate();
    }
}
