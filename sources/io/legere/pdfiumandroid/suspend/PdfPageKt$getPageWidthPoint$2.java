package io.legere.pdfiumandroid.suspend;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageWidthPoint$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
/* compiled from: PdfPageKt.kt */
final class PdfPageKt$getPageWidthPoint$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ PdfPageKt this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PdfPageKt$getPageWidthPoint$2(PdfPageKt pdfPageKt, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pdfPageKt;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PdfPageKt$getPageWidthPoint$2(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PdfPageKt$getPageWidthPoint$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(this.this$0.getPage().getPageWidthPoint());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
