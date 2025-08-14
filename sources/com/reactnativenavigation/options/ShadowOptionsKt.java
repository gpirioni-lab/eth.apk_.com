package com.reactnativenavigation.options;

import android.content.Context;
import com.reactnativenavigation.options.params.Fraction;
import com.reactnativenavigation.options.params.ThemeColour;
import com.reactnativenavigation.options.parsers.FractionParser;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ShadowOptions.kt */
public final class ShadowOptionsKt {
    public static final ShadowOptions parseShadowOptions(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (jSONObject == null) {
            return NullShadowOptions.INSTANCE;
        }
        ThemeColour parse = ThemeColour.Companion.parse(context, jSONObject.optJSONObject("color"));
        Fraction parse2 = FractionParser.parse(jSONObject, "radius");
        Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
        Fraction parse3 = FractionParser.parse(jSONObject, "opacity");
        Intrinsics.checkNotNullExpressionValue(parse3, "parse(...)");
        return new ShadowOptions(parse, parse2, parse3);
    }
}
