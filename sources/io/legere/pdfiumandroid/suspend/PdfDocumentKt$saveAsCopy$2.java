package io.legere.pdfiumandroid.suspend;

import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.PdfWriteCallback;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$saveAsCopy$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
/* compiled from: PdfDocumentKt.kt */
final class PdfDocumentKt$saveAsCopy$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ PdfWriteCallback $callback;
    int label;
    final /* synthetic */ PdfDocumentKt this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PdfDocumentKt$saveAsCopy$2(PdfDocumentKt pdfDocumentKt, PdfWriteCallback pdfWriteCallback, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pdfDocumentKt;
        this.$callback = pdfWriteCallback;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PdfDocumentKt$saveAsCopy$2(this.this$0, this.$callback, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PdfDocumentKt$saveAsCopy$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(PdfDocument.saveAsCopy$default(this.this$0.getDocument(), this.$callback, 0, 2, (Object) null));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
