package com.reactnativenavigation.viewcontrollers.stack.topbar;

import com.reactnativenavigation.views.animations.BaseViewAnimator;
import com.reactnativenavigation.views.animations.ViewAnimatorCreator;
import com.reactnativenavigation.views.stack.topbar.TopBar;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: TopBarAnimator.kt */
public final class TopBarAnimator extends BaseViewAnimator<TopBar> {
    public TopBarAnimator() {
        this((TopBar) null, 1, (DefaultConstructorMarker) null);
    }

    public final void hideOnScroll(float f, float f2) {
    }

    public TopBarAnimator(TopBar topBar) {
        super(BaseViewAnimator.HideDirection.Up, topBar, (ViewAnimatorCreator) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TopBarAnimator(TopBar topBar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : topBar);
    }
}
