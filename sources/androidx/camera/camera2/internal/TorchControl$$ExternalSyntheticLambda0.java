package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class TorchControl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ TorchControl f$0;
    public final /* synthetic */ CallbackToFutureAdapter.Completer f$1;
    public final /* synthetic */ boolean f$2;

    public /* synthetic */ TorchControl$$ExternalSyntheticLambda0(TorchControl torchControl, CallbackToFutureAdapter.Completer completer, boolean z) {
        this.f$0 = torchControl;
        this.f$1 = completer;
        this.f$2 = z;
    }

    public final void run() {
        this.f$0.lambda$enableTorch$1(this.f$1, this.f$2);
    }
}
