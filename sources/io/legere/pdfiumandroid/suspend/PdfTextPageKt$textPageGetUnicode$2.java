package io.legere.pdfiumandroid.suspend;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.legere.pdfiumandroid.suspend.PdfTextPageKt$textPageGetUnicode$2", f = "PdfTextPageKt.kt", l = {}, m = "invokeSuspend")
/* compiled from: PdfTextPageKt.kt */
final class PdfTextPageKt$textPageGetUnicode$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $index;
    int label;
    final /* synthetic */ PdfTextPageKt this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PdfTextPageKt$textPageGetUnicode$2(PdfTextPageKt pdfTextPageKt, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pdfTextPageKt;
        this.$index = i;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PdfTextPageKt$textPageGetUnicode$2(this.this$0, this.$index, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PdfTextPageKt$textPageGetUnicode$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxChar(this.this$0.getPage().textPageGetUnicode(this.$index));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
