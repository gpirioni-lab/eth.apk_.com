package androidx.camera.camera2.internal;

import androidx.camera.core.FocusMeteringAction;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class FocusMeteringControl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ FocusMeteringControl f$0;
    public final /* synthetic */ CallbackToFutureAdapter.Completer f$1;
    public final /* synthetic */ FocusMeteringAction f$2;

    public /* synthetic */ FocusMeteringControl$$ExternalSyntheticLambda1(FocusMeteringControl focusMeteringControl, CallbackToFutureAdapter.Completer completer, FocusMeteringAction focusMeteringAction) {
        this.f$0 = focusMeteringControl;
        this.f$1 = completer;
        this.f$2 = focusMeteringAction;
    }

    public final void run() {
        this.f$0.lambda$startFocusAndMetering$0(this.f$1, this.f$2);
    }
}
