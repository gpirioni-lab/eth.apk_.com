package io.legere.pdfiumandroid.suspend;

import android.graphics.RectF;
import io.legere.pdfiumandroid.Logger;
import io.legere.pdfiumandroid.PdfTextPage;
import java.io.Closeable;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: PdfTextPageKt.kt */
public final class PdfTextPageKt implements Closeable {
    private final CoroutineDispatcher dispatcher;
    private final PdfTextPage page;

    public PdfTextPageKt(PdfTextPage pdfTextPage, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(pdfTextPage, "page");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.page = pdfTextPage;
        this.dispatcher = coroutineDispatcher;
    }

    public final PdfTextPage getPage() {
        return this.page;
    }

    public final Object textPageCountChars(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$textPageCountChars$2(this, (Continuation) null), continuation);
    }

    public final Object textPageGetText(int i, int i2, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$textPageGetText$2(this, i, i2, (Continuation) null), continuation);
    }

    public final Object textPageGetUnicode(int i, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$textPageGetUnicode$2(this, i, (Continuation) null), continuation);
    }

    public final Object textPageGetCharBox(int i, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$textPageGetCharBox$2(this, i, (Continuation) null), continuation);
    }

    public final Object textPageGetCharIndexAtPos(double d, double d2, double d3, double d4, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$textPageGetCharIndexAtPos$2(this, d, d2, d3, d4, (Continuation) null), continuation);
    }

    public final Object textPageCountRects(int i, int i2, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$textPageCountRects$2(this, i, i2, (Continuation) null), continuation);
    }

    public final Object textPageGetRect(int i, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$textPageGetRect$2(this, i, (Continuation) null), continuation);
    }

    public final Object textPageGetBoundedText(RectF rectF, int i, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$textPageGetBoundedText$2(this, rectF, i, (Continuation) null), continuation);
    }

    public final Object getFontSize(int i, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfTextPageKt$getFontSize$2(this, i, (Continuation) null), continuation);
    }

    public void close() {
        this.page.close();
    }

    public final boolean safeClose() {
        try {
            this.page.close();
            return true;
        } catch (IllegalStateException e) {
            Logger.INSTANCE.e("PdfTextPageKt", e, "PdfTextPageKt.safeClose");
            return false;
        }
    }
}
