package com.rncamerakit;

import android.view.ScaleGestureDetector;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.ZoomState;
import androidx.lifecycle.LiveData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CKCamera.kt */
public final class CKCamera$setupCamera$1$scaleDetector$1 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    final /* synthetic */ CKCamera this$0;

    CKCamera$setupCamera$1$scaleDetector$1(CKCamera cKCamera) {
        this.this$0 = cKCamera;
    }

    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        CameraInfo cameraInfo;
        LiveData zoomState;
        ZoomState zoomState2;
        Intrinsics.checkNotNullParameter(scaleGestureDetector, "detector");
        Camera access$getCamera$p = this.this$0.camera;
        if (access$getCamera$p == null || (cameraInfo = access$getCamera$p.getCameraInfo()) == null || (zoomState = cameraInfo.getZoomState()) == null || (zoomState2 = (ZoomState) zoomState.getValue()) == null) {
            return false;
        }
        this.this$0.zoomStartedAt = zoomState2.getZoomRatio();
        this.this$0.pinchGestureStartedAt = scaleGestureDetector.getCurrentSpan();
        return true;
    }

    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        Camera access$getCamera$p;
        Intrinsics.checkNotNullParameter(scaleGestureDetector, "detector");
        if (Intrinsics.areEqual(this.this$0.zoomMode, "off") || (access$getCamera$p = this.this$0.camera) == null) {
            return true;
        }
        double access$getValidZoom = this.this$0.getValidZoom(access$getCamera$p, (double) (this.this$0.zoomStartedAt * (scaleGestureDetector.getCurrentSpan() / this.this$0.pinchGestureStartedAt)));
        Double valueOf = Double.valueOf(access$getValidZoom);
        ZoomState zoomState = (ZoomState) access$getCamera$p.getCameraInfo().getZoomState().getValue();
        if (!Intrinsics.areEqual(valueOf, zoomState != null ? Float.valueOf(zoomState.getZoomRatio()) : -1)) {
            if (this.this$0.zoom == null) {
                access$getCamera$p.getCameraControl().setZoomRatio((float) access$getValidZoom);
            }
            this.this$0.onZoom(Double.valueOf(access$getValidZoom));
        }
        return true;
    }
}
