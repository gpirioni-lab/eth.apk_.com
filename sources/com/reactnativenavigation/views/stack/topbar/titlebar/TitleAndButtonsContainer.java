package com.reactnativenavigation.views.stack.topbar.titlebar;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.reactnativenavigation.options.Alignment;
import com.reactnativenavigation.options.FontOptions;
import com.reactnativenavigation.options.params.ThemeColour;
import com.reactnativenavigation.options.parsers.TypefaceLoader;
import com.reactnativenavigation.utils.ViewExtensionsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TitleAndButtonsContainer.kt */
public final class TitleAndButtonsContainer extends ViewGroup {
    private View component;
    private ButtonBar leftButtonBar;
    private ButtonBar rightButtonBar;
    private Alignment titleComponentAlignment = Alignment.Default;
    private TitleSubTitleLayout titleSubTitleBar;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TitleAndButtonsContainer(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleSubTitleBar = new TitleSubTitleLayout(context);
        this.leftButtonBar = new ButtonBar(context);
        this.rightButtonBar = new ButtonBar(context);
        addView(this.leftButtonBar, new ViewGroup.LayoutParams(-2, -1));
        addView(this.titleSubTitleBar, new ViewGroup.LayoutParams(-2, -1));
        addView(this.rightButtonBar, new ViewGroup.LayoutParams(-2, -1));
    }

    private final void setTitleComponentAlignment(Alignment alignment) {
        if (this.titleComponentAlignment != alignment) {
            this.titleComponentAlignment = alignment;
            requestLayout();
        }
    }

    public final void animateLeftButtons(boolean z) {
        this.leftButtonBar.setShouldAnimate(z);
    }

    public final void animateRightButtons(boolean z) {
        this.rightButtonBar.setShouldAnimate(z);
    }

    public final ButtonBar getLeftButtonBar() {
        return this.leftButtonBar;
    }

    public final ButtonBar getRightButtonBar() {
        return this.rightButtonBar;
    }

    public static /* synthetic */ void setComponent$default(TitleAndButtonsContainer titleAndButtonsContainer, View view, Alignment alignment, int i, Object obj) {
        if ((i & 2) != 0) {
            alignment = Alignment.Default;
        }
        titleAndButtonsContainer.setComponent(view, alignment);
    }

    public final void setComponent(View view, Alignment alignment) {
        Intrinsics.checkNotNullParameter(view, "component");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        if (!Intrinsics.areEqual(this.component, view)) {
            clearTitle();
            this.component = view;
            addView(view, new ViewGroup.LayoutParams(-2, -2));
            setTitleComponentAlignment(alignment);
        }
    }

    public final void setTitle(CharSequence charSequence) {
        clearComponent();
        this.titleSubTitleBar.setVisibility(0);
        this.titleSubTitleBar.setTitle(charSequence);
    }

    public final void setSubtitle(CharSequence charSequence) {
        clearComponent();
        this.titleSubTitleBar.setVisibility(0);
        this.titleSubTitleBar.setSubtitle(charSequence);
    }

