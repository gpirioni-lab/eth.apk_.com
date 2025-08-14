package com.reactnativenavigation.options.parsers;

import android.graphics.Typeface;
import com.aurelhubert.ahbottomnavigation.AHTextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TypefaceLoader.kt */
final class TypefaceLoader$defaultTypeFace$2 extends Lambda implements Function0 {
    final /* synthetic */ TypefaceLoader this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TypefaceLoader$defaultTypeFace$2(TypefaceLoader typefaceLoader) {
        super(0);
        this.this$0 = typefaceLoader;
    }

    public final Typeface invoke() {
        Typeface typeface = new AHTextView(this.this$0.context).getTypeface();
        return typeface == null ? Typeface.DEFAULT : typeface;
    }
}
