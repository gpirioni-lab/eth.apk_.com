package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.facebook.react.views.view.ReactViewGroup;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactViewRotationAnimator.kt */
public final class ReactViewRotationAnimator extends PropertyAnimatorCreator<ReactViewGroup> {
    private final float fromRotation;
    private final float toRotation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReactViewRotationAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
        this.fromRotation = view.getRotation();
        this.toRotation = view2.getRotation();
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ReactViewGroup reactViewGroup, ReactViewGroup reactViewGroup2) {
        Intrinsics.checkNotNullParameter(reactViewGroup, "fromChild");
        Intrinsics.checkNotNullParameter(reactViewGroup2, "toChild");
        if (!(this.fromRotation == this.toRotation) && reactViewGroup.getChildCount() == 0 && reactViewGroup2.getChildCount() == 0) {
            return true;
        }
        return false;
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        getTo().setRotation(this.fromRotation);
        getTo().setPivotX(0.0f);
        getTo().setPivotY(0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getTo(), View.ROTATION, new float[]{this.fromRotation, this.toRotation});
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        return ofFloat;
    }
}
