package com.reactnativenavigation.viewcontrollers.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StackAnimator.kt */
public final class StackAnimator$createPopAnimator$1 extends AnimatorListenerAdapter {
    final /* synthetic */ ViewController<?> $disappearing;
    final /* synthetic */ Runnable $onAnimationEnd;
    private boolean cancelled;
    final /* synthetic */ StackAnimator this$0;

    StackAnimator$createPopAnimator$1(StackAnimator stackAnimator, ViewController<?> viewController, Runnable runnable) {
        this.this$0 = stackAnimator;
        this.$disappearing = viewController;
        this.$onAnimationEnd = runnable;
    }

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        if (this.this$0.getRunningPopAnimations().containsKey(this.$disappearing)) {
            this.cancelled = true;
            this.this$0.getRunningPopAnimations().remove(this.$disappearing);
        }
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        if (this.this$0.getRunningPopAnimations().containsKey(this.$disappearing)) {
            this.this$0.getRunningPopAnimations().remove(this.$disappearing);
            if (!this.cancelled) {
                this.$onAnimationEnd.run();
            }
        }
    }
}
