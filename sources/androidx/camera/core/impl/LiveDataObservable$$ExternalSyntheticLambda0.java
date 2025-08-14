package androidx.camera.core.impl;

import androidx.camera.core.impl.LiveDataObservable;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class LiveDataObservable$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ LiveDataObservable f$0;
    public final /* synthetic */ LiveDataObservable.LiveDataObserverAdapter f$1;

    public /* synthetic */ LiveDataObservable$$ExternalSyntheticLambda0(LiveDataObservable liveDataObservable, LiveDataObservable.LiveDataObserverAdapter liveDataObserverAdapter) {
        this.f$0 = liveDataObservable;
        this.f$1 = liveDataObserverAdapter;
    }

    public final void run() {
        this.f$0.lambda$removeObserver$3(this.f$1);
    }
}
