package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.react.views.image.ReactImageView;
import com.reactnativenavigation.utils.BorderRadiusOutlineProvider;
import com.reactnativenavigation.utils.RoundingParams;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Animator.kt */
public final class ReactImageCornerRadiusAnimator$create$lambda$1$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    final /* synthetic */ BorderRadiusOutlineProvider $outlineProvider$inlined;
    final /* synthetic */ ReactImageCornerRadiusAnimator this$0;

    public void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        ((GenericDraweeHierarchy) ((ReactImageView) this.this$0.getTo()).getHierarchy()).setRoundingParams(RoundingParams.Companion.fromCornersRadii(this.$outlineProvider$inlined.getRadius()));
    }

    public ReactImageCornerRadiusAnimator$create$lambda$1$$inlined$doOnEnd$1(ReactImageCornerRadiusAnimator reactImageCornerRadiusAnimator, BorderRadiusOutlineProvider borderRadiusOutlineProvider) {
        this.this$0 = reactImageCornerRadiusAnimator;
        this.$outlineProvider$inlined = borderRadiusOutlineProvider;
    }
}
