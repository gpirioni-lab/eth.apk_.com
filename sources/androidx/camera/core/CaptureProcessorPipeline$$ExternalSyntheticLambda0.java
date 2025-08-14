package androidx.camera.core;

import androidx.camera.core.impl.ImageReaderProxy;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class CaptureProcessorPipeline$$ExternalSyntheticLambda0 implements ImageReaderProxy.OnImageAvailableListener {
    public final /* synthetic */ CaptureProcessorPipeline f$0;

    public /* synthetic */ CaptureProcessorPipeline$$ExternalSyntheticLambda0(CaptureProcessorPipeline captureProcessorPipeline) {
        this.f$0 = captureProcessorPipeline;
    }

    public final void onImageAvailable(ImageReaderProxy imageReaderProxy) {
        this.f$0.lambda$onResolutionUpdate$1(imageReaderProxy);
    }
}
