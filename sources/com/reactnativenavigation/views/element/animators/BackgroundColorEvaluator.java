package com.reactnativenavigation.views.element.animators;

import android.animation.TypeEvaluator;
import androidx.core.graphics.ColorUtils;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.views.view.ReactViewBackgroundDrawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackgroundColorEvaluator.kt */
public final class BackgroundColorEvaluator implements TypeEvaluator<double[]> {
    private final ReactViewBackgroundDrawable background;
    private final double[] color = new double[3];

    public BackgroundColorEvaluator(ReactViewBackgroundDrawable reactViewBackgroundDrawable) {
        Intrinsics.checkNotNullParameter(reactViewBackgroundDrawable, AppStateModule.APP_STATE_BACKGROUND);
        this.background = reactViewBackgroundDrawable;
    }

    public double[] evaluate(float f, double[] dArr, double[] dArr2) {
        Intrinsics.checkNotNullParameter(dArr, "from");
        Intrinsics.checkNotNullParameter(dArr2, "to");
        ColorUtils.blendLAB(dArr, dArr2, (double) f, this.color);
        this.background.setColor(com.reactnativenavigation.utils.ColorUtils.labToColor(this.color));
        return this.color;
    }
}
