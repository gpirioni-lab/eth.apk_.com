package io.legere.pdfiumandroid.suspend;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$getPageCharCounts$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
/* compiled from: PdfDocumentKt.kt */
final class PdfDocumentKt$getPageCharCounts$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ PdfDocumentKt this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PdfDocumentKt$getPageCharCounts$2(PdfDocumentKt pdfDocumentKt, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pdfDocumentKt;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PdfDocumentKt$getPageCharCounts$2(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PdfDocumentKt$getPageCharCounts$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.getDocument().getPageCharCounts();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
