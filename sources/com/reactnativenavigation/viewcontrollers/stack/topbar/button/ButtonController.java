package com.reactnativenavigation.viewcontrollers.stack.topbar.button;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.reactnativenavigation.options.ButtonOptions;
import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.options.params.ThemeColour;
import com.reactnativenavigation.react.events.ComponentType;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import com.reactnativenavigation.viewcontrollers.viewcontroller.YellowBoxDelegate;
import com.reactnativenavigation.viewcontrollers.viewcontroller.overlay.ViewControllerOverlay;
import com.reactnativenavigation.views.stack.topbar.titlebar.ButtonBar;
import com.reactnativenavigation.views.stack.topbar.titlebar.TitleBarButtonCreator;
import com.reactnativenavigation.views.stack.topbar.titlebar.TitleBarReactButtonView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonController.kt */
public class ButtonController extends ViewController<TitleBarReactButtonView> implements MenuItem.OnMenuItemClickListener {
    private final ButtonOptions button;
    private MenuItem menuItem;
    /* access modifiers changed from: private */
    public final OnClickListener onPressListener;
    private final ButtonPresenter presenter;
    private final TitleBarButtonCreator viewCreator;

    /* compiled from: ButtonController.kt */
    public interface OnClickListener {
        void onPress(ButtonOptions buttonOptions);
    }

    public final ButtonOptions getButton() {
        return this.button;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ButtonController(Activity activity, ButtonPresenter buttonPresenter, ButtonOptions buttonOptions, TitleBarButtonCreator titleBarButtonCreator, OnClickListener onClickListener) {
        super(activity, buttonOptions.id, new YellowBoxDelegate(activity), new Options(), new ViewControllerOverlay(activity));
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(buttonPresenter, "presenter");
        Intrinsics.checkNotNullParameter(buttonOptions, "button");
        Intrinsics.checkNotNullParameter(titleBarButtonCreator, "viewCreator");
        Intrinsics.checkNotNullParameter(onClickListener, "onPressListener");
        this.presenter = buttonPresenter;
        this.button = buttonOptions;
        this.viewCreator = titleBarButtonCreator;
        this.onPressListener = onClickListener;
    }

    public final String getButtonInstanceId() {
        String str = this.button.instanceId;
        Intrinsics.checkNotNullExpressionValue(str, "instanceId");
        return str;
    }

    public final int getButtonIntId() {
        return this.button.getIntId();
    }

    @SuppressLint({"MissingSuperCall"})
    public void onViewWillAppear() {
        TitleBarReactButtonView titleBarReactButtonView = (TitleBarReactButtonView) getView();
        if (titleBarReactButtonView != null) {
            titleBarReactButtonView.sendComponentWillStart(ComponentType.Button);
        }
        TitleBarReactButtonView titleBarReactButtonView2 = (TitleBarReactButtonView) getView();
        if (titleBarReactButtonView2 != null) {
            titleBarReactButtonView2.sendComponentStart(ComponentType.Button);
        }
    }

    @SuppressLint({"MissingSuperCall"})
    public void onViewDisappear() {
        TitleBarReactButtonView titleBarReactButtonView = (TitleBarReactButtonView) getView();
        if (titleBarReactButtonView != null) {
            titleBarReactButtonView.sendComponentStop(ComponentType.Button);
        }
    }

    public boolean isRendered() {
        return !this.button.component.componentId.hasValue() || super.isRendered();
    }

    public void sendOnNavigationButtonPressed(String str) {
        Intrinsics.checkNotNullParameter(str, "buttonId");
        ViewGroup view = getView();
        Intrinsics.checkNotNull(view);
        ((TitleBarReactButtonView) view).sendOnNavigationButtonPressed(str);
    }

    public String getCurrentComponentName() {
        Object obj = this.button.component.name.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (String) obj;
    }

    public TitleBarReactButtonView createView() {
        T create = this.viewCreator.create(getActivity(), this.button.component);
        this.view = create;
        Intrinsics.checkNotNullExpressionValue(create, "apply(...)");
        return create;
    }

    public boolean onMenuItemClick(MenuItem menuItem2) {
        Intrinsics.checkNotNullParameter(menuItem2, "item");
        this.onPressListener.onPress(this.button);
        return true;
    }

    public final boolean areButtonsEqual(ButtonController buttonController) {
        Intrinsics.checkNotNullParameter(buttonController, "other");
        if (buttonController == this) {
            return true;
        }
        if (!Intrinsics.areEqual(buttonController.getId(), getId())) {
            return false;
        }
        return this.button.equals(buttonController.button);
    }

    public final void applyNavigationIcon(Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        this.presenter.applyNavigationIcon(toolbar, new ButtonController$applyNavigationIcon$1(this));
    }

    public Unit applyColor(Toolbar toolbar, ThemeColour themeColour) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(themeColour, "color");
        MenuItem menuItem2 = this.menuItem;
        if (menuItem2 == null) {
            return null;
        }
        this.presenter.applyColor(toolbar, menuItem2, themeColour);
        return Unit.INSTANCE;
    }

    public Unit applyDisabledColor(Toolbar toolbar, ThemeColour themeColour) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(themeColour, "disabledColour");
        MenuItem menuItem2 = this.menuItem;
        if (menuItem2 == null) {
            return null;
        }
        this.presenter.applyDisabledColor(toolbar, menuItem2, themeColour);
        return Unit.INSTANCE;
    }

    public Unit applyBackgroundColor(Toolbar toolbar, ThemeColour themeColour) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(themeColour, "color");
        MenuItem menuItem2 = this.menuItem;
        if (menuItem2 == null) {
            return null;
        }
        this.presenter.applyBackgroundColor(toolbar, menuItem2, themeColour);
        return Unit.INSTANCE;
    }

    public final void addToMenu(ButtonBar buttonBar, int i) {
        Intrinsics.checkNotNullParameter(buttonBar, "buttonBar");
        if (!this.button.component.hasValue() || !buttonBar.containsButton(this.menuItem, i)) {
            buttonBar.getMenu().removeItem(this.button.getIntId());
            MenuItem addButton = buttonBar.addButton(0, this.button.getIntId(), i, this.presenter.getStyledText());
            if (addButton != null) {
                addButton.setOnMenuItemClickListener(this);
                this.presenter.applyOptions(buttonBar, addButton, new ButtonController$addToMenu$1$1(this));
            } else {
                addButton = null;
            }
            this.menuItem = addButton;
        }
    }
}
