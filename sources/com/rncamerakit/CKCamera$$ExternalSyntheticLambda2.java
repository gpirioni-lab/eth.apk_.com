package com.rncamerakit;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class CKCamera$$ExternalSyntheticLambda2 implements View.OnTouchListener {
    public final /* synthetic */ ScaleGestureDetector f$0;
    public final /* synthetic */ CKCamera f$1;

    public /* synthetic */ CKCamera$$ExternalSyntheticLambda2(ScaleGestureDetector scaleGestureDetector, CKCamera cKCamera) {
        this.f$0 = scaleGestureDetector;
        this.f$1 = cKCamera;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return CKCamera.setupCamera$lambda$2$lambda$1(this.f$0, this.f$1, view, motionEvent);
    }
}
