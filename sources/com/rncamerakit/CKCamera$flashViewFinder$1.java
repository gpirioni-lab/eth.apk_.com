package com.rncamerakit;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CKCamera.kt */
public final class CKCamera$flashViewFinder$1 extends AnimatorListenerAdapter {
    final /* synthetic */ CKCamera this$0;

    CKCamera$flashViewFinder$1(CKCamera cKCamera) {
        this.this$0 = cKCamera;
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.this$0.effectLayer.animate().alpha(0.0f).setDuration((long) this.this$0.shutterAnimationDuration);
    }
}
