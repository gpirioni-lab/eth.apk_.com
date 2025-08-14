package io.legere.pdfiumandroid.suspend;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageSize$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
/* compiled from: PdfPageKt.kt */
final class PdfPageKt$getPageSize$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $screenDpi;
    int label;
    final /* synthetic */ PdfPageKt this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PdfPageKt$getPageSize$2(PdfPageKt pdfPageKt, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pdfPageKt;
        this.$screenDpi = i;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PdfPageKt$getPageSize$2(this.this$0, this.$screenDpi, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PdfPageKt$getPageSize$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.getPage().getPageSize(this.$screenDpi);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
