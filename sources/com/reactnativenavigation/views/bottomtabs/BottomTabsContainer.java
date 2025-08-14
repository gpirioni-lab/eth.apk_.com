package com.reactnativenavigation.views.bottomtabs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.graphics.ColorUtils;
import com.reactnativenavigation.options.params.Fraction;
import com.reactnativenavigation.utils.UiUtils;
import kotlin.jvm.internal.Intrinsics;

@SuppressLint({"ViewConstructor"})
/* compiled from: BottomTabsContainer.kt */
public final class BottomTabsContainer extends ShadowLayout {
    private final BottomTabs bottomTabs;
    private TopOutlineView topOutLineView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomTabsContainer(Context context, BottomTabs bottomTabs2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bottomTabs2, "bottomTabs");
        this.bottomTabs = bottomTabs2;
        this.topOutLineView = new TopOutlineView(context);
        setShadowed(false);
        setId(View.generateViewId());
        setShadowAngle(270.0f);
        setShadowDistance(15.0f);
        setShadowColor(-16777216);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(this.topOutLineView, new FrameLayout.LayoutParams(-1, 1));
        linearLayout.addView(bottomTabs2, -1, -2);
        setClipChildren(false);
        setClipToPadding(false);
        setTopOutLineColor(BottomTabsContainerKt.DEFAULT_TOP_OUTLINE_COLOR);
        this.topOutLineView.setVisibility(8);
        addView(linearLayout, -1, -2);
    }

    public final BottomTabs getBottomTabs() {
        return this.bottomTabs;
    }

    public final TopOutlineView getTopOutLineView() {
        return this.topOutLineView;
    }

    public final void setTopOutLineView(TopOutlineView topOutlineView) {
        Intrinsics.checkNotNullParameter(topOutlineView, "value");
        removeView(this.topOutLineView);
        addView(topOutlineView, new FrameLayout.LayoutParams(-1, -2));
        this.topOutLineView = topOutlineView;
    }

    public float getShadowRadius() {
        return super.getShadowRadius();
    }

    public void setShadowRadius(float f) {
        super.setShadowRadius(((float) 10) + f);
    }

    public final void setTopOutlineWidth(int i) {
        TopOutlineView topOutlineView = this.topOutLineView;
        ViewGroup.LayoutParams layoutParams = topOutlineView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.height = i;
        topOutlineView.setLayoutParams(layoutParams2);
    }

    public final void setTopOutLineColor(int i) {
        this.topOutLineView.setBackgroundColor(i);
    }

    public final void setShadowOpacity(float f) {
        setShadowColor(ColorUtils.setAlphaComponent(getShadowColor(), MathKt__MathJVMKt.roundToInt(f * ((float) 255))));
    }

    public final void showShadow() {
        setShadowed(true);
    }

    public final void clearShadow() {
        setShadowed(false);
    }

    public final void showTopLine() {
        this.topOutLineView.setVisibility(0);
    }

    public final void clearTopOutline() {
        this.topOutLineView.setVisibility(8);
    }

    public final void revealTopOutline() {
        this.topOutLineView.setAlpha(1.0f);
    }

    public final void hideTopOutLine() {
        this.topOutLineView.setAlpha(0.0f);
    }

    public final void setElevation(Fraction fraction) {
        Intrinsics.checkNotNullParameter(fraction, "elevation");
        setElevation(UiUtils.dpToPx(getContext(), (float) ((Number) fraction.get()).doubleValue()));
    }
}
