package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.view.ViewOutlineProvider;
import com.facebook.react.views.view.ReactViewGroup;
import com.reactnativenavigation.utils.OutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
public final class ReactViewOutlineAnimator$create$lambda$1$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    final /* synthetic */ OutlineProvider $outlineProvider$inlined;
    final /* synthetic */ ReactViewOutlineAnimator this$0;

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public ReactViewOutlineAnimator$create$lambda$1$$inlined$doOnEnd$1(ReactViewOutlineAnimator reactViewOutlineAnimator, OutlineProvider outlineProvider) {
        this.this$0 = reactViewOutlineAnimator;
        this.$outlineProvider$inlined = outlineProvider;
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        ((ReactViewGroup) this.this$0.getTo()).setBorderRadius(this.$outlineProvider$inlined.getRadius());
        ((ReactViewGroup) this.this$0.getTo()).setOutlineProvider((ViewOutlineProvider) null);
        ((ReactViewGroup) this.this$0.getTo()).setClipToOutline(false);
    }
}
