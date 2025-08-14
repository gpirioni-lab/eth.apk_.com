package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.CameraCaptureSessionCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

public interface SynchronizedCaptureSession {

    public static abstract class StateCallback {
        /* access modifiers changed from: package-private */
        public void onActive(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        /* access modifiers changed from: package-private */
        public void onCaptureQueueEmpty(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        public void onClosed(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        public abstract void onConfigureFailed(SynchronizedCaptureSession synchronizedCaptureSession);

        /* access modifiers changed from: package-private */
        public abstract void onConfigured(SynchronizedCaptureSession synchronizedCaptureSession);

        /* access modifiers changed from: package-private */
        public abstract void onReady(SynchronizedCaptureSession synchronizedCaptureSession);

        /* access modifiers changed from: package-private */
        public abstract void onSessionFinished(SynchronizedCaptureSession synchronizedCaptureSession);

        /* access modifiers changed from: package-private */
        public void onSurfacePrepared(SynchronizedCaptureSession synchronizedCaptureSession, Surface surface) {
        }
    }

    void abortCaptures();

    int captureBurstRequests(List list, CameraCaptureSession.CaptureCallback captureCallback);

    void close();

    void finishClose();

    CameraDevice getDevice();

    ListenableFuture getOpeningBlocker();

    StateCallback getStateCallback();

    int setSingleRepeatingRequest(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    void stopRepeating();

    CameraCaptureSessionCompat toCameraCaptureSessionCompat();
}
