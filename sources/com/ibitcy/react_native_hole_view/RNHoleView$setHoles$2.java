package com.ibitcy.react_native_hole_view;

import android.animation.Animator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNHoleView.kt */
public final class RNHoleView$setHoles$2 implements Animator.AnimatorListener {
    final /* synthetic */ RNHoleView this$0;

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
    }

    RNHoleView$setHoles$2(RNHoleView rNHoleView) {
        this.this$0 = rNHoleView;
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        Function0 onAnimationFinished = this.this$0.getOnAnimationFinished();
        if (onAnimationFinished != null) {
            onAnimationFinished.invoke();
        }
    }
}