    public final void setTitleBarAlignment(Alignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        setTitleComponentAlignment(alignment);
    }

    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        View view = this.component;
        if (view != null) {
            view.setLayoutDirection(i);
        }
        this.titleSubTitleBar.setLayoutDirection(i);
        this.rightButtonBar.setLayoutDirection(i);
        ButtonBar buttonBar = this.leftButtonBar;
        if (ViewExtensionsKt.isRTL(this)) {
            i = 1;
        }
        buttonBar.setLayoutDirection(i);
    }

    public final void setSubTitleTextAlignment(Alignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.titleSubTitleBar.setSubTitleAlignment(alignment);
    }

    public final void setTitleTextAlignment(Alignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.titleSubTitleBar.setTitleAlignment(alignment);
    }

    public final void setBackgroundColor(ThemeColour themeColour) {
        Intrinsics.checkNotNullParameter(themeColour, "color");
        if (themeColour.hasValue()) {
            setBackgroundColor(themeColour.get());
        }
    }

    public final void setTitleFontSize(float f) {
        this.titleSubTitleBar.setTitleFontSize(f);
    }

    public final void setTitleTypeface(TypefaceLoader typefaceLoader, FontOptions fontOptions) {
        Intrinsics.checkNotNullParameter(typefaceLoader, "typefaceLoader");
        Intrinsics.checkNotNullParameter(fontOptions, "font");
        this.titleSubTitleBar.setTitleTypeface(typefaceLoader, fontOptions);
    }

    public final void setSubtitleTypeface(TypefaceLoader typefaceLoader, FontOptions fontOptions) {
        Intrinsics.checkNotNullParameter(typefaceLoader, "typefaceLoader");
        Intrinsics.checkNotNullParameter(fontOptions, "font");
        this.titleSubTitleBar.setSubtitleTypeface(typefaceLoader, fontOptions);
    }

    public final void setSubtitleFontSize(float f) {
        this.titleSubTitleBar.setSubtitleFontSize(f);
    }

    public final void setSubtitleColor(int i) {
        this.titleSubTitleBar.setSubtitleTextColor(i);
    }

    public final void setTitleColor(int i) {
        this.titleSubTitleBar.setTitleTextColor(i);
    }

    public final String getTitle() {
        return this.titleSubTitleBar.getTitle();
    }

    public final void clearTitle() {
        this.titleSubTitleBar.clear();
        clearComponent();
    }

    public final void setTestId(String str) {
        Intrinsics.checkNotNullParameter(str, "testId");
        this.titleSubTitleBar.setTestId(str);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View titleComponent$react_native_navigation_reactNative71Release = getTitleComponent$react_native_navigation_reactNative71Release();
        boolean z2 = this.titleComponentAlignment == Alignment.Center;
        int i5 = i3 - i;
        boolean isRTL = ViewExtensionsKt.isRTL(this);
        int measuredWidth = titleComponent$react_native_navigation_reactNative71Release.getMeasuredWidth();
        int measuredHeight = titleComponent$react_native_navigation_reactNative71Release.getMeasuredHeight();
        int measuredWidth2 = this.leftButtonBar.getMeasuredWidth();
        Pair resolveHorizontalTitleBoundsLimit = TitleAndButtonsMeasurerKt.resolveHorizontalTitleBoundsLimit(i5, measuredWidth, measuredWidth2, this.rightButtonBar.getMeasuredWidth(), z2, isRTL);
        int intValue = ((Number) resolveHorizontalTitleBoundsLimit.component1()).intValue();
        int intValue2 = ((Number) resolveHorizontalTitleBoundsLimit.component2()).intValue();
        Pair resolveVerticalTitleBoundsLimit = TitleAndButtonsMeasurerKt.resolveVerticalTitleBoundsLimit(i4 - i2, measuredHeight);
        int intValue3 = ((Number) resolveVerticalTitleBoundsLimit.component1()).intValue();
        int intValue4 = ((Number) resolveVerticalTitleBoundsLimit.component2()).intValue();
        Pair resolveLeftButtonsBounds = TitleAndButtonsMeasurerKt.resolveLeftButtonsBounds(i5, measuredWidth2, isRTL);
        int intValue5 = ((Number) resolveLeftButtonsBounds.component1()).intValue();
        int intValue6 = ((Number) resolveLeftButtonsBounds.component2()).intValue();
        Pair resolveRightButtonsBounds = TitleAndButtonsMeasurerKt.resolveRightButtonsBounds(i5, this.rightButtonBar.getMeasuredWidth(), isRTL);
        int intValue7 = ((Number) resolveRightButtonsBounds.component1()).intValue();
        int intValue8 = ((Number) resolveRightButtonsBounds.component2()).intValue();
        this.leftButtonBar.layout(intValue5, i2, intValue6, i4);
        this.rightButtonBar.layout(intValue7, i2, intValue8, i4);
        titleComponent$react_native_navigation_reactNative71Release.layout(intValue, intValue3, intValue2, intValue4);
        measureTextTitleEnsureTruncatedEndIfNeeded(intValue2, intValue, titleComponent$react_native_navigation_reactNative71Release, z2);
    }

    private final void measureTextTitleEnsureTruncatedEndIfNeeded(int i, int i2, View view, boolean z) {
        int i3;
        int i4;
        if (this.component == null && (i3 = i - i2) != view.getMeasuredWidth()) {
            if (z) {
                i4 = 0;
            } else {
                i4 = TitleAndButtonsMeasurerKt.getDEFAULT_LEFT_MARGIN_PX() * 2;
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(i3 + i4, 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        measureTitleComponentExact(mode, size, size2);
        setMeasuredDimension(size, size2);
    }

    private final void measureTitleComponentExact(int i, int i2, int i3) {
        if (i == 1073741824) {
            View titleComponent$react_native_navigation_reactNative71Release = getTitleComponent$react_native_navigation_reactNative71Release();
            this.rightButtonBar.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
            this.leftButtonBar.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
            int measuredWidth = this.rightButtonBar.getMeasuredWidth();
            int measuredWidth2 = this.leftButtonBar.getMeasuredWidth();
            boolean z = this.titleComponentAlignment == Alignment.Center;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
            int makeTitleAtMostWidthMeasureSpec = TitleAndButtonsMeasurerKt.makeTitleAtMostWidthMeasureSpec(i2, measuredWidth, measuredWidth2, z);
            if (titleComponent$react_native_navigation_reactNative71Release instanceof TitleBarReactView) {
                ((TitleBarReactView) titleComponent$react_native_navigation_reactNative71Release).setCentered(z);
            }
            titleComponent$react_native_navigation_reactNative71Release.measure(makeTitleAtMostWidthMeasureSpec, makeMeasureSpec);
        }
    }

    private final Unit clearComponent() {
        View view = this.component;
        if (view == null) {
            return null;
        }
        ViewExtensionsKt.removeFromParent(view);
        this.component = null;
        return Unit.INSTANCE;
    }

    public final View getTitleComponent$react_native_navigation_reactNative71Release() {
        View view = this.component;
        return view == null ? this.titleSubTitleBar : view;
    }

    public final View getComponent() {
        return this.component;
    }

    public final void setTitleSubtitleLayout(TitleSubTitleLayout titleSubTitleLayout) {
        Intrinsics.checkNotNullParameter(titleSubTitleLayout, "layout");
        removeView(this.titleSubTitleBar);
        this.titleSubTitleBar = titleSubTitleLayout;
        addView(titleSubTitleLayout, new ViewGroup.LayoutParams(-2, -1));
    }

    public final void setButtonBars(ButtonBar buttonBar, ButtonBar buttonBar2) {
        Intrinsics.checkNotNullParameter(buttonBar, "left");
        Intrinsics.checkNotNullParameter(buttonBar2, "right");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(this.leftButtonBar.getLayoutParams());
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(this.rightButtonBar.getLayoutParams());
        removeView(this.leftButtonBar);
        removeView(this.rightButtonBar);
        addView(buttonBar, layoutParams);
        addView(buttonBar2, layoutParams2);
        this.leftButtonBar = buttonBar;
        this.rightButtonBar = buttonBar2;
    }

    public final TitleSubTitleLayout getTitleSubtitleBar() {
        return this.titleSubTitleBar;
    }
}
