package com.reactnativenavigation.views.element.animators;

import android.animation.TypeEvaluator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OutlineEvaluator.kt */
public final class OutlineEvaluator implements TypeEvaluator<ViewOutline> {
    private final Function1 onEvaluate;

    public OutlineEvaluator(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "onEvaluate");
        this.onEvaluate = function1;
    }

    public ViewOutline evaluate(float f, ViewOutline viewOutline, ViewOutline viewOutline2) {
        Intrinsics.checkNotNullParameter(viewOutline, "from");
        Intrinsics.checkNotNullParameter(viewOutline2, "to");
        ViewOutline viewOutline3 = new ViewOutline(viewOutline.getWidth() + ((viewOutline2.getWidth() - viewOutline.getWidth()) * f), viewOutline.getHeight() + ((viewOutline2.getHeight() - viewOutline.getHeight()) * f), viewOutline.getRadius() + (f * (viewOutline2.getRadius() - viewOutline.getRadius())));
        this.onEvaluate.invoke(viewOutline3);
        return viewOutline3;
    }
}
