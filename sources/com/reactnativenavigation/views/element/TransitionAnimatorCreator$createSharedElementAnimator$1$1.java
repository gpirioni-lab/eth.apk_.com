package com.reactnativenavigation.views.element;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransitionAnimatorCreator.kt */
public final class TransitionAnimatorCreator$createSharedElementAnimator$1$1 extends AnimatorListenerAdapter {
    final /* synthetic */ SharedElementTransition $transition;

    TransitionAnimatorCreator$createSharedElementAnimator$1$1(SharedElementTransition sharedElementTransition) {
        this.$transition = sharedElementTransition;
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.$transition.getFrom().setAlpha(0.0f);
    }
}
