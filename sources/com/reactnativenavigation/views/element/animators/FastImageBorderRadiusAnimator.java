package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.facebook.react.views.image.ReactImageView;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.BorderRadiusOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FastImageBorderRadiusAnimator.kt */
public final class FastImageBorderRadiusAnimator extends PropertyAnimatorCreator<ImageView> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FastImageBorderRadiusAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ImageView imageView, ImageView imageView2) {
        Intrinsics.checkNotNullParameter(imageView, "fromChild");
        Intrinsics.checkNotNullParameter(imageView2, "toChild");
        if ((imageView instanceof ReactImageView) || (imageView2 instanceof ReactImageView)) {
            return false;
        }
        if (FastImageBorderRadiusAnimator_utilitiesKt.getInheritedBorderRadius(this, getFrom()) == 0.0f) {
            if (FastImageBorderRadiusAnimator_utilitiesKt.getInheritedBorderRadius(this, getTo()) == 0.0f) {
                return false;
            }
        }
        return true;
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        View from = getFrom();
        Intrinsics.checkNotNull(from, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) from;
        View to = getTo();
        Intrinsics.checkNotNull(to, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView2 = (ImageView) to;
        float inheritedBorderRadius = FastImageBorderRadiusAnimator_utilitiesKt.getInheritedBorderRadius(this, getFrom());
        float inheritedBorderRadius2 = FastImageBorderRadiusAnimator_utilitiesKt.getInheritedBorderRadius(this, getTo());
        BorderRadiusOutlineProvider borderRadiusOutlineProvider = new BorderRadiusOutlineProvider((ImageView) getTo(), inheritedBorderRadius);
        setInitialOutline((ImageView) getTo(), borderRadiusOutlineProvider);
        ValueAnimator ofObject = ValueAnimator.ofObject(new CornerRadiusEvaluator(new FastImageBorderRadiusAnimator$create$1(borderRadiusOutlineProvider)), new Object[]{Float.valueOf(inheritedBorderRadius), Float.valueOf(inheritedBorderRadius2)});
        Intrinsics.checkNotNull(ofObject);
        ofObject.addListener(new FastImageBorderRadiusAnimator$create$lambda$1$$inlined$doOnEnd$1(this));
        Intrinsics.checkNotNullExpressionValue(ofObject, "apply(...)");
        return ofObject;
    }

    private final void setInitialOutline(ImageView imageView, BorderRadiusOutlineProvider borderRadiusOutlineProvider) {
        imageView.setOutlineProvider(borderRadiusOutlineProvider);
        imageView.setClipToOutline(true);
        imageView.invalidateOutline();
    }
}
