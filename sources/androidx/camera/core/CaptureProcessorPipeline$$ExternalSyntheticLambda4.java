package androidx.camera.core;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class CaptureProcessorPipeline$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ CaptureProcessorPipeline f$0;
    public final /* synthetic */ ImageProxy f$1;

    public /* synthetic */ CaptureProcessorPipeline$$ExternalSyntheticLambda4(CaptureProcessorPipeline captureProcessorPipeline, ImageProxy imageProxy) {
        this.f$0 = captureProcessorPipeline;
        this.f$1 = imageProxy;
    }

    public final void run() {
        this.f$0.lambda$onResolutionUpdate$0(this.f$1);
    }
}
