package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
public final class FastImageBorderRadiusAnimator$create$lambda$1$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    final /* synthetic */ FastImageBorderRadiusAnimator this$0;

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        ((ImageView) this.this$0.getTo()).setOutlineProvider((ViewOutlineProvider) null);
    }

    public FastImageBorderRadiusAnimator$create$lambda$1$$inlined$doOnEnd$1(FastImageBorderRadiusAnimator fastImageBorderRadiusAnimator) {
        this.this$0 = fastImageBorderRadiusAnimator;
    }
}
