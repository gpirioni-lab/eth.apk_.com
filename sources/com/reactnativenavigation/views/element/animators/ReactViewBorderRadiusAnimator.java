package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.facebook.react.views.view.ReactViewGroup;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.ReactViewGroupKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactViewBorderRadiusAnimator.kt */
public final class ReactViewBorderRadiusAnimator extends PropertyAnimatorCreator<ReactViewGroup> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReactViewBorderRadiusAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ReactViewGroup reactViewGroup, ReactViewGroup reactViewGroup2) {
        Intrinsics.checkNotNullParameter(reactViewGroup, "fromChild");
        Intrinsics.checkNotNullParameter(reactViewGroup2, "toChild");
        return !(ReactViewGroupKt.getBorderRadius(reactViewGroup) == ReactViewGroupKt.getBorderRadius(reactViewGroup2));
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        View from = getFrom();
        Intrinsics.checkNotNull(from, "null cannot be cast to non-null type com.facebook.react.views.view.ReactViewGroup");
        ReactViewGroup reactViewGroup = (ReactViewGroup) from;
        View to = getTo();
        Intrinsics.checkNotNull(to, "null cannot be cast to non-null type com.facebook.react.views.view.ReactViewGroup");
        ReactViewGroup reactViewGroup2 = (ReactViewGroup) to;
        ValueAnimator ofObject = ValueAnimator.ofObject(new CornerRadiusEvaluator(new ReactViewBorderRadiusAnimator$create$1(this)), new Object[]{Float.valueOf(ReactViewGroupKt.getBorderRadius((ReactViewGroup) getFrom())), Float.valueOf(ReactViewGroupKt.getBorderRadius((ReactViewGroup) getTo()))});
        Intrinsics.checkNotNullExpressionValue(ofObject, "ofObject(...)");
        return ofObject;
    }
}
