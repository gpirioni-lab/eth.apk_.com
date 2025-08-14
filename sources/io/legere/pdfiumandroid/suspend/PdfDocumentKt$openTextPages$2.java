package io.legere.pdfiumandroid.suspend;

import io.legere.pdfiumandroid.PdfTextPage;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$openTextPages$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
/* compiled from: PdfDocumentKt.kt */
final class PdfDocumentKt$openTextPages$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $fromIndex;
    final /* synthetic */ int $toIndex;
    int label;
    final /* synthetic */ PdfDocumentKt this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PdfDocumentKt$openTextPages$2(PdfDocumentKt pdfDocumentKt, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pdfDocumentKt;
        this.$fromIndex = i;
        this.$toIndex = i2;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PdfDocumentKt$openTextPages$2(this.this$0, this.$fromIndex, this.$toIndex, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PdfDocumentKt$openTextPages$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<PdfTextPage> openTextPages = this.this$0.getDocument().openTextPages(this.$fromIndex, this.$toIndex);
            PdfDocumentKt pdfDocumentKt = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(openTextPages, 10));
            for (PdfTextPage pdfTextPageKt : openTextPages) {
                arrayList.add(new PdfTextPageKt(pdfTextPageKt, pdfDocumentKt.dispatcher));
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
