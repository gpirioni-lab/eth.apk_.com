package com.rncamerakit;

import android.content.Context;
import android.view.OrientationEventListener;
import androidx.camera.core.ImageCapture;

/* compiled from: CKCamera.kt */
public final class CKCamera$setupCamera$1$1 extends OrientationEventListener {
    final /* synthetic */ CKCamera this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CKCamera$setupCamera$1$1(CKCamera cKCamera, Context context) {
        super(context, 2);
        this.this$0 = cKCamera;
    }

    public void onOrientationChanged(int i) {
        ImageCapture access$getImageCapture$p = this.this$0.imageCapture;
        if (access$getImageCapture$p != null) {
            int targetRotation = access$getImageCapture$p.getTargetRotation();
            boolean z = false;
            if (i >= 315 || i < 45) {
                targetRotation = 0;
            } else {
                if (225 <= i && i < 315) {
                    targetRotation = 1;
                } else {
                    if (135 <= i && i < 225) {
                        targetRotation = 2;
                    } else {
                        if (45 <= i && i < 135) {
                            z = true;
                        }
                        if (z) {
                            targetRotation = 3;
                        }
                    }
                }
            }
            if (targetRotation != access$getImageCapture$p.getTargetRotation()) {
                access$getImageCapture$p.setTargetRotation(targetRotation);
                this.this$0.onOrientationChange(targetRotation);
            }
        }
    }
}
