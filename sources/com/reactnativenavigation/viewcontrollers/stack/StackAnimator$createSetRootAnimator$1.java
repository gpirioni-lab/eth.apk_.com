package com.reactnativenavigation.viewcontrollers.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StackAnimator.kt */
public final class StackAnimator$createSetRootAnimator$1 extends AnimatorListenerAdapter {
    final /* synthetic */ ViewController<?> $appearing;
    final /* synthetic */ Runnable $onAnimationEnd;
    private boolean isCancelled;
    final /* synthetic */ StackAnimator this$0;

    StackAnimator$createSetRootAnimator$1(StackAnimator stackAnimator, ViewController<?> viewController, Runnable runnable) {
        this.this$0 = stackAnimator;
        this.$appearing = viewController;
        this.$onAnimationEnd = runnable;
    }

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        if (this.this$0.getRunningSetRootAnimations().containsKey(this.$appearing)) {
            this.isCancelled = true;
            this.this$0.getRunningSetRootAnimations().remove(this.$appearing);
            this.$onAnimationEnd.run();
        }
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        if (this.this$0.getRunningSetRootAnimations().containsKey(this.$appearing) && !this.isCancelled) {
            this.this$0.getRunningSetRootAnimations().remove(this.$appearing);
            this.$onAnimationEnd.run();
        }
    }
}
