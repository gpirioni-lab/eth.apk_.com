package com.reactnativenavigation.options;

import com.reactnativenavigation.options.params.Fraction;
import com.reactnativenavigation.options.params.ThemeColour;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ShadowOptions.kt */
public final class NullShadowOptions extends ShadowOptions {
    public static final NullShadowOptions INSTANCE = new NullShadowOptions();

    public boolean hasValue() {
        return false;
    }

    private NullShadowOptions() {
        super((ThemeColour) null, (Fraction) null, (Fraction) null, 7, (DefaultConstructorMarker) null);
    }
}
