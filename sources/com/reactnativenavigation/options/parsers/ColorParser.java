package com.reactnativenavigation.options.parsers;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.WritableMap;
import com.reactnativenavigation.options.params.Colour;
import com.reactnativenavigation.options.params.DontApplyColour;
import com.reactnativenavigation.options.params.NullColor;
import com.reactnativenavigation.options.params.ReactPlatformColor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ColorParser.kt */
public final class ColorParser {
    public static final ColorParser INSTANCE = new ColorParser();
    private static final String KEY_RESOURCE_PATHS = "resource_paths";
    private static final String VAL_NO_COLOR = "NoColor";

    private ColorParser() {
    }

    public static final Colour parse(Context context, JSONObject jSONObject, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        if (jSONObject.has(KEY_RESOURCE_PATHS)) {
            WritableMap convert = JSONParser.convert(jSONObject);
            Intrinsics.checkNotNullExpressionValue(convert, "convert(...)");
            return new ReactPlatformColor(convert);
        }
        Object opt = jSONObject.opt(str);
        if (opt == null) {
            z = true;
        } else {
            z = Intrinsics.areEqual(opt, VAL_NO_COLOR);
        }
        if (z) {
            return new DontApplyColour();
        }
        if (opt instanceof Integer) {
            return new Colour(jSONObject.optInt(str));
        }
        if (!(opt instanceof JSONObject)) {
            return new NullColor();
        }
        Integer color = ColorPropConverter.getColor(opt, context);
        if (color != null) {
            return new Colour(color.intValue());
        }
        return new NullColor();
    }
}
