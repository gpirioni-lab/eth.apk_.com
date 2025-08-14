package com.reactnativenavigation.options.params;

import android.content.Context;
import com.reactnativenavigation.options.parsers.ColorParser;
import com.reactnativenavigation.utils.ContextKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ThemeColour.kt */
public class ThemeColour {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private Colour darkColor;
    private Colour lightColor;

    public static final ThemeColour of(int i) {
        return Companion.of(i);
    }

    public static final ThemeColour of(int i, int i2) {
        return Companion.of(i, i2);
    }

    public static final ThemeColour parse(Context context, JSONObject jSONObject) {
        return Companion.parse(context, jSONObject);
    }

    public static final ThemeColour transparent() {
        return Companion.transparent();
    }

    public ThemeColour(Colour colour, Colour colour2) {
        Intrinsics.checkNotNullParameter(colour, "lightColor");
        Intrinsics.checkNotNullParameter(colour2, "darkColor");
        this.lightColor = colour;
        this.darkColor = colour2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ThemeColour(Colour colour) {
        this(colour, colour);
        Intrinsics.checkNotNullParameter(colour, "color");
    }

    private final Colour selectedColor() {
        return ContextKt.isDarkMode() ? this.darkColor : this.lightColor;
    }

    public final Integer get(Integer num) {
        return (Integer) selectedColor().get(num);
    }

    public final int get() {
        Object obj = selectedColor().get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Number) obj).intValue();
    }

    public boolean hasValue() {
        return selectedColor().hasValue();
    }

    public final boolean hasTransparency() {
        return selectedColor().hasTransparency();
    }

    public final boolean canApplyValue() {
        return selectedColor().canApplyValue();
    }

    /* compiled from: ThemeColour.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ThemeColour of(int i) {
            return new ThemeColour(new Colour(i), new Colour(i));
        }

        public final ThemeColour of(int i, int i2) {
            return new ThemeColour(new Colour(i), new Colour(i2));
        }

        public final ThemeColour parse(Context context, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (jSONObject != null) {
                return new ThemeColour(ColorParser.parse(context, jSONObject, "light"), ColorParser.parse(context, jSONObject, "dark"));
            }
            return new NullThemeColour();
        }

        public final ThemeColour transparent() {
            return of(0);
        }
    }
}
