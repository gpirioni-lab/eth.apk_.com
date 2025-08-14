package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.views.text.ReactTextView;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.utils.ViewUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XAnimator.kt */
public final class XAnimator extends PropertyAnimatorCreator<View> {
    private final int dx;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public XAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
        Point locationOnScreen = ViewUtils.getLocationOnScreen(view);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        this.dx = locationOnScreen.x - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
    }

    /* access modifiers changed from: protected */
    public List<Class<ReactTextView>> excludedViews() {
        return CollectionsKt__CollectionsJVMKt.listOf(ReactTextView.class);
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "fromChild");
        Intrinsics.checkNotNullParameter(view2, "toChild");
        return this.dx != 0;
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        getTo().setTranslationX((float) this.dx);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getTo(), View.TRANSLATION_X, new float[]{(float) this.dx, 0.0f});
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        return ofFloat;
    }
}
