package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.facebook.react.views.image.ReactImageView;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.BorderRadiusOutlineProvider;
import com.reactnativenavigation.utils.ReactImageViewKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactImageCornerRadiusAnimator.kt */
public final class ReactImageCornerRadiusAnimator extends PropertyAnimatorCreator<ReactImageView> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReactImageCornerRadiusAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ReactImageView reactImageView, ReactImageView reactImageView2) {
        Intrinsics.checkNotNullParameter(reactImageView, "fromChild");
        Intrinsics.checkNotNullParameter(reactImageView2, "toChild");
        return !((ReactImageViewKt.getCornerRadius(reactImageView) > ReactImageViewKt.getCornerRadius(reactImageView2) ? 1 : (ReactImageViewKt.getCornerRadius(reactImageView) == ReactImageViewKt.getCornerRadius(reactImageView2) ? 0 : -1)) == 0);
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        View to = getTo();
        Intrinsics.checkNotNull(to, "null cannot be cast to non-null type com.facebook.react.views.image.ReactImageView");
        ReactImageView reactImageView = (ReactImageView) to;
        View from = getFrom();
        Intrinsics.checkNotNull(from, "null cannot be cast to non-null type com.facebook.react.views.image.ReactImageView");
        ReactImageView reactImageView2 = (ReactImageView) from;
        BorderRadiusOutlineProvider borderRadiusOutlineProvider = new BorderRadiusOutlineProvider((ImageView) getTo(), ReactImageViewKt.getCornerRadius((ReactImageView) getFrom()));
        setInitialOutline((ReactImageView) getTo(), borderRadiusOutlineProvider);
        ValueAnimator ofObject = ValueAnimator.ofObject(new CornerRadiusEvaluator(new ReactImageCornerRadiusAnimator$create$1(borderRadiusOutlineProvider)), new Object[]{Float.valueOf(ReactImageViewKt.getCornerRadius((ReactImageView) getFrom())), Float.valueOf(ReactImageViewKt.getCornerRadius((ReactImageView) getTo()))});
        setInitialCornerRadiusAfterAnimatorIsCreated((ReactImageView) getTo(), (ReactImageView) getFrom());
        Intrinsics.checkNotNull(ofObject);
        ofObject.addListener(new ReactImageCornerRadiusAnimator$create$lambda$1$$inlined$doOnEnd$1(this, borderRadiusOutlineProvider));
        Intrinsics.checkNotNullExpressionValue(ofObject, "apply(...)");
        return ofObject;
    }

    private final void setInitialOutline(ReactImageView reactImageView, BorderRadiusOutlineProvider borderRadiusOutlineProvider) {
        reactImageView.setOutlineProvider(borderRadiusOutlineProvider);
        reactImageView.setClipToOutline(true);
        reactImageView.invalidateOutline();
    }

    private final void setInitialCornerRadiusAfterAnimatorIsCreated(ReactImageView reactImageView, ReactImageView reactImageView2) {
        reactImageView.setFadeDuration(0);
        reactImageView.setBorderRadius(Math.min(ReactImageViewKt.getCornerRadius(reactImageView2), ReactImageViewKt.getCornerRadius(reactImageView)));
        reactImageView.maybeUpdateView();
    }
}
