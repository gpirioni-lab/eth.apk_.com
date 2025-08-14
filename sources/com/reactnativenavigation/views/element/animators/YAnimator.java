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

/* compiled from: YAnimator.kt */
public final class YAnimator extends PropertyAnimatorCreator<View> {
    private final int dy;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public YAnimator(View view, View view2) {
        super(view, view2);
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
        Point locationOnScreen = ViewUtils.getLocationOnScreen(view);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        this.dy = locationOnScreen.y - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
    }

    /* access modifiers changed from: protected */
    public boolean shouldAnimateProperty(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "fromChild");
        Intrinsics.checkNotNullParameter(view2, "toChild");
        return this.dy != 0;
    }

    /* access modifiers changed from: protected */
    public List<Class<ReactTextView>> excludedViews() {
        return CollectionsKt__CollectionsJVMKt.listOf(ReactTextView.class);
    }

    public Animator create(SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        getTo().setTranslationY((float) this.dy);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getTo(), View.TRANSLATION_Y, new float[]{(float) this.dy, 0.0f});
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        return ofFloat;
    }
}
