package com.reactnativenavigation.views.element;

import android.animation.Animator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
public final class TransitionAnimatorCreator$createAnimator$lambda$4$$inlined$doOnStart$1 implements Animator.AnimatorListener {
    final /* synthetic */ TransitionSet $transitions$inlined;

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        for (SharedElementTransition view : this.$transitions$inlined.getValidSharedElementTransitions()) {
            view.getView().setVisibility(0);
        }
    }

    public TransitionAnimatorCreator$createAnimator$lambda$4$$inlined$doOnStart$1(TransitionSet transitionSet) {
        this.$transitions$inlined = transitionSet;
    }
}
