package com.rncamerakit;

import com.google.zxing.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CKCamera.kt */
final class CKCamera$bindCameraUseCases$analyzer$1 extends Lambda implements Function1 {
    final /* synthetic */ CKCamera this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CKCamera$bindCameraUseCases$analyzer$1(CKCamera cKCamera) {
        super(1);
        this.this$0 = cKCamera;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Result) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Result result) {
        Intrinsics.checkNotNullParameter(result, "qrResult");
        this.this$0.onBarcodeRead(result);
    }
}
