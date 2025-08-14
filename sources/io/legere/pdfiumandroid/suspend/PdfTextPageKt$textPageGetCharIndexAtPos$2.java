package io.legere.pdfiumandroid.suspend;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.legere.pdfiumandroid.suspend.PdfTextPageKt$textPageGetCharIndexAtPos$2", f = "PdfTextPageKt.kt", l = {}, m = "invokeSuspend")
/* compiled from: PdfTextPageKt.kt */
final class PdfTextPageKt$textPageGetCharIndexAtPos$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ double $x;
    final /* synthetic */ double $xTolerance;
    final /* synthetic */ double $y;
    final /* synthetic */ double $yTolerance;
    int label;
    final /* synthetic */ PdfTextPageKt this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PdfTextPageKt$textPageGetCharIndexAtPos$2(PdfTextPageKt pdfTextPageKt, double d, double d2, double d3, double d4, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pdfTextPageKt;
        this.$x = d;
        this.$y = d2;
        this.$xTolerance = d3;
        this.$yTolerance = d4;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PdfTextPageKt$textPageGetCharIndexAtPos$2(this.this$0, this.$x, this.$y, this.$xTolerance, this.$yTolerance, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PdfTextPageKt$textPageGetCharIndexAtPos$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(this.this$0.getPage().textPageGetCharIndexAtPos(this.$x, this.$y, this.$xTolerance, this.$yTolerance));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
