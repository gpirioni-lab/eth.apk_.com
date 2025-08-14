package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;

public abstract class ApiCompat$Api21Impl {
    public static void close(CameraDevice cameraDevice) {
        cameraDevice.close();
    }
}
