package com.reactnativenavigation.options;

import android.graphics.Typeface;
import com.reactnativenavigation.options.params.NullText;
import com.reactnativenavigation.options.params.Text;
import com.reactnativenavigation.options.parsers.TypefaceLoader;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontOptions.kt */
public final class FontOptions {
    private Typeface _typeface;
    private Text fontFamily = new NullText();
    private Text fontStyle = new NullText();
    private Text fontWeight = new NullText();
    private boolean isDirty;

    public final FontOptions get() {
        return get$default(this, (FontOptions) null, 1, (Object) null);
    }

    public final Typeface getTypeface(TypefaceLoader typefaceLoader) {
        Intrinsics.checkNotNullParameter(typefaceLoader, "typefaceLoader");
        return getTypeface$default(this, typefaceLoader, (Typeface) null, 2, (Object) null);
    }

    public final Text getFontFamily() {
        return this.fontFamily;
    }

    public final void setFontFamily(Text text) {
        Intrinsics.checkNotNullParameter(text, "value");
        this.fontFamily = text;
        this.isDirty = true;
    }

    public final Text getFontStyle() {
        return this.fontStyle;
    }

    public final void setFontStyle(Text text) {
        Intrinsics.checkNotNullParameter(text, "value");
        this.fontStyle = text;
        this.isDirty = true;
    }

    public final Text getFontWeight() {
        return this.fontWeight;
    }

    public final void setFontWeight(Text text) {
        Intrinsics.checkNotNullParameter(text, "value");
        this.fontWeight = text;
        this.isDirty = true;
    }

    public static /* synthetic */ Typeface getTypeface$default(FontOptions fontOptions, TypefaceLoader typefaceLoader, Typeface typeface, int i, Object obj) {
        if ((i & 2) != 0) {
            typeface = null;
        }
        return fontOptions.getTypeface(typefaceLoader, typeface);
    }

    public final Typeface getTypeface(TypefaceLoader typefaceLoader, Typeface typeface) {
        Intrinsics.checkNotNullParameter(typefaceLoader, "typefaceLoader");
        if (this.isDirty) {
            this._typeface = typefaceLoader.getTypeFace((String) this.fontFamily.get(null), (String) this.fontStyle.get(""), (String) this.fontWeight.get(""), typeface);
            this.isDirty = false;
        }
        Typeface typeface2 = this._typeface;
        if (typeface2 != null) {
            return typeface2;
        }
        if (typeface != null) {
            return typefaceLoader.getTypeFace((String) this.fontFamily.get(null), (String) this.fontStyle.get(""), (String) this.fontWeight.get(""), typeface);
        }
        return null;
    }

    public final void mergeWith(FontOptions fontOptions) {
        Intrinsics.checkNotNullParameter(fontOptions, "other");
        if (fontOptions.fontFamily.hasValue()) {
            setFontFamily(fontOptions.fontFamily);
        }
        if (fontOptions.fontStyle.hasValue()) {
            setFontStyle(fontOptions.fontStyle);
        }
        if (fontOptions.fontWeight.hasValue()) {
            setFontWeight(fontOptions.fontWeight);
        }
    }

    public final void mergeWithDefault(FontOptions fontOptions) {
        Intrinsics.checkNotNullParameter(fontOptions, "defaultOptions");
        if (!this.fontFamily.hasValue()) {
            setFontFamily(fontOptions.fontFamily);
        }
        if (!this.fontStyle.hasValue()) {
            setFontStyle(fontOptions.fontStyle);
        }
        if (!this.fontWeight.hasValue()) {
            setFontWeight(fontOptions.fontWeight);
        }
    }

    public final boolean hasValue() {
        return this.fontFamily.hasValue() || this.fontStyle.hasValue() || this.fontWeight.hasValue();
    }

    public static /* synthetic */ FontOptions get$default(FontOptions fontOptions, FontOptions fontOptions2, int i, Object obj) {
        if ((i & 1) != 0) {
            fontOptions2 = null;
        }
        return fontOptions.get(fontOptions2);
    }

    public final FontOptions get(FontOptions fontOptions) {
        return hasValue() ? this : fontOptions;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof FontOptions ? (FontOptions) obj : null) == null) {
            return false;
        }
        FontOptions fontOptions = (FontOptions) obj;
        if (!this.fontFamily.equals(fontOptions.fontFamily) || !this.fontStyle.equals(fontOptions.fontStyle) || !this.fontWeight.equals(fontOptions.fontWeight)) {
            return false;
        }
        return true;
    }
}
