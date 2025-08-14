package com.reactnativenavigation.options.parsers;

import com.reactnativenavigation.options.FontOptions;
import com.reactnativenavigation.options.params.Text;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONObject;

/* compiled from: FontParser.kt */
public final class FontParser {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    public static final FontOptions parse(JSONObject jSONObject) {
        return Companion.parse(jSONObject);
    }

    /* compiled from: FontParser.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FontOptions parse(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, MessageBundle.TITLE_ENTRY);
            FontOptions fontOptions = new FontOptions();
            Text parse = TextParser.parse(jSONObject, "fontFamily");
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            fontOptions.setFontFamily(parse);
            Text parse2 = TextParser.parse(jSONObject, "fontStyle");
            Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
            fontOptions.setFontStyle(parse2);
            Text parse3 = TextParser.parse(jSONObject, "fontWeight");
            Intrinsics.checkNotNullExpressionValue(parse3, "parse(...)");
            fontOptions.setFontWeight(parse3);
            return fontOptions;
        }
    }
}
