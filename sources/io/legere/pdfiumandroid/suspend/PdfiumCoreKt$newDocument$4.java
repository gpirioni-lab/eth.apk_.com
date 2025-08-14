package io.legere.pdfiumandroid.suspend;

import android.os.ParcelFileDescriptor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$4", f = "PdfiumCoreKt.kt", l = {}, m = "invokeSuspend")
/* compiled from: PdfiumCoreKt.kt */
final class PdfiumCoreKt$newDocument$4 extends SuspendLambda implements Function2 {
    final /* synthetic */ ParcelFileDescriptor $fd;
    final /* synthetic */ String $password;
    int label;
    final /* synthetic */ PdfiumCoreKt this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PdfiumCoreKt$newDocument$4(PdfiumCoreKt pdfiumCoreKt, ParcelFileDescriptor parcelFileDescriptor, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pdfiumCoreKt;
        this.$fd = parcelFileDescriptor;
        this.$password = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PdfiumCoreKt$newDocument$4(this.this$0, this.$fd, this.$password, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PdfiumCoreKt$newDocument$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new PdfDocumentKt(this.this$0.coreInternal.newDocument(this.$fd, this.$password), this.this$0.dispatcher);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
