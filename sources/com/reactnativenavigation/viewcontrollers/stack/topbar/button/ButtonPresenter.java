package com.reactnativenavigation.viewcontrollers.stack.topbar.button;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.MenuItemCompat;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import com.reactnativenavigation.options.ButtonOptions;
import com.reactnativenavigation.options.params.DensityPixel;
import com.reactnativenavigation.options.params.ThemeColour;
import com.reactnativenavigation.options.parsers.TypefaceLoader;
import com.reactnativenavigation.utils.ArrayUtils;
import com.reactnativenavigation.utils.ViewUtils;
import com.reactnativenavigation.views.stack.topbar.titlebar.IconBackgroundDrawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonPresenter.kt */
public class ButtonPresenter {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final int DISABLED_COLOR = -3355444;
    /* access modifiers changed from: private */
    public final ButtonOptions button;
    private final Context context;
    private final IconResolver iconResolver;

    /* compiled from: ButtonPresenter.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ButtonPresenter(Context context2, ButtonOptions buttonOptions, IconResolver iconResolver2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(buttonOptions, "button");
        Intrinsics.checkNotNullParameter(iconResolver2, "iconResolver");
        this.context = context2;
        this.button = buttonOptions;
        this.iconResolver = iconResolver2;
    }

    public final SpannableString getStyledText() {
        SpannableString spannableString = new SpannableString((CharSequence) this.button.text.get(""));
        spannableString.setSpan(new ButtonSpan(this.context, this.button, (TypefaceLoader) null, 4, (DefaultConstructorMarker) null), 0, this.button.text.length(), 34);
        return spannableString;
    }

    public void tint(Drawable drawable, int i) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    public final void applyOptions(Toolbar toolbar, MenuItem menuItem, Function0 function0) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(function0, "viewCreator");
        applyShowAsAction(menuItem);
        applyEnabled(menuItem);
        applyComponent(menuItem, function0);
        applyAccessibilityLabel(menuItem);
        applyIcon(menuItem);
        applyOptionsDirectlyOnView(toolbar, menuItem, new ButtonPresenter$applyOptions$1(this));
    }

    public final void applyColor(Toolbar toolbar, MenuItem menuItem, ThemeColour themeColour) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(themeColour, "color");
        this.button.color = themeColour;
        applyIcon(menuItem);
        applyOptionsDirectlyOnView(toolbar, menuItem, new ButtonPresenter$applyColor$1(this));
    }

    public final void applyDisabledColor(Toolbar toolbar, MenuItem menuItem, ThemeColour themeColour) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(themeColour, "disabledColor");
        this.button.disabledColor = themeColour;
        applyIcon(menuItem);
        applyOptionsDirectlyOnView(toolbar, menuItem, new ButtonPresenter$applyDisabledColor$1(this));
    }

    public final void applyBackgroundColor(Toolbar toolbar, MenuItem menuItem, ThemeColour themeColour) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(themeColour, "color");
        this.button.iconBackground.color = themeColour;
        applyIcon(menuItem);
    }

    private final void applyAccessibilityLabel(MenuItem menuItem) {
        if (!this.button.accessibilityLabel.hasValue()) {
            return;
        }
        if (this.button.component.hasValue()) {
            View actionView = menuItem.getActionView();
            if (actionView != null) {
                actionView.setContentDescription((CharSequence) this.button.accessibilityLabel.get());
                return;
            }
            return;
        }
        MenuItemCompat.setContentDescription(menuItem, (CharSequence) this.button.accessibilityLabel.get());
    }

    private final void applyOptionsDirectlyOnView(Toolbar toolbar, MenuItem menuItem, Function1 function1) {
        Intrinsics.checkNotNullExpressionValue(OneShotPreDrawListener.add(toolbar, new ButtonPresenter$applyOptionsDirectlyOnView$$inlined$doOnPreDraw$1(toolbar, this, function1, menuItem, toolbar)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
    }

    private final void applyComponent(MenuItem menuItem, Function0 function0) {
        if (this.button.hasComponent()) {
            menuItem.setActionView((View) function0.invoke());
        }
    }

    private final void applyEnabled(MenuItem menuItem) {
        menuItem.setEnabled(this.button.enabled.isTrueOrUndefined());
    }

    private final Drawable applyIconBackgroundDrawable(Drawable drawable) {
        Integer num;
        if (!this.button.iconBackground.hasValue()) {
            return drawable;
        }
        Integer num2 = (Integer) this.button.iconBackground.width.get(Integer.valueOf(drawable.getIntrinsicWidth()));
        Intrinsics.checkNotNull(num2);
        int max = Math.max(num2.intValue(), drawable.getIntrinsicWidth());
        Integer num3 = (Integer) this.button.iconBackground.height.get(Integer.valueOf(drawable.getIntrinsicHeight()));
        Intrinsics.checkNotNull(num3);
        int max2 = Math.max(num3.intValue(), drawable.getIntrinsicHeight());
        ButtonOptions buttonOptions = this.button;
        DensityPixel densityPixel = buttonOptions.iconBackground.cornerRadius;
        if (buttonOptions.enabled.isTrueOrUndefined()) {
            num = this.button.iconBackground.color.get((Integer) null);
        } else {
            num = this.button.iconBackground.disabledColor.get((Integer) null);
        }
        Intrinsics.checkNotNull(densityPixel);
        return new IconBackgroundDrawable(drawable, densityPixel, max, max2, getIconColor(), num);
    }

    private final void applyIcon(MenuItem menuItem) {
        if (this.button.hasIcon()) {
            this.iconResolver.resolve(this.button, new ButtonPresenter$$ExternalSyntheticLambda2(this, menuItem));
        }
    }

    /* access modifiers changed from: private */
    public static final void applyIcon$lambda$4(ButtonPresenter buttonPresenter, MenuItem menuItem, Drawable drawable) {
        Intrinsics.checkNotNullParameter(buttonPresenter, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
        if (drawable != null) {
            buttonPresenter.setIconColor(drawable);
            menuItem.setIcon(buttonPresenter.applyIconBackgroundDrawable(drawable));
        }
    }

    private final void applyShowAsAction(MenuItem menuItem) {
        if (this.button.showAsAction.hasValue()) {
            Object obj = this.button.showAsAction.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            menuItem.setShowAsAction(((Number) obj).intValue());
        }
    }

    /* access modifiers changed from: private */
    public final void applyTestId(View view) {
        if (this.button.testId.hasValue()) {
            view.setTag(this.button.testId.get());
        }
    }

    /* access modifiers changed from: private */
    public final void applyTextColor(View view) {
        if (!(view instanceof TextView)) {
            return;
        }
        if (!this.button.enabled.isTrueOrUndefined()) {
            Integer num = this.button.disabledColor.get(Integer.valueOf(DISABLED_COLOR));
            Intrinsics.checkNotNull(num);
            ((TextView) view).setTextColor(num.intValue());
        } else if (this.button.color.hasValue()) {
            ((TextView) view).setTextColor(this.button.color.get());
        }
    }

    /* access modifiers changed from: private */
    public final void applyAllCaps(View view) {
        if (view instanceof TextView) {
            Object obj = this.button.allCaps.get(Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((TextView) view).setAllCaps(((Boolean) obj).booleanValue());
        }
    }

    /* access modifiers changed from: private */
    public final boolean isIconButtonView(TextView textView, MenuItem menuItem) {
        return this.button.icon.hasValue() && ArrayUtils.contains(textView.getCompoundDrawables(), menuItem.getIcon());
    }

    /* access modifiers changed from: private */
    public final boolean isTextualButtonView(TextView textView) {
        return this.button.text.hasValue() && Intrinsics.areEqual(this.button.text.get(), textView.getText().toString());
    }

    public final void applyNavigationIcon(Toolbar toolbar, Function1 function1) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(function1, "onPress");
        this.iconResolver.resolve(this.button, new ButtonPresenter$$ExternalSyntheticLambda1(this, toolbar, function1));
    }

    /* access modifiers changed from: private */
    public static final void applyNavigationIcon$lambda$7(ButtonPresenter buttonPresenter, Toolbar toolbar, Function1 function1, Drawable drawable) {
        Intrinsics.checkNotNullParameter(buttonPresenter, "this$0");
        Intrinsics.checkNotNullParameter(toolbar, "$toolbar");
        Intrinsics.checkNotNullParameter(function1, "$onPress");
        Intrinsics.checkNotNullParameter(drawable, "icon");
        buttonPresenter.setIconColor(drawable);
        toolbar.setNavigationOnClickListener(new ButtonPresenter$$ExternalSyntheticLambda0(function1, buttonPresenter));
        toolbar.setNavigationIcon((Drawable) null);
        toolbar.setNavigationIcon(drawable);
        buttonPresenter.setLeftButtonTestId(toolbar);
        if (buttonPresenter.button.accessibilityLabel.hasValue()) {
            toolbar.setNavigationContentDescription((CharSequence) buttonPresenter.button.accessibilityLabel.get());
        }
    }

    /* access modifiers changed from: private */
    public static final void applyNavigationIcon$lambda$7$lambda$6(Function1 function1, ButtonPresenter buttonPresenter, View view) {
        Intrinsics.checkNotNullParameter(function1, "$onPress");
        Intrinsics.checkNotNullParameter(buttonPresenter, "this$0");
        function1.invoke(buttonPresenter.button);
    }

    private final void setIconColor(Drawable drawable) {
        Integer iconColor = getIconColor();
        if (iconColor != null) {
            tint(drawable, iconColor.intValue());
        }
    }

    private final Integer getIconColor() {
        if (this.button.disableIconTint.isTrue()) {
            return null;
        }
        if (this.button.enabled.isTrueOrUndefined() && this.button.color.hasValue()) {
            return Integer.valueOf(this.button.color.get());
        }
        if (this.button.enabled.isFalse()) {
            return this.button.disabledColor.get(Integer.valueOf(DISABLED_COLOR));
        }
        return null;
    }

    private final void setLeftButtonTestId(Toolbar toolbar) {
        if (this.button.testId.hasValue()) {
            toolbar.post(new ButtonPresenter$$ExternalSyntheticLambda3(toolbar, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void setLeftButtonTestId$lambda$10(Toolbar toolbar, ButtonPresenter buttonPresenter) {
        Intrinsics.checkNotNullParameter(toolbar, "$toolbar");
        Intrinsics.checkNotNullParameter(buttonPresenter, "this$0");
        ImageButton imageButton = (ImageButton) ViewUtils.findChildByClass(toolbar, ImageButton.class);
        if (imageButton != null) {
            imageButton.setTag(buttonPresenter.button.testId.get());
            ViewCompat.setAccessibilityDelegate(imageButton, new ButtonPresenter$setLeftButtonTestId$1$1$WixAccessibilityDelegateCompat());
        }
    }
}
