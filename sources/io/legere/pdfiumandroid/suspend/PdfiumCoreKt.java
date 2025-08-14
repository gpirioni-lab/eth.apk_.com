package io.legere.pdfiumandroid.suspend;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import io.legere.pdfiumandroid.LoggerInterface;
import io.legere.pdfiumandroid.PdfiumCore;
import io.legere.pdfiumandroid.util.AlreadyClosedBehavior;
import io.legere.pdfiumandroid.util.Config;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: PdfiumCoreKt.kt */
public final class PdfiumCoreKt {
    /* access modifiers changed from: private */
    public final PdfiumCore coreInternal;
    /* access modifiers changed from: private */
    public final CoroutineDispatcher dispatcher;

    public PdfiumCoreKt(CoroutineDispatcher coroutineDispatcher, Config config) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(config, "config");
        this.dispatcher = coroutineDispatcher;
        this.coreInternal = new PdfiumCore((Context) null, config, 1, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PdfiumCoreKt(CoroutineDispatcher coroutineDispatcher, Config config, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineDispatcher, (i & 2) != 0 ? new Config((LoggerInterface) null, (AlreadyClosedBehavior) null, 3, (DefaultConstructorMarker) null) : config);
    }

    public final Object newDocument(ParcelFileDescriptor parcelFileDescriptor, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfiumCoreKt$newDocument$2(this, parcelFileDescriptor, (Continuation) null), continuation);
    }

    public final Object newDocument(ParcelFileDescriptor parcelFileDescriptor, String str, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfiumCoreKt$newDocument$4(this, parcelFileDescriptor, str, (Continuation) null), continuation);
    }

    public final Object newDocument(byte[] bArr, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfiumCoreKt$newDocument$6(this, bArr, (Continuation) null), continuation);
    }

    public final Object newDocument(byte[] bArr, String str, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfiumCoreKt$newDocument$8(this, bArr, str, (Continuation) null), continuation);
    }
}
