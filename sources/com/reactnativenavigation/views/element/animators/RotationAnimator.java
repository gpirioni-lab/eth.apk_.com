package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import com.facebook.react.views.image.ReactImageView;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RotationAnimator.kt */
public final class RotationAnimator extends PropertyAnimatorCreator<ReactImageView> {
    private final float fromRotation;
    private final float toRotation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RotationAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
        this.fromRotation = view.getRotation();
        this.toRotation = view2.getRotation();
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ReactImageView reactImageView, ReactImageView reactImageView2) {
        Intrinsics.checkNotNullParameter(reactImageView, "fromChild");
        Intrinsics.checkNotNullParameter(reactImageView2, "toChild");
        return !(this.fromRotation == this.toRotation);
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
