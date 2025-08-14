package io.legere.pdfiumandroid.suspend;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Surface;
import io.legere.pdfiumandroid.Logger;
import io.legere.pdfiumandroid.PdfPage;
import java.io.Closeable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: PdfPageKt.kt */
public final class PdfPageKt implements Closeable {
    /* access modifiers changed from: private */
    public final CoroutineDispatcher dispatcher;
    private final PdfPage page;

    public PdfPageKt(PdfPage pdfPage, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(pdfPage, "page");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.page = pdfPage;
        this.dispatcher = coroutineDispatcher;
    }

    public final PdfPage getPage() {
        return this.page;
    }

    public final Object openTextPage(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$openTextPage$2(this, (Continuation) null), continuation);
    }

    public final Object getPageWidth(int i, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageWidth$2(this, i, (Continuation) null), continuation);
    }

    public final Object getPageHeight(int i, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageHeight$2(this, i, (Continuation) null), continuation);
    }

    public final Object getPageWidthPoint(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageWidthPoint$2(this, (Continuation) null), continuation);
    }

    public final Object getPageHeightPoint(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageHeightPoint$2(this, (Continuation) null), continuation);
    }

    public final Object getPageCropBox(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageCropBox$2(this, (Continuation) null), continuation);
    }

    public final Object getPageMediaBox(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageMediaBox$2(this, (Continuation) null), continuation);
    }

    public final Object getPageBleedBox(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageBleedBox$2(this, (Continuation) null), continuation);
    }

    public final Object getPageTrimBox(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageTrimBox$2(this, (Continuation) null), continuation);
    }

    public final Object getPageArtBox(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageArtBox$2(this, (Continuation) null), continuation);
    }

    public final Object getPageBoundingBox(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageBoundingBox$2(this, (Continuation) null), continuation);
    }

    public final Object getPageSize(int i, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageSize$2(this, i, (Continuation) null), continuation);
    }

    public final Object renderPage(Surface surface, int i, int i2, int i3, int i4, Continuation continuation) {
        Object withContext = BuildersKt.withContext(this.dispatcher, new PdfPageKt$renderPage$2(this, surface, i, i2, i3, i4, (Continuation) null), continuation);
        return withContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public static /* synthetic */ Object renderPageBitmap$default(PdfPageKt pdfPageKt, Bitmap bitmap, int i, int i2, int i3, int i4, boolean z, boolean z2, Continuation continuation, int i5, Object obj) {
        return pdfPageKt.renderPageBitmap(bitmap, i, i2, i3, i4, (i5 & 32) != 0 ? false : z, (i5 & 64) != 0 ? false : z2, continuation);
    }

    public final Object renderPageBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, boolean z, boolean z2, Continuation continuation) {
        Object withContext = BuildersKt.withContext(this.dispatcher, new PdfPageKt$renderPageBitmap$2(this, bitmap, i, i2, i3, i4, z, z2, (Continuation) null), continuation);
        return withContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public static /* synthetic */ Object renderPageBitmap$default(PdfPageKt pdfPageKt, Bitmap bitmap, Matrix matrix, RectF rectF, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        return pdfPageKt.renderPageBitmap(bitmap, matrix, rectF, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, continuation);
    }

    public final Object renderPageBitmap(Bitmap bitmap, Matrix matrix, RectF rectF, boolean z, boolean z2, Continuation continuation) {
        Object withContext = BuildersKt.withContext(this.dispatcher, new PdfPageKt$renderPageBitmap$4(this, bitmap, matrix, rectF, z, z2, (Continuation) null), continuation);
        return withContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public final Object getPageLinks(Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$getPageLinks$2(this, (Continuation) null), continuation);
    }

    public final Object mapPageCoordsToDevice(int i, int i2, int i3, int i4, int i5, double d, double d2, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$mapPageCoordsToDevice$2(this, i, i2, i3, i4, i5, d, d2, (Continuation) null), continuation);
    }

    public final Object mapDeviceCoordsToPage(int i, int i2, int i3, int i4, int i5, int i6, int i7, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$mapDeviceCoordsToPage$2(this, i, i2, i3, i4, i5, i6, i7, (Continuation) null), continuation);
    }

    public final Object mapRectToDevice(int i, int i2, int i3, int i4, int i5, RectF rectF, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$mapRectToDevice$2(this, i, i2, i3, i4, i5, rectF, (Continuation) null), continuation);
    }

    public final Object mapRectToPage(int i, int i2, int i3, int i4, int i5, Rect rect, Continuation continuation) {
        return BuildersKt.withContext(this.dispatcher, new PdfPageKt$mapRectToPage$2(this, i, i2, i3, i4, i5, rect, (Continuation) null), continuation);
    }

    public void close() {
        this.page.close();
    }

    public final boolean safeClose() {
        try {
            this.page.close();
            return true;
        } catch (IllegalStateException e) {
            Logger.INSTANCE.e("PdfPageKt", e, "PdfPageKt.safeClose");
            return false;
        }
    }
}
