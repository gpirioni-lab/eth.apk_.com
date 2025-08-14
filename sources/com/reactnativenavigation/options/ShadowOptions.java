package com.reactnativenavigation.options;

import com.reactnativenavigation.options.params.Fraction;
import com.reactnativenavigation.options.params.NullFraction;
import com.reactnativenavigation.options.params.NullThemeColour;
import com.reactnativenavigation.options.params.ThemeColour;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShadowOptions.kt */
public class ShadowOptions {
    private ThemeColour color;
    private Fraction opacity;
    private Fraction radius;

    public ShadowOptions() {
        this((ThemeColour) null, (Fraction) null, (Fraction) null, 7, (DefaultConstructorMarker) null);
    }

    public ShadowOptions(ThemeColour themeColour, Fraction fraction, Fraction fraction2) {
        Intrinsics.checkNotNullParameter(themeColour, "color");
        Intrinsics.checkNotNullParameter(fraction, "radius");
        Intrinsics.checkNotNullParameter(fraction2, "opacity");
        this.color = themeColour;
        this.radius = fraction;
        this.opacity = fraction2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShadowOptions(ThemeColour themeColour, Fraction fraction, Fraction fraction2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new NullThemeColour() : themeColour, (i & 2) != 0 ? new NullFraction() : fraction, (i & 4) != 0 ? new NullFraction() : fraction2);
    }

    public final ThemeColour getColor() {
        return this.color;
    }

    public final Fraction getOpacity() {
        return this.opacity;
    }

    public final Fraction getRadius() {
        return this.radius;
    }

    public final void setColor(ThemeColour themeColour) {
        Intrinsics.checkNotNullParameter(themeColour, "<set-?>");
        this.color = themeColour;
    }

    public final void setOpacity(Fraction fraction) {
        Intrinsics.checkNotNullParameter(fraction, "<set-?>");
        this.opacity = fraction;
    }

    public final void setRadius(Fraction fraction) {
        Intrinsics.checkNotNullParameter(fraction, "<set-?>");
        this.radius = fraction;
    }

    public final ShadowOptions copy() {
        return new ShadowOptions(this.color, this.radius, this.opacity);
    }

    public final ShadowOptions mergeWith(ShadowOptions shadowOptions) {
        Intrinsics.checkNotNullParameter(shadowOptions, "other");
        if (shadowOptions.color.hasValue()) {
            this.color = shadowOptions.color;
        }
        if (shadowOptions.opacity.hasValue()) {
            this.opacity = shadowOptions.opacity;
        }
        if (shadowOptions.radius.hasValue()) {
            this.radius = shadowOptions.radius;
        }
        return this;
    }

    public static /* synthetic */ ShadowOptions mergeWithDefaults$default(ShadowOptions shadowOptions, ShadowOptions shadowOptions2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                shadowOptions2 = NullShadowOptions.INSTANCE;
            }
            return shadowOptions.mergeWithDefaults(shadowOptions2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mergeWithDefaults");
    }

    public final ShadowOptions mergeWithDefaults(ShadowOptions shadowOptions) {
        Intrinsics.checkNotNullParameter(shadowOptions, "defaultOptions");
        if (!this.color.hasValue()) {
            this.color = shadowOptions.color;
        }
        if (!this.opacity.hasValue()) {
            this.opacity = shadowOptions.opacity;
        }
        if (!this.radius.hasValue()) {
            this.radius = shadowOptions.radius;
        }
        return this;
    }

    public boolean hasValue() {
        return this.color.hasValue() || this.radius.hasValue() || this.opacity.hasValue();
    }
}
