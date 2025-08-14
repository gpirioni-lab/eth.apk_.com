package androidx.camera.core;

import java.util.concurrent.ExecutorService;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class ImageCapture$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ ExecutorService f$0;

    public /* synthetic */ ImageCapture$$ExternalSyntheticLambda4(ExecutorService executorService) {
        this.f$0 = executorService;
    }

    public final void run() {
        this.f$0.shutdown();
    }
}
