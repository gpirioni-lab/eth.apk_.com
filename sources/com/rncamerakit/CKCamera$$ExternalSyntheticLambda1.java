package com.rncamerakit;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class CKCamera$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ CKCamera f$0;
    public final /* synthetic */ ListenableFuture f$1;

    public /* synthetic */ CKCamera$$ExternalSyntheticLambda1(CKCamera cKCamera, ListenableFuture listenableFuture) {
        this.f$0 = cKCamera;
        this.f$1 = listenableFuture;
    }

    public final void run() {
        CKCamera.setupCamera$lambda$2(this.f$0, this.f$1);
    }
}
