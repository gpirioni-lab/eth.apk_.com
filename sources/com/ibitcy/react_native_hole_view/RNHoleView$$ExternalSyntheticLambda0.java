package com.ibitcy.react_native_hole_view;

import android.animation.ValueAnimator;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class RNHoleView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int f$0;
    public final /* synthetic */ RNHoleView f$1;
    public final /* synthetic */ float[] f$2;

    public /* synthetic */ RNHoleView$$ExternalSyntheticLambda0(int i, RNHoleView rNHoleView, float[] fArr) {
        this.f$0 = i;
        this.f$1 = rNHoleView;
        this.f$2 = fArr;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        RNHoleView.setHoles$lambda$1$lambda$0(this.f$0, this.f$1, this.f$2, valueAnimator);
    }
}
