package com.reactnativenavigation.views.element.animators;

import android.animation.TypeEvaluator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CornerRadiusEvaluator.kt */
public final class CornerRadiusEvaluator implements TypeEvaluator<Float> {
    private final Function1 onEvaluate;

    public CornerRadiusEvaluator(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "onEvaluate");
        this.onEvaluate = function1;
    }

    public /* bridge */ /* synthetic */ Object evaluate(float f, Object obj, Object obj2) {
        return evaluate(f, ((Number) obj).floatValue(), ((Number) obj2).floatValue());
    }

    public Float evaluate(float f, float f2, float f3) {
        float f4 = f2 + (f * (f3 - f2));
        this.onEvaluate.invoke(Float.valueOf(f4));
        return Float.valueOf(f4);
    }
}
