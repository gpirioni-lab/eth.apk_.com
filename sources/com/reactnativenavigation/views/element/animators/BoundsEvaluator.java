package com.reactnativenavigation.views.element.animators;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BoundsEvaluator.kt */
public final class BoundsEvaluator implements TypeEvaluator<Rect> {
    private int fromHeight;
    private int fromWidth;
    private final Function1 onEvaluate;
    private final Rect result = new Rect();
    private int toHeight;
    private int toWidth;

    public BoundsEvaluator(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "onEvaluate");
        this.onEvaluate = function1;
    }

    public Rect evaluate(float f, Rect rect, Rect rect2) {
        Intrinsics.checkNotNullParameter(rect, "from");
        Intrinsics.checkNotNullParameter(rect2, "to");
        sync(rect, rect2);
        Rect rect3 = this.result;
        int i = this.fromWidth;
        rect3.right = (int) (((float) i) + (((float) (this.toWidth - i)) * f));
        int i2 = this.fromHeight;
        rect3.bottom = (int) (((float) i2) + (((float) (this.toHeight - i2)) * f));
        this.onEvaluate.invoke(rect3);
        return this.result;
    }

    private final void sync(Rect rect, Rect rect2) {
        this.fromWidth = rect.right;
        this.fromHeight = rect.bottom;
        this.toWidth = rect2.right;
        this.toHeight = rect2.bottom;
    }
}
