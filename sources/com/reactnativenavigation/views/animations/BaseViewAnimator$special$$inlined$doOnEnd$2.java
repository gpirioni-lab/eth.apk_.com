package com.reactnativenavigation.views.animations;

import android.animation.Animator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
public final class BaseViewAnimator$special$$inlined$doOnEnd$2 implements Animator.AnimatorListener {
    final /* synthetic */ BaseViewAnimator this$0;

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
        this.this$0.onHideAnimationEnd();
    }

    public BaseViewAnimator$special$$inlined$doOnEnd$2(BaseViewAnimator baseViewAnimator) {
        this.this$0 = baseViewAnimator;
    }
}
