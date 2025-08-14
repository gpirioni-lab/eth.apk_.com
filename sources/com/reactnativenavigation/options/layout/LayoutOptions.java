package com.reactnativenavigation.options.layout;

import android.content.Context;
import com.reactnativenavigation.options.LayoutDirection;
import com.reactnativenavigation.options.OrientationOptions;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.options.params.NullBool;
import com.reactnativenavigation.options.params.NullNumber;
import com.reactnativenavigation.options.params.NullThemeColour;
import com.reactnativenavigation.options.params.Number;
import com.reactnativenavigation.options.params.ThemeColour;
import com.reactnativenavigation.options.parsers.BoolParser;
import com.reactnativenavigation.options.parsers.NumberParser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: LayoutOptions.kt */
public final class LayoutOptions {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public Bool adjustResize = new NullBool();
    public ThemeColour backgroundColor = new NullThemeColour();
    public ThemeColour componentBackgroundColor = new NullThemeColour();
    public LayoutDirection direction = LayoutDirection.DEFAULT;
    private LayoutInsets insets = new LayoutInsets((Integer) null, (Integer) null, (Integer) null, (Integer) null, 15, (DefaultConstructorMarker) null);
    public OrientationOptions orientation = new OrientationOptions();
    public Number topMargin = new NullNumber();

    public static final LayoutOptions parse(Context context, JSONObject jSONObject) {
        return Companion.parse(context, jSONObject);
    }

    public final LayoutInsets getInsets() {
        return this.insets;
    }

    public final void setInsets(LayoutInsets layoutInsets) {
        Intrinsics.checkNotNullParameter(layoutInsets, "<set-?>");
        this.insets = layoutInsets;
    }

    public final void mergeWith(LayoutOptions layoutOptions) {
        Intrinsics.checkNotNullParameter(layoutOptions, "other");
        if (layoutOptions.backgroundColor.hasValue()) {
            this.backgroundColor = layoutOptions.backgroundColor;
        }
        if (layoutOptions.componentBackgroundColor.hasValue()) {
            this.componentBackgroundColor = layoutOptions.componentBackgroundColor;
        }
        if (layoutOptions.topMargin.hasValue()) {
            this.topMargin = layoutOptions.topMargin;
        }
        if (layoutOptions.orientation.hasValue()) {
            this.orientation = layoutOptions.orientation;
        }
        if (layoutOptions.direction.hasValue()) {
            this.direction = layoutOptions.direction;
        }
        if (layoutOptions.adjustResize.hasValue()) {
            this.adjustResize = layoutOptions.adjustResize;
        }
        this.insets.merge(layoutOptions.insets, (LayoutInsets) null);
    }

    public final void mergeWithDefault(LayoutOptions layoutOptions) {
        Intrinsics.checkNotNullParameter(layoutOptions, "defaultOptions");
        if (!this.backgroundColor.hasValue()) {
            this.backgroundColor = layoutOptions.backgroundColor;
        }
        if (!this.componentBackgroundColor.hasValue()) {
            this.componentBackgroundColor = layoutOptions.componentBackgroundColor;
        }
        if (!this.topMargin.hasValue()) {
            this.topMargin = layoutOptions.topMargin;
        }
        if (!this.orientation.hasValue()) {
            this.orientation = layoutOptions.orientation;
        }
        if (!this.direction.hasValue()) {
            this.direction = layoutOptions.direction;
        }
        if (!this.adjustResize.hasValue()) {
            this.adjustResize = layoutOptions.adjustResize;
        }
        this.insets.merge((LayoutInsets) null, layoutOptions.insets);
    }

    /* compiled from: LayoutOptions.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LayoutOptions parse(Context context, JSONObject jSONObject) {
            LayoutOptions layoutOptions = new LayoutOptions();
            if (jSONObject == null) {
                return layoutOptions;
            }
            ThemeColour.Companion companion = ThemeColour.Companion;
            Intrinsics.checkNotNull(context);
            layoutOptions.backgroundColor = companion.parse(context, jSONObject.optJSONObject("backgroundColor"));
            layoutOptions.componentBackgroundColor = companion.parse(context, jSONObject.optJSONObject("componentBackgroundColor"));
            Number parse = NumberParser.parse(jSONObject, "topMargin");
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            layoutOptions.topMargin = parse;
            layoutOptions.setInsets(LayoutInsets.Companion.parse(jSONObject.optJSONObject("insets")));
            OrientationOptions parse2 = OrientationOptions.parse(jSONObject);
            Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
            layoutOptions.orientation = parse2;
            LayoutDirection fromString = LayoutDirection.fromString(jSONObject.optString("direction", ""));
            Intrinsics.checkNotNullExpressionValue(fromString, "fromString(...)");
            layoutOptions.direction = fromString;
            Bool parse3 = BoolParser.parse(jSONObject, "adjustResize");
            Intrinsics.checkNotNullExpressionValue(parse3, "parse(...)");
            layoutOptions.adjustResize = parse3;
            return layoutOptions;
        }
    }
}
