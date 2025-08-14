package com.reactnativenavigation.viewcontrollers.modal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.reactnativenavigation.utils.ScreenAnimationListener;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalAnimator.kt */
public final class ModalAnimator$createDismissAnimator$1 extends AnimatorListenerAdapter {
    final /* synthetic */ ViewController<?> $disappearing;
    final /* synthetic */ ScreenAnimationListener $listener;
    private boolean isCancelled;
    final /* synthetic */ ModalAnimator this$0;

    ModalAnimator$createDismissAnimator$1(ScreenAnimationListener screenAnimationListener, ModalAnimator modalAnimator, ViewController<?> viewController) {
        this.$listener = screenAnimationListener;
        this.this$0 = modalAnimator;
        this.$disappearing = viewController;
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.$listener.onStart();
    }

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.isCancelled = true;
        this.this$0.getRunningAnimators$react_native_navigation_reactNative71Release().remove(this.$disappearing);
        this.$listener.onCancel();
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.this$0.getRunningAnimators$react_native_navigation_reactNative71Release().remove(this.$disappearing);
        if (!this.isCancelled) {
            this.$listener.onEnd();
        }
    }
}
