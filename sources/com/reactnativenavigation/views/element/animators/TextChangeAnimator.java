package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.react.views.text.ReactTextView;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.TextViewUtils;
import com.reactnativenavigation.utils.ViewUtils;
import com.shazam.android.widget.text.reflow.ReflowTextAnimatorHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextChangeAnimator.kt */
public final class TextChangeAnimator extends PropertyAnimatorCreator<ReactTextView> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextChangeAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(ReactTextView reactTextView, ReactTextView reactTextView2) {
        Intrinsics.checkNotNullParameter(reactTextView, "fromChild");
        Intrinsics.checkNotNullParameter(reactTextView2, "toChild");
        Point locationOnScreen = ViewUtils.getLocationOnScreen(getFrom());
        Point locationOnScreen2 = ViewUtils.getLocationOnScreen(getTo());
        if (!Intrinsics.areEqual(reactTextView.getText().toString(), reactTextView2.getText().toString())) {
            return false;
        }
        if (!(TextViewUtils.getTextSize(reactTextView) == TextViewUtils.getTextSize(reactTextView2)) || !locationOnScreen.equals(locationOnScreen2.x, locationOnScreen2.y)) {
            return true;
        }
        return false;
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        View from = getFrom();
        Intrinsics.checkNotNull(from, "null cannot be cast to non-null type android.widget.TextView");
        View to = getTo();
        Intrinsics.checkNotNull(to, "null cannot be cast to non-null type android.widget.TextView");
        Animator buildAnimator = new ReflowTextAnimatorHelper.Builder((TextView) from, (TextView) to).calculateDuration(false).setBoundsCalculator(new TextChangeAnimator$$ExternalSyntheticLambda0(this)).setTextColorGetter(new TextChangeAnimator$$ExternalSyntheticLambda1()).buildAnimator();
        Intrinsics.checkNotNullExpressionValue(buildAnimator, "buildAnimator(...)");
        return buildAnimator;
    }

    /* access modifiers changed from: private */
    public static final Rect create$lambda$0(TextChangeAnimator textChangeAnimator, View view) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(textChangeAnimator, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if (Intrinsics.areEqual(view, textChangeAnimator.getTo())) {
            ViewGroup.LayoutParams layoutParams = ((TextView) textChangeAnimator.getTo()).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        } else {
            i = iArr[0];
        }
        if (Intrinsics.areEqual(view, textChangeAnimator.getTo())) {
            ViewGroup.LayoutParams layoutParams2 = ((TextView) textChangeAnimator.getTo()).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        } else {
            i2 = iArr[1];
        }
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    /* access modifiers changed from: private */
    public static final int create$lambda$1(TextView textView) {
        return TextViewUtils.getTextColor(textView);
    }
}
