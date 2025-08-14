package com.reactnativenavigation.views.element.animators;

import android.graphics.Matrix;
import android.widget.ImageView;
import com.google.android.material.animation.MatrixEvaluator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FastImageMatrixAnimator.kt */
public final class FastImageMatrixAnimator$create$1 extends MatrixEvaluator {
    final /* synthetic */ FastImageMatrixAnimator this$0;

    FastImageMatrixAnimator$create$1(FastImageMatrixAnimator fastImageMatrixAnimator) {
        this.this$0 = fastImageMatrixAnimator;
    }

    public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
        Intrinsics.checkNotNullParameter(matrix, "startValue");
        Intrinsics.checkNotNullParameter(matrix2, "endValue");
        Matrix evaluate = super.evaluate(f, matrix, matrix2);
        Intrinsics.checkNotNullExpressionValue(evaluate, "evaluate(...)");
        ((ImageView) this.this$0.getTo()).setImageMatrix(evaluate);
        return evaluate;
    }
}
