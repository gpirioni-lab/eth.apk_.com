package androidx.camera.lifecycle;

import androidx.camera.core.CameraX;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class ProcessCameraProvider$$ExternalSyntheticLambda1 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ ProcessCameraProvider f$0;
    public final /* synthetic */ CameraX f$1;

    public /* synthetic */ ProcessCameraProvider$$ExternalSyntheticLambda1(ProcessCameraProvider processCameraProvider, CameraX cameraX) {
        this.f$0 = processCameraProvider;
        this.f$1 = cameraX;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.f$0.lambda$getOrCreateCameraXInstance$2(this.f$1, completer);
    }
}
