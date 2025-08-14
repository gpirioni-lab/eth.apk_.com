package com.reactnativenavigation.viewcontrollers.stack.topbar;

import android.view.ViewGroup;
import com.reactnativenavigation.options.AnimationOptions;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ScrollEventListener;
import com.reactnativenavigation.views.animations.BaseViewAnimator;
import com.reactnativenavigation.views.stack.topbar.TopBar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TopBarCollapseBehavior.kt */
public final class TopBarCollapseBehavior implements ScrollEventListener.OnScrollListener, ScrollEventListener.OnDragListener {
    private final TopBarAnimator animator;
    private ScrollEventListener scrollEventListener;
    private final TopBar topBar;

    public TopBarCollapseBehavior(TopBar topBar2) {
        Intrinsics.checkNotNullParameter(topBar2, "topBar");
        this.topBar = topBar2;
        this.animator = new TopBarAnimator(topBar2);
    }

    public final void enableCollapse(ScrollEventListener scrollEventListener2) {
        this.scrollEventListener = scrollEventListener2;
        Intrinsics.checkNotNull(scrollEventListener2);
        scrollEventListener2.register(this.topBar, this, this);
    }

    public final void disableCollapse() {
        ScrollEventListener scrollEventListener2 = this.scrollEventListener;
        if (scrollEventListener2 != null) {
            Intrinsics.checkNotNull(scrollEventListener2);
            scrollEventListener2.unregister();
            this.topBar.setVisibility(0);
            this.topBar.setTranslationY(0.0f);
        }
    }

    public void onScrollUp(float f) {
        int measuredHeight = this.topBar.getMeasuredHeight();
        float f2 = (float) (-measuredHeight);
        if (f < f2 && this.topBar.getVisibility() == 0) {
            this.topBar.setVisibility(8);
            this.topBar.setTranslationY(-((float) measuredHeight));
        } else if (f > f2 && f <= 0.0f) {
            this.topBar.setTranslationY(f);
        }
    }

    public void onScrollDown(float f) {
        int measuredHeight = this.topBar.getMeasuredHeight();
        if (this.topBar.getVisibility() == 8 && f > ((float) (-measuredHeight))) {
            this.topBar.setVisibility(0);
            this.topBar.setTranslationY(f);
        } else if (f <= 0.0f && f >= ((float) (-measuredHeight))) {
            this.topBar.setTranslationY(f);
        }
    }

    public void onShow() {
        BaseViewAnimator.show$default(this.animator, (AnimationOptions) null, this.topBar.getTranslationY(), 1, (Object) null);
    }

    public void onHide() {
        TopBarAnimator topBarAnimator = this.animator;
        float translationY = this.topBar.getTranslationY();
        ViewGroup.LayoutParams layoutParams = this.topBar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        topBarAnimator.hideOnScroll(translationY, (float) ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
    }
}
