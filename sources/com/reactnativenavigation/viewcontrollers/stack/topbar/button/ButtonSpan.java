package com.reactnativenavigation.viewcontrollers.stack.topbar.button;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.reactnativenavigation.options.ButtonOptions;
import com.reactnativenavigation.options.parsers.TypefaceLoader;
import com.reactnativenavigation.utils.UiUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonSpan.kt */
public final class ButtonSpan extends MetricAffectingSpan {
    private final ButtonOptions button;
    private final Context context;
    private final TypefaceLoader typefaceLoader;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ButtonSpan(Context context2, ButtonOptions buttonOptions, TypefaceLoader typefaceLoader2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context2, buttonOptions, (i & 4) != 0 ? new TypefaceLoader(context2) : typefaceLoader2);
    }

    public ButtonSpan(Context context2, ButtonOptions buttonOptions, TypefaceLoader typefaceLoader2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(buttonOptions, "button");
        Intrinsics.checkNotNullParameter(typefaceLoader2, "typefaceLoader");
        this.context = context2;
        this.button = buttonOptions;
        this.typefaceLoader = typefaceLoader2;
    }

    public final Float getFontSize() {
        if (this.button.fontSize.hasValue()) {
            return Float.valueOf(UiUtils.dpToPx(this.context, (float) ((Number) this.button.fontSize.get()).doubleValue()));
        }
        return null;
    }

    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "drawState");
        apply(textPaint);
    }

    public void updateMeasureState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "paint");
        apply(textPaint);
    }

    public final void apply(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Typeface typeface = this.button.font.getTypeface(this.typefaceLoader, paint.getTypeface());
        Typeface typeface2 = paint.getTypeface();
        int style = (typeface2 != null ? typeface2.getStyle() : 0) & (typeface != null ? ~typeface.getStyle() : 1);
        if ((style & 1) != 0) {
            paint.setFakeBoldText(true);
        }
        if ((style & 2) != 0) {
            paint.setTextSkewX(-0.25f);
        }
        Float fontSize = getFontSize();
        if (fontSize != null) {
            paint.setTextSize(fontSize.floatValue());
        }
        paint.setTypeface(typeface);
    }
}
