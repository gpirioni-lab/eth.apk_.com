package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.core.impl.SessionConfig;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

interface CaptureSessionInterface {
    void cancelIssuedCaptureRequests();

    void close();

    List getCaptureConfigs();

    SessionConfig getSessionConfig();

    void issueCaptureRequests(List list);

    ListenableFuture open(SessionConfig sessionConfig, CameraDevice cameraDevice, SynchronizedCaptureSessionOpener synchronizedCaptureSessionOpener);

    ListenableFuture release(boolean z);

    void setSessionConfig(SessionConfig sessionConfig);
}
