package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.views.view.ReactViewGroup;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.ImageUtilsKt;
import com.reactnativenavigation.utils.OutlineProvider;
import com.reactnativenavigation.utils.ReactViewGroupKt;
import com.reactnativenavigation.utils.Scale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactViewOutlineAnimator.kt */
public final class ReactViewOutlineAnimator extends PropertyAnimatorCreator<ReactViewGroup> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReactViewOutlineAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ReactViewGroup reactViewGroup, ReactViewGroup reactViewGroup2) {
        Intrinsics.checkNotNullParameter(reactViewGroup, "fromChild");
        Intrinsics.checkNotNullParameter(reactViewGroup2, "toChild");
        return !ImageUtilsKt.areDimensionsWithInheritedScaleEqual(getFrom(), getTo()) && reactViewGroup.getChildCount() == 0 && reactViewGroup2.getChildCount() == 0;
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        View from = getFrom();
        Intrinsics.checkNotNull(from, "null cannot be cast to non-null type com.facebook.react.views.view.ReactViewGroup");
        ReactViewGroup reactViewGroup = (ReactViewGroup) from;
        View to = getTo();
        Intrinsics.checkNotNull(to, "null cannot be cast to non-null type com.facebook.react.views.view.ReactViewGroup");
        ReactViewGroup reactViewGroup2 = (ReactViewGroup) to;
        Scale computeInheritedScale = ImageUtilsKt.computeInheritedScale(getFrom());
        float component1 = computeInheritedScale.component1();
        float component2 = computeInheritedScale.component2();
        ((ReactViewGroup) getTo()).getLayoutParams().width = Math.max(MathKt__MathJVMKt.roundToInt(((float) ((ReactViewGroup) getFrom()).getWidth()) * component1), ((ReactViewGroup) getTo()).getWidth());
        ((ReactViewGroup) getTo()).getLayoutParams().height = Math.max(MathKt__MathJVMKt.roundToInt(((float) ((ReactViewGroup) getFrom()).getHeight()) * component2), ((ReactViewGroup) getTo()).getHeight());
        RectF rectF = new RectF(((ReactViewGroup) getFrom()).getBackground().getBounds());
        RectF rectF2 = new RectF(((ReactViewGroup) getTo()).getBackground().getBounds());
        rectF.right *= component1;
        rectF.bottom *= component2;
        ViewOutline viewOutline = new ViewOutline(rectF.width(), rectF.height(), ReactViewGroupKt.getBorderRadius((ReactViewGroup) getFrom()));
        ViewOutline viewOutline2 = new ViewOutline(rectF2.width(), rectF2.height(), ReactViewGroupKt.getBorderRadius((ReactViewGroup) getTo()));
        ((ReactViewGroup) getTo()).setBorderRadius(0.0f);
        OutlineProvider outlineProvider = new OutlineProvider(getTo(), new ViewOutline(viewOutline.getWidth(), viewOutline.getHeight(), viewOutline.getRadius()));
        setOutlineProvider(outlineProvider);
        ValueAnimator ofObject = ValueAnimator.ofObject(new OutlineEvaluator(new ReactViewOutlineAnimator$create$1(outlineProvider)), new Object[]{viewOutline, viewOutline2});
        Intrinsics.checkNotNull(ofObject);
        ofObject.addListener(new ReactViewOutlineAnimator$create$lambda$1$$inlined$doOnEnd$1(this, outlineProvider));
        Intrinsics.checkNotNullExpressionValue(ofObject, "apply(...)");
        return ofObject;
    }

    private final void setOutlineProvider(OutlineProvider outlineProvider) {
        getTo().setOutlineProvider(outlineProvider);
        getTo().setClipToOutline(true);
        getTo().invalidateOutline();
    }
}
