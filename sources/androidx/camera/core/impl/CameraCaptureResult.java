package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.utils.ExifData;

public interface CameraCaptureResult {
    CaptureResult getCaptureResult();

    CameraCaptureMetaData$FlashState getFlashState();

    TagBundle getTagBundle();

    long getTimestamp();

    void populateExifData(ExifData.Builder builder) {
        builder.setFlashState(getFlashState());
    }
}
