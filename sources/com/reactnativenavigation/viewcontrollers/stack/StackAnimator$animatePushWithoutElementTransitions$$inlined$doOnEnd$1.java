package com.reactnativenavigation.viewcontrollers.stack;

import android.animation.Animator;
import android.view.ViewGroup;
import com.reactnativenavigation.utils.ViewExtensionsKt;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
public final class StackAnimator$animatePushWithoutElementTransitions$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    final /* synthetic */ ViewController $disappearing$inlined;

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public StackAnimator$animatePushWithoutElementTransitions$$inlined$doOnEnd$1(ViewController viewController) {
        this.$disappearing$inlined = viewController;
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        if (!this.$disappearing$inlined.isDestroyed()) {
            ViewGroup view = this.$disappearing$inlined.getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            ViewExtensionsKt.resetViewProperties(view);
        }
    }
}
