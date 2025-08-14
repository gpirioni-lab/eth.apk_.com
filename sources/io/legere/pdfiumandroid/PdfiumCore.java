package io.legere.pdfiumandroid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.Surface;
import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.util.AlreadyClosedBehavior;
import io.legere.pdfiumandroid.util.Config;
import io.legere.pdfiumandroid.util.InitLock;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: PdfiumCore.kt */
public final class PdfiumCore {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG;
    /* access modifiers changed from: private */
    public static final InitLock isReady = new InitLock();
    /* access modifiers changed from: private */
    public static final Object lock = new Object();
    private final Config config;
    private final int mCurrentDpi;

    public PdfiumCore() {
        this((Context) null, (Config) null, 3, (DefaultConstructorMarker) null);
    }

    private final native RectF nativeGetLinkRect(long j);

    private final native long nativeOpenDocument(int i, String str);

    private final native long nativeOpenMemDocument(byte[] bArr, String str);

    public final void closePage(PdfDocument pdfDocument, int i) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
    }

    public final void closeTextPage(PdfDocument pdfDocument, int i) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
    }

    public final long openPage(PdfDocument pdfDocument, int i) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        return (long) i;
    }

    public final long openTextPage(PdfDocument pdfDocument, int i) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        return (long) i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x002a, code lost:
        r3 = (r3 = r3.getResources()).getDisplayMetrics();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PdfiumCore(android.content.Context r3, io.legere.pdfiumandroid.util.Config r4) {
        /*
            r2 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r2.<init>()
            r2.config = r4
            io.legere.pdfiumandroid.util.ConfigKt.setPdfiumConfig(r4)
            io.legere.pdfiumandroid.Logger r0 = io.legere.pdfiumandroid.Logger.INSTANCE
            io.legere.pdfiumandroid.LoggerInterface r4 = r4.getLogger()
            r0.setLogger(r4)
            java.lang.String r4 = TAG
            java.lang.String r1 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            java.lang.String r1 = "Starting PdfiumAndroid "
            r0.d(r4, r1)
            if (r3 == 0) goto L_0x0033
            android.content.res.Resources r3 = r3.getResources()
            if (r3 == 0) goto L_0x0033
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            if (r3 == 0) goto L_0x0033
            int r3 = r3.densityDpi
            goto L_0x0034
        L_0x0033:
            r3 = -1
        L_0x0034:
            r2.mCurrentDpi = r3
            io.legere.pdfiumandroid.util.InitLock r3 = isReady
            r3.waitForReady()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.<init>(android.content.Context, io.legere.pdfiumandroid.util.Config):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PdfiumCore(Context context, Config config2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : context, (i & 2) != 0 ? new Config((LoggerInterface) null, (AlreadyClosedBehavior) null, 3, (DefaultConstructorMarker) null) : config2);
    }

    public final Config getConfig() {
        return this.config;
    }

    public final PdfDocument newDocument(ParcelFileDescriptor parcelFileDescriptor) {
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "fd");
        return newDocument(parcelFileDescriptor, (String) null);
    }

    public final PdfDocument newDocument(ParcelFileDescriptor parcelFileDescriptor, String str) {
        PdfDocument pdfDocument;
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "parcelFileDescriptor");
        synchronized (lock) {
            pdfDocument = new PdfDocument(nativeOpenDocument(parcelFileDescriptor.getFd(), str));
            pdfDocument.setParcelFileDescriptor(parcelFileDescriptor);
        }
        return pdfDocument;
    }

    public final PdfDocument newDocument(byte[] bArr) {
        return newDocument(bArr, (String) null);
    }

    public final PdfDocument newDocument(byte[] bArr, String str) {
        PdfDocument pdfDocument;
        synchronized (lock) {
            pdfDocument = new PdfDocument(nativeOpenMemDocument(bArr, str));
            pdfDocument.setParcelFileDescriptor((ParcelFileDescriptor) null);
        }
        return pdfDocument;
    }

    public final void getPageCount(PdfDocument pdfDocument) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        pdfDocument.getPageCount();
    }

    public final void closeDocument(PdfDocument pdfDocument) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        pdfDocument.close();
    }

    public final List<PdfDocument.Bookmark> getTableOfContents(PdfDocument pdfDocument) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        return pdfDocument.getTableOfContents();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.RectF getPageMediaBox(io.legere.pdfiumandroid.PdfDocument r2, int r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            android.graphics.RectF r3 = r2.getPageMediaBox()     // Catch:{ all -> 0x0012 }
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r2, r0)
            return r3
        L_0x0012:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0014 }
        L_0x0014:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.getPageMediaBox(io.legere.pdfiumandroid.PdfDocument, int):android.graphics.RectF");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        kotlin.io.CloseableKt.closeFinally(r4, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001f, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0022, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0023, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0026, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int textPageCountChars(io.legere.pdfiumandroid.PdfDocument r3, int r4) {
        /*
            r2 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            io.legere.pdfiumandroid.PdfPage r3 = r3.openPage(r4)
            io.legere.pdfiumandroid.PdfTextPage r4 = r3.openTextPage()     // Catch:{ all -> 0x0020 }
            int r0 = r4.textPageCountChars()     // Catch:{ all -> 0x0019 }
            r1 = 0
            kotlin.io.CloseableKt.closeFinally(r4, r1)     // Catch:{ all -> 0x0020 }
            kotlin.io.CloseableKt.closeFinally(r3, r1)
            return r0
        L_0x0019:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x001b }
        L_0x001b:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r0)     // Catch:{ all -> 0x0020 }
            throw r1     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.textPageCountChars(io.legere.pdfiumandroid.PdfDocument, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001f, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0022, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0023, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0026, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String textPageGetText(io.legere.pdfiumandroid.PdfDocument r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            io.legere.pdfiumandroid.PdfTextPage r3 = r2.openTextPage()     // Catch:{ all -> 0x0020 }
            java.lang.String r4 = r3.textPageGetText(r4, r5)     // Catch:{ all -> 0x0019 }
            r5 = 0
            kotlin.io.CloseableKt.closeFinally(r3, r5)     // Catch:{ all -> 0x0020 }
            kotlin.io.CloseableKt.closeFinally(r2, r5)
            return r4
        L_0x0019:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x001b }
        L_0x001b:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r4)     // Catch:{ all -> 0x0020 }
            throw r5     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.textPageGetText(io.legere.pdfiumandroid.PdfDocument, int, int, int):java.lang.String");
    }

    public final PdfDocument.Meta getDocumentMeta(PdfDocument pdfDocument) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        return pdfDocument.getDocumentMeta();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getPageWidthPoint(io.legere.pdfiumandroid.PdfDocument r2, int r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            int r3 = r2.getPageWidthPoint()     // Catch:{ all -> 0x0012 }
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r2, r0)
            return r3
        L_0x0012:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0014 }
        L_0x0014:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.getPageWidthPoint(io.legere.pdfiumandroid.PdfDocument, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getPageHeightPoint(io.legere.pdfiumandroid.PdfDocument r2, int r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            int r3 = r2.getPageHeightPoint()     // Catch:{ all -> 0x0012 }
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r2, r0)
            return r3
        L_0x0012:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0014 }
        L_0x0014:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.getPageHeightPoint(io.legere.pdfiumandroid.PdfDocument, int):int");
    }

    public static /* synthetic */ void renderPageBitmap$default(PdfiumCore pdfiumCore, PdfDocument pdfDocument, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, int i6, Object obj) {
        int i7 = i6;
        pdfiumCore.renderPageBitmap(pdfDocument, bitmap, i, i2, i3, i4, i5, (i7 & 128) != 0 ? false : z, (i7 & 256) != 0 ? false : z2);
    }

    public final void renderPageBitmap(PdfDocument pdfDocument, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        Throwable th;
        PdfDocument pdfDocument2 = pdfDocument;
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        int i6 = i;
        PdfPage openPage = pdfDocument.openPage(i);
        try {
            openPage.renderPageBitmap(bitmap, i2, i3, i4, i5, z, z2);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(openPage, (Throwable) null);
        } catch (Throwable th2) {
            Throwable th3 = th2;
            CloseableKt.closeFinally(openPage, th);
            throw th3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001f, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0022, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0023, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0026, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.RectF textPageGetRect(io.legere.pdfiumandroid.PdfDocument r2, int r3, int r4) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            io.legere.pdfiumandroid.PdfTextPage r3 = r2.openTextPage()     // Catch:{ all -> 0x0020 }
            android.graphics.RectF r4 = r3.textPageGetRect(r4)     // Catch:{ all -> 0x0019 }
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r3, r0)     // Catch:{ all -> 0x0020 }
            kotlin.io.CloseableKt.closeFinally(r2, r0)
            return r4
        L_0x0019:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x001b }
        L_0x001b:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r4)     // Catch:{ all -> 0x0020 }
            throw r0     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.textPageGetRect(io.legere.pdfiumandroid.PdfDocument, int, int):android.graphics.RectF");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0024, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0027, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0028, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002b, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String textPageGetBoundedText(io.legere.pdfiumandroid.PdfDocument r2, int r3, android.graphics.RectF r4, int r5) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "sourceRect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            io.legere.pdfiumandroid.PdfTextPage r3 = r2.openTextPage()     // Catch:{ all -> 0x0025 }
            java.lang.String r4 = r3.textPageGetBoundedText(r4, r5)     // Catch:{ all -> 0x001e }
            r5 = 0
            kotlin.io.CloseableKt.closeFinally(r3, r5)     // Catch:{ all -> 0x0025 }
            kotlin.io.CloseableKt.closeFinally(r2, r5)
            return r4
        L_0x001e:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r4)     // Catch:{ all -> 0x0025 }
            throw r5     // Catch:{ all -> 0x0025 }
        L_0x0025:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.textPageGetBoundedText(io.legere.pdfiumandroid.PdfDocument, int, android.graphics.RectF, int):java.lang.String");
    }

    public final RectF mapRectToPage(PdfDocument pdfDocument, int i, int i2, int i3, int i4, int i5, int i6, Rect rect) {
        Throwable th;
        PdfDocument pdfDocument2 = pdfDocument;
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        Intrinsics.checkNotNullParameter(rect, "coords");
        PdfPage openPage = pdfDocument.openPage(i);
        try {
            RectF mapRectToPage = openPage.mapRectToPage(i2, i3, i4, i5, i6, rect);
            CloseableKt.closeFinally(openPage, (Throwable) null);
            return mapRectToPage;
        } catch (Throwable th2) {
            Throwable th3 = th2;
            CloseableKt.closeFinally(openPage, th);
            throw th3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001f, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0022, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0023, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0026, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int textPageCountRects(io.legere.pdfiumandroid.PdfDocument r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            io.legere.pdfiumandroid.PdfTextPage r3 = r2.openTextPage()     // Catch:{ all -> 0x0020 }
            int r4 = r3.textPageCountRects(r4, r5)     // Catch:{ all -> 0x0019 }
            r5 = 0
            kotlin.io.CloseableKt.closeFinally(r3, r5)     // Catch:{ all -> 0x0020 }
            kotlin.io.CloseableKt.closeFinally(r2, r5)
            return r4
        L_0x0019:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x001b }
        L_0x001b:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r4)     // Catch:{ all -> 0x0020 }
            throw r5     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.textPageCountRects(io.legere.pdfiumandroid.PdfDocument, int, int, int):int");
    }

    public final Long[] openPage(PdfDocument pdfDocument, int i, int i2) {
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        return (Long[]) CollectionsKt___CollectionsKt.toList(new LongRange((long) i, (long) i2)).toArray(new Long[0]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getPageWidth(io.legere.pdfiumandroid.PdfDocument r2, int r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            int r3 = r1.mCurrentDpi     // Catch:{ all -> 0x0014 }
            int r3 = r2.getPageWidth(r3)     // Catch:{ all -> 0x0014 }
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r2, r0)
            return r3
        L_0x0014:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0016 }
        L_0x0016:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.getPageWidth(io.legere.pdfiumandroid.PdfDocument, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getPageHeight(io.legere.pdfiumandroid.PdfDocument r2, int r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            int r3 = r1.mCurrentDpi     // Catch:{ all -> 0x0014 }
            int r3 = r2.getPageHeight(r3)     // Catch:{ all -> 0x0014 }
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r2, r0)
            return r3
        L_0x0014:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0016 }
        L_0x0016:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.getPageHeight(io.legere.pdfiumandroid.PdfDocument, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.legere.pdfiumandroid.util.Size getPageSize(io.legere.pdfiumandroid.PdfDocument r2, int r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            int r3 = r1.mCurrentDpi     // Catch:{ all -> 0x0014 }
            io.legere.pdfiumandroid.util.Size r3 = r2.getPageSize(r3)     // Catch:{ all -> 0x0014 }
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r2, r0)
            return r3
        L_0x0014:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0016 }
        L_0x0016:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.getPageSize(io.legere.pdfiumandroid.PdfDocument, int):io.legere.pdfiumandroid.util.Size");
    }

    public static /* synthetic */ void renderPage$default(PdfiumCore pdfiumCore, PdfDocument pdfDocument, Surface surface, int i, int i2, int i3, int i4, int i5, boolean z, int i6, Object obj) {
        pdfiumCore.renderPage(pdfDocument, surface, i, i2, i3, i4, i5, (i6 & 128) != 0 ? false : z);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001c, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        kotlin.io.CloseableKt.closeFinally(r8, r9);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void renderPage(io.legere.pdfiumandroid.PdfDocument r8, android.view.Surface r9, int r10, int r11, int r12, int r13, int r14, boolean r15) {
        /*
            r7 = this;
            java.lang.String r15 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r15)
            io.legere.pdfiumandroid.PdfPage r8 = r8.openPage(r10)
            r6 = 0
            r0 = r8
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r0.renderPage(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x001a }
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x001a }
            r9 = 0
            kotlin.io.CloseableKt.closeFinally(r8, r9)
            return
        L_0x001a:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x001c }
        L_0x001c:
            r10 = move-exception
            kotlin.io.CloseableKt.closeFinally(r8, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.renderPage(io.legere.pdfiumandroid.PdfDocument, android.view.Surface, int, int, int, int, int, boolean):void");
    }

    public static /* synthetic */ void renderPageBitmap$default(PdfiumCore pdfiumCore, PdfDocument pdfDocument, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, boolean z, int i6, Object obj) {
        pdfiumCore.renderPageBitmap(pdfDocument, bitmap, i, i2, i3, i4, i5, (i6 & 128) != 0 ? false : z);
    }

    public final void renderPageBitmap(PdfDocument pdfDocument, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, boolean z) {
        Throwable th;
        PdfDocument pdfDocument2 = pdfDocument;
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        int i6 = i;
        PdfPage openPage = pdfDocument.openPage(i);
        try {
            PdfPage.renderPageBitmap$default(openPage, bitmap, i2, i3, i4, i5, z, false, 64, (Object) null);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(openPage, (Throwable) null);
        } catch (Throwable th2) {
            Throwable th3 = th2;
            CloseableKt.closeFinally(openPage, th);
            throw th3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0014, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<io.legere.pdfiumandroid.PdfDocument.Link> getPageLinks(io.legere.pdfiumandroid.PdfDocument r2, int r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pdfDocument"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.legere.pdfiumandroid.PdfPage r2 = r2.openPage(r3)
            java.util.List r3 = r2.getPageLinks()     // Catch:{ all -> 0x0012 }
            r0 = 0
            kotlin.io.CloseableKt.closeFinally(r2, r0)
            return r3
        L_0x0012:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0014 }
        L_0x0014:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.legere.pdfiumandroid.PdfiumCore.getPageLinks(io.legere.pdfiumandroid.PdfDocument, int):java.util.List");
    }

    public final Point mapPageCoordsToDevice(PdfDocument pdfDocument, int i, int i2, int i3, int i4, int i5, int i6, double d, double d2) {
        Throwable th;
        PdfDocument pdfDocument2 = pdfDocument;
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        PdfPage openPage = pdfDocument.openPage(i);
        try {
            Point mapPageCoordsToDevice = openPage.mapPageCoordsToDevice(i2, i3, i4, i5, i6, d, d2);
            CloseableKt.closeFinally(openPage, (Throwable) null);
            return mapPageCoordsToDevice;
        } catch (Throwable th2) {
            Throwable th3 = th2;
            CloseableKt.closeFinally(openPage, th);
            throw th3;
        }
    }

    public final Rect mapRectToDevice(PdfDocument pdfDocument, int i, int i2, int i3, int i4, int i5, int i6, RectF rectF) {
        Throwable th;
        PdfDocument pdfDocument2 = pdfDocument;
        Intrinsics.checkNotNullParameter(pdfDocument, "pdfDocument");
        Intrinsics.checkNotNullParameter(rectF, "coords");
        PdfPage openPage = pdfDocument.openPage(i);
        try {
            Rect mapRectToDevice = openPage.mapRectToDevice(i2, i3, i4, i5, i6, rectF);
            CloseableKt.closeFinally(openPage, (Throwable) null);
            return mapRectToDevice;
        } catch (Throwable th2) {
            Throwable th3 = th2;
            CloseableKt.closeFinally(openPage, th);
            throw th3;
        }
    }

    static {
        String name = PdfiumCore.class.getName();
        TAG = name;
        Log.d(name, "init");
        new Thread(new PdfiumCore$$ExternalSyntheticLambda0()).start();
    }

    /* compiled from: PdfiumCore.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object getLock() {
            return PdfiumCore.lock;
        }

        public final InitLock isReady() {
            return PdfiumCore.isReady;
        }
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$28() {
        String str = TAG;
        Log.d(str, "init thread start");
        synchronized (lock) {
            Log.d(str, "init in lock");
            try {
                System.loadLibrary("absl.cr");
                System.loadLibrary("c++_chrome.cr");
                System.loadLibrary("chrome_zlib.cr");
                System.loadLibrary("icuuc.cr");
                System.loadLibrary("partition_alloc.cr");
                System.loadLibrary("pdfium.cr");
                System.loadLibrary("pdfiumandroid");
                isReady.markReady();
            } catch (UnsatisfiedLinkError e) {
                Logger logger = Logger.INSTANCE;
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger.e(str2, e, "Native libraries failed to load");
            }
            Log.d(TAG, "init in lock");
            Unit unit = Unit.INSTANCE;
        }
    }
}
