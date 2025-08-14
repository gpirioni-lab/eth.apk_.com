package com.reactnativenavigation.viewcontrollers.stack.topbar;

import android.animation.Animator;
import android.content.Context;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.reactnativenavigation.options.Alignment;
import com.reactnativenavigation.options.AnimationOptions;
import com.reactnativenavigation.options.ComponentOptions;
import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.options.animations.ViewAnimationOptions;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.utils.CollectionUtils;
import com.reactnativenavigation.utils.ViewExtensionsKt;
import com.reactnativenavigation.utils.ViewUtils;
import com.reactnativenavigation.viewcontrollers.stack.topbar.button.ButtonController;
import com.reactnativenavigation.viewcontrollers.stack.topbar.title.TitleBarReactViewController;
import com.reactnativenavigation.views.animations.BaseViewAnimator;
import com.reactnativenavigation.views.stack.StackLayout;
import com.reactnativenavigation.views.stack.topbar.TopBar;
import com.reactnativenavigation.views.stack.topbar.titlebar.ButtonBar;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TopBarController.kt */
public class TopBarController {
    private final TopBarAnimator animator;
    private ButtonBar leftButtonBar;
    private ButtonBar rightButtonBar;
    public TopBar view;

    public TopBarController() {
        this((TopBarAnimator) null, 1, (DefaultConstructorMarker) null);
    }

    public TopBarController(TopBarAnimator topBarAnimator) {
        Intrinsics.checkNotNullParameter(topBarAnimator, "animator");
        this.animator = topBarAnimator;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TopBarController(TopBarAnimator topBarAnimator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TopBarAnimator((TopBar) null, 1, (DefaultConstructorMarker) null) : topBarAnimator);
    }

    public final TopBar getView() {
        TopBar topBar = this.view;
        if (topBar != null) {
            return topBar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    public final void setView(TopBar topBar) {
        Intrinsics.checkNotNullParameter(topBar, "<set-?>");
        this.view = topBar;
    }

    public final int getHeight() {
        return getView().getHeight();
    }

    public final int getRightButtonCount() {
        ButtonBar buttonBar = this.rightButtonBar;
        if (buttonBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButtonBar");
            buttonBar = null;
        }
        return buttonBar.getButtonCount();
    }

    public final int getLeftButtonCount() {
        ButtonBar buttonBar = this.leftButtonBar;
        if (buttonBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftButtonBar");
            buttonBar = null;
        }
        return buttonBar.getButtonCount();
    }

    public final MenuItem getRightButton(int i) {
        ButtonBar buttonBar = this.rightButtonBar;
        if (buttonBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButtonBar");
            buttonBar = null;
        }
        return buttonBar.getButton(i);
    }

    public final TopBar createView(Context context, StackLayout stackLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stackLayout, "parent");
        if (this.view == null) {
            setView(createTopBar(context, stackLayout));
            ButtonBar leftButtonBar2 = getView().getLeftButtonBar();
            Intrinsics.checkNotNullExpressionValue(leftButtonBar2, "getLeftButtonBar(...)");
            this.leftButtonBar = leftButtonBar2;
            ButtonBar rightButtonBar2 = getView().getRightButtonBar();
            Intrinsics.checkNotNullExpressionValue(rightButtonBar2, "getRightButtonBar(...)");
            this.rightButtonBar = rightButtonBar2;
            this.animator.bindView(getView());
        }
        return getView();
    }

    /* access modifiers changed from: protected */
    public TopBar createTopBar(Context context, StackLayout stackLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stackLayout, "stackLayout");
        return new TopBar(context);
    }

    public final void initTopTabs(ViewPager viewPager) {
        getView().initTopTabs(viewPager);
    }

    public final void clearTopTabs() {
        getView().clearTopTabs();
    }

