package com.reactnativenavigation.views.stack.topbar.titlebar;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.reactnativenavigation.utils.ObjectUtils;
import com.reactnativenavigation.utils.ViewUtils;
import com.reactnativenavigation.viewcontrollers.stack.topbar.button.ButtonController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonBar.kt */
public class ButtonBar extends Toolbar {
    private boolean shouldAnimate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ButtonBar(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        super.setContentInsetsAbsolute(0, 0);
        setContentInsetStartWithNavigation(0);
    }

    public final boolean getShouldAnimate() {
        return this.shouldAnimate;
    }

    public final void setShouldAnimate(boolean z) {
        this.shouldAnimate = z;
    }

    public void onViewAdded(View view) {
        Intrinsics.checkNotNullParameter(view, "child");
        super.onViewAdded(view);
    }

    /* access modifiers changed from: private */
    public static final void setLayoutDirection$lambda$0(int i, ActionMenuView actionMenuView) {
        Intrinsics.checkNotNullParameter(actionMenuView, "buttonsContainer");
        actionMenuView.setLayoutDirection(i);
    }

    public void setLayoutDirection(int i) {
        ObjectUtils.perform(ViewUtils.findChildByClass(this, ActionMenuView.class), new ButtonBar$$ExternalSyntheticLambda0(i));
        super.setLayoutDirection(i);
    }

    public final int getButtonCount() {
        return getMenu().size();
    }

    public final MenuItem addButton(int i, int i2, int i3, SpannableString spannableString) {
        Intrinsics.checkNotNullParameter(spannableString, "styledText");
        if (this.shouldAnimate) {
            TransitionManager.beginDelayedTransition(this, new AutoTransition());
        }
        Menu menu = getMenu();
        if (menu != null) {
            return menu.add(i, i2, i3, spannableString);
        }
        return null;
    }

    public final void removeButton(int i) {
        if (this.shouldAnimate) {
            TransitionManager.beginDelayedTransition(this, new AutoTransition());
        }
        getMenu().removeItem(i);
    }

    public void clearButtons() {
        if (this.shouldAnimate) {
            TransitionManager.beginDelayedTransition(this, new AutoTransition());
        }
        clearBackButton();
        if (getMenu().size() > 0) {
            getMenu().clear();
        }
    }

    public final MenuItem getButton(int i) {
        MenuItem item = getMenu().getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        return item;
    }

    public final boolean containsButton(MenuItem menuItem, int i) {
        return (menuItem == null || getMenu().findItem(menuItem.getItemId()) == null || menuItem.getOrder() != i) ? false : true;
    }

    public final void setBackButton(ButtonController buttonController) {
        Intrinsics.checkNotNullParameter(buttonController, "button");
        buttonController.applyNavigationIcon(this);
    }

    public final void clearBackButton() {
        setNavigationIcon((Drawable) null);
    }

    public final void setOverflowButtonColor(int i) {
        Drawable overflowIcon;
        ActionMenuView actionMenuView = (ActionMenuView) ViewUtils.findChildByClass(this, ActionMenuView.class);
        if (actionMenuView != null && (overflowIcon = actionMenuView.getOverflowIcon()) != null) {
            overflowIcon.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }
}
