package androidx.camera.core.impl;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

public interface CameraControlInternal extends CameraControl {
    public static final CameraControlInternal DEFAULT_EMPTY_INSTANCE = new CameraControlInternal() {
        public void addInteropConfig(Config config) {
        }

        public void addZslConfig(Size size, SessionConfig.Builder builder) {
        }

        public void clearInteropConfig() {
        }

        public Config getInteropConfig() {
            return null;
        }

        public void setFlashMode(int i) {
        }

        public void setZslDisabled(boolean z) {
        }

        public ListenableFuture enableTorch(boolean z) {
            return Futures.immediateFuture((Object) null);
        }

        public ListenableFuture submitStillCaptureRequests(List list, int i, int i2) {
            return Futures.immediateFuture(Collections.emptyList());
        }

        public Rect getSensorRect() {
            return new Rect();
        }

        public ListenableFuture startFocusAndMetering(FocusMeteringAction focusMeteringAction) {
            return Futures.immediateFuture(FocusMeteringResult.emptyInstance());
        }

        public ListenableFuture cancelFocusAndMetering() {
            return Futures.immediateFuture((Object) null);
        }

        public ListenableFuture setZoomRatio(float f) {
            return Futures.immediateFuture((Object) null);
        }
    };

    public interface ControlUpdateCallback {
        void onCameraControlCaptureRequests(List list);

        void onCameraControlUpdateSessionConfig();
    }

    void addInteropConfig(Config config);

    void addZslConfig(Size size, SessionConfig.Builder builder);

    void clearInteropConfig();

    Config getInteropConfig();

    Rect getSensorRect();

    void setFlashMode(int i);

    void setZslDisabled(boolean z);

    ListenableFuture submitStillCaptureRequests(List list, int i, int i2);

    public static final class CameraControlException extends Exception {
        private CameraCaptureFailure mCameraCaptureFailure;

        public CameraControlException(CameraCaptureFailure cameraCaptureFailure) {
            this.mCameraCaptureFailure = cameraCaptureFailure;
        }
    }
}
