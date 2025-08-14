package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.facebook.react.views.image.ReactImageView;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.ImageUtilsKt;
import com.reactnativenavigation.utils.Scale;
import com.reactnativenavigation.utils.ViewUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactImageBoundsAnimator.kt */
public final class ReactImageBoundsAnimator extends PropertyAnimatorCreator<ReactImageView> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReactImageBoundsAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ReactImageView reactImageView, ReactImageView reactImageView2) {
        Intrinsics.checkNotNullParameter(reactImageView, "fromChild");
        Intrinsics.checkNotNullParameter(reactImageView2, "toChild");
        return !ViewUtils.areDimensionsEqual(getFrom(), getTo());
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        Rect rect = new Rect();
        getFrom().getDrawingRect(rect);
        Rect rect2 = new Rect();
        getTo().getDrawingRect(rect2);
        Scale computeInheritedScale = ImageUtilsKt.computeInheritedScale(getFrom());
        float component1 = computeInheritedScale.component1();
        float component2 = computeInheritedScale.component2();
        rect.right = MathKt__MathJVMKt.roundToInt(((float) rect.right) * component1);
        rect.bottom = MathKt__MathJVMKt.roundToInt(((float) rect.bottom) * component2);
        ValueAnimator ofObject = ValueAnimator.ofObject(new BoundsEvaluator(new ReactImageBoundsAnimator$create$1(this)), new Object[]{rect, rect2});
        Intrinsics.checkNotNullExpressionValue(ofObject, "ofObject(...)");
        return ofObject;
    }
}
