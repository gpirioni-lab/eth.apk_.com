package com.reactnativenavigation.hierarchy.root;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RootAnimator.kt */
public final class RootAnimator$createAnimator$1 extends AnimatorListenerAdapter {
    final /* synthetic */ Function0 $onAnimationEnd;
    private boolean isCancelled;

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    RootAnimator$createAnimator$1(Function0 function0) {
        this.$onAnimationEnd = function0;
    }

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.isCancelled = true;
        this.$onAnimationEnd.invoke();
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        if (!this.isCancelled) {
            this.$onAnimationEnd.invoke();
        }
    }
}
