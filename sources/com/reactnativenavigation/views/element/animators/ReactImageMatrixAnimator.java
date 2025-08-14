package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.react.views.image.ImageResizeMode;
import com.facebook.react.views.image.ReactImageView;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.ViewUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactImageMatrixAnimator.kt */
public final class ReactImageMatrixAnimator extends PropertyAnimatorCreator<ReactImageView> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReactImageMatrixAnimator(View view, View view2) {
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
        View from = getFrom();
        Intrinsics.checkNotNull(from, "null cannot be cast to non-null type com.facebook.react.views.image.ReactImageView");
        ReactImageView reactImageView = (ReactImageView) from;
        View to = getTo();
        Intrinsics.checkNotNull(to, "null cannot be cast to non-null type com.facebook.react.views.image.ReactImageView");
        ReactImageView reactImageView2 = (ReactImageView) to;
        ((GenericDraweeHierarchy) ((ReactImageView) getTo()).getHierarchy()).setFadeDuration(0);
        ViewParent parent = ((ReactImageView) getFrom()).getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        float scaleX = ((View) parent).getScaleX();
        ViewParent parent2 = ((ReactImageView) getFrom()).getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        float scaleY = ((View) parent2).getScaleY();
        Rect calculateBounds = calculateBounds(getFrom(), scaleX, scaleY);
        ScalingUtils.ScaleType scaleType = getScaleType(getFrom());
        ScalingUtils.ScaleType scaleType2 = getScaleType(getTo());
        Rect calculateBounds$default = calculateBounds$default(this, getTo(), 0.0f, 0.0f, 6, (Object) null);
        PointF pointF = new PointF((((float) ((ReactImageView) getFrom()).getWidth()) * scaleX) / 2.0f, (((float) ((ReactImageView) getFrom()).getHeight()) * scaleY) / 2.0f);
        ScalingUtils.InterpolatingScaleType interpolatingScaleType = r10;
        Rect rect = calculateBounds$default;
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) reactImageView2.getHierarchy();
        ScalingUtils.InterpolatingScaleType interpolatingScaleType2 = new ScalingUtils.InterpolatingScaleType(scaleType, scaleType2, calculateBounds, rect, pointF, new PointF(((float) ((ReactImageView) getTo()).getWidth()) / 2.0f, ((float) ((ReactImageView) getTo()).getHeight()) / 2.0f));
        genericDraweeHierarchy.setActualImageScaleType(interpolatingScaleType);
        ((ReactImageView) getTo()).getLayoutParams().width = Math.max(((ReactImageView) getFrom()).getWidth(), ((ReactImageView) getTo()).getWidth());
        ((ReactImageView) getTo()).getLayoutParams().height = Math.max(((ReactImageView) getFrom()).getHeight(), ((ReactImageView) getTo()).getHeight());
        ValueAnimator ofObject = ValueAnimator.ofObject(new ReactImageMatrixAnimator$$ExternalSyntheticLambda0(reactImageView2, this), new Object[]{Float.valueOf(0.0f), Float.valueOf(1.0f)});
        Intrinsics.checkNotNullExpressionValue(ofObject, "ofObject(...)");
        return ofObject;
    }

    /* access modifiers changed from: private */
    public static final Object create$lambda$3$lambda$2(ReactImageView reactImageView, ReactImageMatrixAnimator reactImageMatrixAnimator, float f, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(reactImageView, "$this_with");
        Intrinsics.checkNotNullParameter(reactImageMatrixAnimator, "this$0");
        Intrinsics.checkNotNullParameter(obj, "<anonymous parameter 1>");
        Intrinsics.checkNotNullParameter(obj2, "<anonymous parameter 2>");
        if (((GenericDraweeHierarchy) reactImageView.getHierarchy()).getActualImageScaleType() != null) {
            ScalingUtils.ScaleType actualImageScaleType = ((GenericDraweeHierarchy) reactImageView.getHierarchy()).getActualImageScaleType();
            ScalingUtils.InterpolatingScaleType interpolatingScaleType = actualImageScaleType instanceof ScalingUtils.InterpolatingScaleType ? (ScalingUtils.InterpolatingScaleType) actualImageScaleType : null;
            if (interpolatingScaleType != null) {
                interpolatingScaleType.setValue(f);
                reactImageMatrixAnimator.getTo().invalidate();
            }
        }
        return null;
    }

    private final ScalingUtils.ScaleType getScaleType(View view) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.facebook.react.views.image.ReactImageView");
        ReactImageView reactImageView = (ReactImageView) view;
        ScalingUtils.ScaleType actualImageScaleType = ((GenericDraweeHierarchy) reactImageView.getHierarchy()).getActualImageScaleType();
        if (actualImageScaleType == null) {
            actualImageScaleType = ImageResizeMode.defaultValue();
        }
        Intrinsics.checkNotNull(actualImageScaleType);
        return getScaleType(reactImageView, actualImageScaleType);
    }

    private final ScalingUtils.ScaleType getScaleType(ReactImageView reactImageView, ScalingUtils.ScaleType scaleType) {
        if (!(scaleType instanceof ScalingUtils.InterpolatingScaleType)) {
            return scaleType;
        }
        ScalingUtils.ScaleType scaleTypeTo = ((ScalingUtils.InterpolatingScaleType) scaleType).getScaleTypeTo();
        Intrinsics.checkNotNullExpressionValue(scaleTypeTo, "getScaleTypeTo(...)");
        return getScaleType(reactImageView, scaleTypeTo);
    }

    static /* synthetic */ Rect calculateBounds$default(ReactImageMatrixAnimator reactImageMatrixAnimator, View view, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        if ((i & 4) != 0) {
            f2 = 1.0f;
        }
        return reactImageMatrixAnimator.calculateBounds(view, f, f2);
    }

    private final Rect calculateBounds(View view, float f, float f2) {
        return new Rect(0, 0, MathKt__MathJVMKt.roundToInt(((float) view.getWidth()) * f), MathKt__MathJVMKt.roundToInt(((float) view.getHeight()) * f2));
    }
}
