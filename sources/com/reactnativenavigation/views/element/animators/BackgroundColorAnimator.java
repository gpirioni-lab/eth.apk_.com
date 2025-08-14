package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.views.text.ReactTextView;
import com.facebook.react.views.view.ReactViewBackgroundDrawable;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.ColorUtils;
import com.reactnativenavigation.utils.ViewUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackgroundColorAnimator.kt */
public final class BackgroundColorAnimator extends PropertyAnimatorCreator<ViewGroup> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackgroundColorAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ViewGroup viewGroup, ViewGroup viewGroup2) {
        Intrinsics.checkNotNullParameter(viewGroup, "fromChild");
        Intrinsics.checkNotNullParameter(viewGroup2, "toChild");
        if ((viewGroup.getBackground() instanceof ReactViewBackgroundDrawable) && (viewGroup2.getBackground() instanceof ReactViewBackgroundDrawable)) {
            Drawable background = viewGroup.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.facebook.react.views.view.ReactViewBackgroundDrawable");
            int color = ((ReactViewBackgroundDrawable) background).getColor();
            Drawable background2 = viewGroup2.getBackground();
            Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type com.facebook.react.views.view.ReactViewBackgroundDrawable");
            if (color != ((ReactViewBackgroundDrawable) background2).getColor()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public List<Class<ReactTextView>> excludedViews() {
        return CollectionsKt__CollectionsJVMKt.listOf(ReactTextView.class);
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        Drawable background = getTo().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.facebook.react.views.view.ReactViewBackgroundDrawable");
        BackgroundColorEvaluator backgroundColorEvaluator = new BackgroundColorEvaluator((ReactViewBackgroundDrawable) background);
        double[] colorToLAB = ColorUtils.colorToLAB(ViewUtils.getBackgroundColor(getFrom()));
        double[] colorToLAB2 = ColorUtils.colorToLAB(ViewUtils.getBackgroundColor(getTo()));
        Intrinsics.checkNotNull(colorToLAB);
        Intrinsics.checkNotNull(colorToLAB2);
        backgroundColorEvaluator.evaluate(0.0f, colorToLAB, colorToLAB2);
        ValueAnimator ofObject = ValueAnimator.ofObject(backgroundColorEvaluator, new Object[]{colorToLAB, colorToLAB2});
        Intrinsics.checkNotNullExpressionValue(ofObject, "ofObject(...)");
        return ofObject;
    }
}
