package com.reactnativenavigation.views.element;

import android.animation.Animator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
public final class TransitionAnimatorCreator$createAnimator$lambda$4$$inlined$doOnCancel$1 implements Animator.AnimatorListener {
    final /* synthetic */ TransitionSet $transitions$inlined;
    final /* synthetic */ TransitionAnimatorCreator this$0;

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.this$0.restoreViewsToOriginalState(this.$transitions$inlined);
    }

    public TransitionAnimatorCreator$createAnimator$lambda$4$$inlined$doOnCancel$1(TransitionAnimatorCreator transitionAnimatorCreator, TransitionSet transitionSet) {
        this.this$0 = transitionAnimatorCreator;
        this.$transitions$inlined = transitionSet;
    }
}
