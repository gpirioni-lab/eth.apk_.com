package com.reactnativenavigation.options.parsers;

import android.content.Context;
import android.graphics.Typeface;
import com.reactnativenavigation.utils.ReactTypefaceUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TypefaceLoader.kt */
public class TypefaceLoader {
    /* access modifiers changed from: private */
    public final Context context;
    private final Lazy defaultTypeFace$delegate = LazyKt__LazyJVMKt.lazy(new TypefaceLoader$defaultTypeFace$2(this));

    public final Typeface getTypeFace(String str, String str2, String str3) {
        return getTypeFace$default(this, str, str2, str3, (Typeface) null, 8, (Object) null);
    }

    public TypefaceLoader(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        this.context = context2;
    }

    public Typeface getDefaultTypeFace() {
        Object value = this.defaultTypeFace$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Typeface) value;
    }

    public static /* synthetic */ Typeface getTypeFace$default(TypefaceLoader typefaceLoader, String str, String str2, String str3, Typeface typeface, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                typeface = null;
            }
            return typefaceLoader.getTypeFace(str, str2, str3, typeface);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTypeFace");
    }

    public Typeface getTypeFace(String str, String str2, String str3, Typeface typeface) {
        return ReactTypefaceUtils.applyStyles(typeface, ReactTypefaceUtils.parseFontStyle(str2), ReactTypefaceUtils.parseFontWeight(str3), str, this.context.getAssets());
    }
}
