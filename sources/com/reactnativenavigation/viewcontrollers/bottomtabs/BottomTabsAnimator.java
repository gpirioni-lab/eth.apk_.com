package com.reactnativenavigation.viewcontrollers.bottomtabs;

import com.reactnativenavigation.views.animations.BaseViewAnimator;
import com.reactnativenavigation.views.animations.ViewAnimatorCreator;
import com.reactnativenavigation.views.bottomtabs.BottomTabs;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: BottomTabsAnimator.kt */
public final class BottomTabsAnimator extends BaseViewAnimator<BottomTabs> {
    public BottomTabsAnimator() {
        this((BottomTabs) null, 1, (DefaultConstructorMarker) null);
    }

    public BottomTabsAnimator(BottomTabs bottomTabs) {
        super(BaseViewAnimator.HideDirection.Down, bottomTabs, (ViewAnimatorCreator) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BottomTabsAnimator(BottomTabs bottomTabs, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bottomTabs);
    }

    public void onShowAnimationEnd() {
        ((BottomTabs) getView()).restoreBottomNavigation(false);
    }

    public void onHideAnimationEnd() {
        ((BottomTabs) getView()).hideBottomNavigation(false);
    }
}
