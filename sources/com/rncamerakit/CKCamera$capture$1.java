package com.rncamerakit;

import android.net.Uri;
import android.util.Log;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CKCamera.kt */
public final class CKCamera$capture$1 implements ImageCapture.OnImageSavedCallback {
    final /* synthetic */ File $outputFile;
    final /* synthetic */ String $outputPath;
    final /* synthetic */ Promise $promise;
    final /* synthetic */ CKCamera this$0;

    CKCamera$capture$1(Promise promise, File file, String str, CKCamera cKCamera) {
        this.$promise = promise;
        this.$outputFile = file;
        this.$outputPath = str;
        this.this$0 = cKCamera;
    }

    public void onError(ImageCaptureException imageCaptureException) {
        Intrinsics.checkNotNullParameter(imageCaptureException, "ex");
        String message = imageCaptureException.getMessage();
        Log.e("CameraKit", "CameraView: Photo capture failed: " + message, imageCaptureException);
        Promise promise = this.$promise;
        String message2 = imageCaptureException.getMessage();
        promise.reject("E_CAPTURE_FAILED", "takePicture failed: " + message2);
    }

    public void onImageSaved(ImageCapture.OutputFileResults outputFileResults) {
        Intrinsics.checkNotNullParameter(outputFileResults, "output");
        try {
            Uri savedUri = outputFileResults.getSavedUri();
            if (savedUri == null) {
                savedUri = Uri.fromFile(this.$outputFile);
            }
            String str = null;
            String path = savedUri != null ? savedUri.getPath() : null;
            String lastPathSegment = savedUri != null ? savedUri.getLastPathSegment() : null;
            if (savedUri != null) {
                str = savedUri.getPath();
            }
            Object savedUri2 = outputFileResults.getSavedUri();
            if (savedUri2 == null) {
                savedUri2 = this.$outputPath;
            }
            String obj = savedUri2.toString();
            this.this$0.onPictureTaken(obj);
            Log.d("CameraKit", "CameraView: Photo capture succeeded: " + obj);
            WritableMap createMap = Arguments.createMap();
            createMap.putString("uri", savedUri.toString());
            createMap.putString("id", path);
            createMap.putString("name", lastPathSegment);
            createMap.putInt(Snapshot.WIDTH, this.this$0.getWidth());
            createMap.putInt(Snapshot.HEIGHT, this.this$0.getHeight());
            createMap.putString("path", str);
            this.$promise.resolve(createMap);
        } catch (Exception e) {
            String message = e.getMessage();
            Log.e("CameraKit", "Error while saving or decoding saved photo: " + message, e);
            Promise promise = this.$promise;
            String message2 = e.getMessage();
            promise.reject("E_ON_IMG_SAVED", "Error while reading saved photo: " + message2);
        }
    }
}