    public static /* synthetic */ Animator getPushAnimation$default(TopBarController topBarController, Options options, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            return topBarController.getPushAnimation(options, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPushAnimation");
    }

    public final Animator getPushAnimation(Options options, float f) {
        Intrinsics.checkNotNullParameter(options, "appearingOptions");
        if (options.topBar.animate.isFalse()) {
            return null;
        }
        TopBarAnimator topBarAnimator = this.animator;
        ViewAnimationOptions viewAnimationOptions = options.animations.push.topBar;
        Bool bool = options.topBar.visible;
        Intrinsics.checkNotNullExpressionValue(bool, "visible");
        return topBarAnimator.getPushAnimation(viewAnimationOptions, bool, f);
    }

    public final Animator getPopAnimation(Options options, Options options2) {
        Intrinsics.checkNotNullParameter(options, "appearingOptions");
        Intrinsics.checkNotNullParameter(options2, "disappearingOptions");
        if (options.topBar.animate.isFalse()) {
            return null;
        }
        TopBarAnimator topBarAnimator = this.animator;
        ViewAnimationOptions viewAnimationOptions = options2.animations.pop.topBar;
        Bool bool = options.topBar.visible;
        Intrinsics.checkNotNullExpressionValue(bool, "visible");
        return BaseViewAnimator.getPopAnimation$default(topBarAnimator, viewAnimationOptions, bool, 0.0f, 4, (Object) null);
    }

    public static /* synthetic */ Animator getSetStackRootAnimation$default(TopBarController topBarController, Options options, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            return topBarController.getSetStackRootAnimation(options, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSetStackRootAnimation");
    }

    public final Animator getSetStackRootAnimation(Options options, float f) {
        Intrinsics.checkNotNullParameter(options, "appearingOptions");
        if (options.topBar.animate.isFalse()) {
            return null;
        }
        TopBarAnimator topBarAnimator = this.animator;
        ViewAnimationOptions viewAnimationOptions = options.animations.setStackRoot.topBar;
        Bool bool = options.topBar.visible;
        Intrinsics.checkNotNullExpressionValue(bool, "visible");
        return topBarAnimator.getSetStackRootAnimation(viewAnimationOptions, bool, f);
    }

    public final void show() {
        if (!ViewUtils.isVisible(getView()) && !this.animator.isAnimatingShow()) {
            ViewExtensionsKt.resetViewProperties(getView());
            getView().setVisibility(0);
        }
    }

    public final void showAnimate(AnimationOptions animationOptions, float f) {
        Intrinsics.checkNotNullParameter(animationOptions, "options");
        if (!ViewUtils.isVisible(getView()) && !this.animator.isAnimatingShow()) {
            this.animator.show(animationOptions, f);
        }
    }

    public final void hide() {
        if (!this.animator.isAnimatingHide()) {
            getView().setVisibility(8);
        }
    }

    public final void hideAnimate(AnimationOptions animationOptions, float f) {
        Intrinsics.checkNotNullParameter(animationOptions, "options");
        if (ViewUtils.isVisible(getView()) && !this.animator.isAnimatingHide()) {
            BaseViewAnimator.hide$default(this.animator, animationOptions, f, (Runnable) null, 4, (Object) null);
        }
    }

    public final void setTitleComponent(TitleBarReactViewController titleBarReactViewController) {
        Intrinsics.checkNotNullParameter(titleBarReactViewController, "component");
        TopBar view2 = getView();
        ViewGroup view3 = titleBarReactViewController.getView();
        ComponentOptions component = titleBarReactViewController.getComponent();
        Alignment alignment = component != null ? component.alignment : null;
        if (alignment == null) {
            alignment = Alignment.Default;
        }
        view2.setTitleComponent(view3, alignment);
    }

    public final void alignTitleComponent(Alignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        getView().alignTitleComponent(alignment);
    }

    public final void applyRightButtons(List<? extends ButtonController> list) {
        Intrinsics.checkNotNullParameter(list, "toAdd");
        getView().clearRightButtons();
        int i = 0;
        for (Object next : CollectionsKt___CollectionsKt.reversed(list)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ButtonController buttonController = (ButtonController) next;
            ButtonBar buttonBar = this.rightButtonBar;
            if (buttonBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightButtonBar");
                buttonBar = null;
            }
            buttonController.addToMenu(buttonBar, i * 10);
            i = i2;
        }
    }

    public void applyLeftButtons(List<? extends ButtonController> list) {
        Intrinsics.checkNotNullParameter(list, "toAdd");
        getView().clearBackButton();
        getView().clearLeftButtons();
        CollectionUtils.forEachIndexed(list, new TopBarController$$ExternalSyntheticLambda0(this));
    }

    /* access modifiers changed from: private */
    public static final void applyLeftButtons$lambda$3(TopBarController topBarController, ButtonController buttonController, int i) {
        Intrinsics.checkNotNullParameter(topBarController, "this$0");
        Intrinsics.checkNotNullParameter(buttonController, "b");
        ButtonBar buttonBar = topBarController.leftButtonBar;
        if (buttonBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftButtonBar");
            buttonBar = null;
        }
        buttonController.addToMenu(buttonBar, i * 10);
    }

    public void mergeLeftButtons(List<? extends ButtonController> list, List<? extends ButtonController> list2) {
        Intrinsics.checkNotNullParameter(list, "toAdd");
        Intrinsics.checkNotNullParameter(list2, "toRemove");
        getView().clearBackButton();
        for (ButtonController removeLeftButton : list2) {
            getView().removeLeftButton(removeLeftButton);
        }
        CollectionUtils.forEachIndexed(list, new TopBarController$$ExternalSyntheticLambda1(this));
    }

    /* access modifiers changed from: private */
    public static final void mergeLeftButtons$lambda$5(TopBarController topBarController, ButtonController buttonController, int i) {
        Intrinsics.checkNotNullParameter(topBarController, "this$0");
        Intrinsics.checkNotNullParameter(buttonController, "b");
        ButtonBar buttonBar = topBarController.leftButtonBar;
        if (buttonBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftButtonBar");
            buttonBar = null;
        }
        buttonController.addToMenu(buttonBar, i * 10);
    }

    public final void mergeRightButtons(List<? extends ButtonController> list, List<? extends ButtonController> list2) {
        Intrinsics.checkNotNullParameter(list, "toAdd");
        Intrinsics.checkNotNullParameter(list2, "toRemove");
        for (ButtonController removeRightButton : list2) {
            getView().removeRightButton(removeRightButton);
        }
        int i = 0;
        for (Object next : CollectionsKt___CollectionsKt.reversed(list)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ButtonController buttonController = (ButtonController) next;
            ButtonBar buttonBar = this.rightButtonBar;
            if (buttonBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightButtonBar");
                buttonBar = null;
            }
            buttonController.addToMenu(buttonBar, i * 10);
            i = i2;
        }
    }
}
