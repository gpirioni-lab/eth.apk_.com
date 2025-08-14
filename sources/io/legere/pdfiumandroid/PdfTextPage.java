package io.legere.pdfiumandroid;

import android.graphics.RectF;
import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.util.ConfigKt;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PdfTextPage.kt */
public final class PdfTextPage implements Closeable {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG = PdfTextPage.class.getName();
    private final PdfDocument doc;
    private boolean isClosed;
    private final int pageIndex;
    private final Map<Integer, PdfDocument.PageCount> pageMap;
    private final long pagePtr;

    /* compiled from: PdfTextPage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final native void nativeCloseTextPage(long j);

    private final native double nativeGetFontSize(long j, int i);

    private final native int nativeTextCountChars(long j);

    private final native int nativeTextCountRects(long j, int i, int i2);

    private final native int nativeTextGetBoundedText(long j, double d, double d2, double d3, double d4, short[] sArr);

    private final native double[] nativeTextGetCharBox(long j, int i);

    private final native int nativeTextGetCharIndexAtPos(long j, double d, double d2, double d3, double d4);

    private final native double[] nativeTextGetRect(long j, int i);

    private final native int nativeTextGetText(long j, int i, int i2, short[] sArr);

    private final native int nativeTextGetTextByteArray(long j, int i, int i2, byte[] bArr);

    private final native int nativeTextGetUnicode(long j, int i);

    public PdfTextPage(PdfDocument pdfDocument, int i, long j, Map<Integer, PdfDocument.PageCount> map) {
        Intrinsics.checkNotNullParameter(pdfDocument, "doc");
        Intrinsics.checkNotNullParameter(map, "pageMap");
        this.doc = pdfDocument;
        this.pageIndex = i;
        this.pagePtr = j;
        this.pageMap = map;
    }

    public final PdfDocument getDoc() {
        return this.doc;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final long getPagePtr() {
        return this.pagePtr;
    }

    public final Map<Integer, PdfDocument.PageCount> getPageMap() {
        return this.pageMap;
    }

    public final int textPageCountChars() {
        int nativeTextCountChars;
        if (ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            return -1;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            nativeTextCountChars = nativeTextCountChars(this.pagePtr);
        }
        return nativeTextCountChars;
    }

    public final String textPageGetTextLegacy(int i, int i2) {
        if (ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            return null;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            try {
                short[] sArr = new short[(i2 + 1)];
                int nativeTextGetText = nativeTextGetText(this.pagePtr, i, i2, sArr);
                if (nativeTextGetText <= 0) {
                    return "";
                }
                int i3 = nativeTextGetText - 1;
                byte[] bArr = new byte[(i3 * 2)];
                ByteBuffer wrap = ByteBuffer.wrap(bArr);
                wrap.order(ByteOrder.LITTLE_ENDIAN);
                for (int i4 = 0; i4 < i3; i4++) {
                    wrap.putShort(sArr[i4]);
                }
                Charset charset = StandardCharsets.UTF_16LE;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_16LE");
                String str = new String(bArr, charset);
                return str;
            } catch (NullPointerException e) {
                Logger logger = Logger.INSTANCE;
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger.e(str2, e, "mContext may be null");
                return null;
            } catch (Exception e2) {
                Logger logger2 = Logger.INSTANCE;
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                logger2.e(str3, e2, "Exception throw from native");
                return null;
            }
        }
    }

    public final String textPageGetText(int i, int i2) {
        if (ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            return null;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            try {
                byte[] bArr = new byte[(i2 * 2)];
                if (nativeTextGetTextByteArray(this.pagePtr, i, i2, bArr) <= 0) {
                    return "";
                }
                Charset charset = StandardCharsets.UTF_16LE;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_16LE");
                String str = new String(bArr, charset);
                return str;
            } catch (NullPointerException e) {
                Logger logger = Logger.INSTANCE;
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger.e(str2, e, "mContext may be null");
                return null;
            } catch (Exception e2) {
                Logger logger2 = Logger.INSTANCE;
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                logger2.e(str3, e2, "Exception throw from native");
                return null;
            }
        }
    }

    public final char textPageGetUnicode(int i) {
        char nativeTextGetUnicode;
        if (!this.isClosed && !this.doc.isClosed()) {
            synchronized (PdfiumCore.Companion.getLock()) {
                nativeTextGetUnicode = (char) nativeTextGetUnicode(this.pagePtr, i);
            }
            return nativeTextGetUnicode;
        }
        throw new IllegalStateException("Already closed".toString());
    }

    public final RectF textPageGetCharBox(int i) {
        if (ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            return null;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            try {
                double[] nativeTextGetCharBox = nativeTextGetCharBox(this.pagePtr, i);
                RectF rectF = new RectF();
                rectF.left = (float) nativeTextGetCharBox[0];
                rectF.right = (float) nativeTextGetCharBox[1];
                rectF.bottom = (float) nativeTextGetCharBox[2];
                rectF.top = (float) nativeTextGetCharBox[3];
                return rectF;
            } catch (NullPointerException e) {
                Logger logger = Logger.INSTANCE;
                String str = TAG;
                Intrinsics.checkNotNullExpressionValue(str, "TAG");
                logger.e(str, e, "mContext may be null");
                Unit unit = Unit.INSTANCE;
                return null;
            } catch (Exception e2) {
                Logger logger2 = Logger.INSTANCE;
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger2.e(str2, e2, "Exception throw from native");
                Unit unit2 = Unit.INSTANCE;
                return null;
            }
        }
    }

    public final int textPageGetCharIndexAtPos(double d, double d2, double d3, double d4) {
        int nativeTextGetCharIndexAtPos;
        if (ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            return -1;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            try {
                nativeTextGetCharIndexAtPos = nativeTextGetCharIndexAtPos(this.pagePtr, d, d2, d3, d4);
            } catch (Exception e) {
                Logger logger = Logger.INSTANCE;
                String str = TAG;
                Intrinsics.checkNotNullExpressionValue(str, "TAG");
                logger.e(str, e, "Exception throw from native");
                Unit unit = Unit.INSTANCE;
                return -1;
            }
        }
        return nativeTextGetCharIndexAtPos;
    }

    public final int textPageCountRects(int i, int i2) {
        if (!this.isClosed && !this.doc.isClosed()) {
            synchronized (PdfiumCore.Companion.getLock()) {
                try {
                    int nativeTextCountRects = nativeTextCountRects(this.pagePtr, i, i2);
                    return nativeTextCountRects;
                } catch (NullPointerException e) {
                    Logger logger = Logger.INSTANCE;
                    String str = TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "TAG");
                    logger.e(str, e, "mContext may be null");
                    Unit unit = Unit.INSTANCE;
                    return -1;
                } catch (Exception e2) {
                    Logger logger2 = Logger.INSTANCE;
                    String str2 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                    logger2.e(str2, e2, "Exception throw from native");
                    Unit unit2 = Unit.INSTANCE;
                    return -1;
                }
            }
        } else {
            throw new IllegalStateException("Already closed".toString());
        }
    }

    public final RectF textPageGetRect(int i) {
        RectF rectF = null;
        if (ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            return null;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            try {
                double[] nativeTextGetRect = nativeTextGetRect(this.pagePtr, i);
                RectF rectF2 = new RectF();
                rectF2.left = (float) nativeTextGetRect[0];
                rectF2.top = (float) nativeTextGetRect[1];
                rectF2.right = (float) nativeTextGetRect[2];
                rectF2.bottom = (float) nativeTextGetRect[3];
                rectF = rectF2;
            } catch (NullPointerException e) {
                Logger logger = Logger.INSTANCE;
                String str = TAG;
                Intrinsics.checkNotNullExpressionValue(str, "TAG");
                logger.e(str, e, "mContext may be null");
            } catch (Exception e2) {
                Logger logger2 = Logger.INSTANCE;
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger2.e(str2, e2, "Exception throw from native");
            }
        }
        return rectF;
    }

    public final String textPageGetBoundedText(RectF rectF, int i) {
        RectF rectF2 = rectF;
        Intrinsics.checkNotNullParameter(rectF2, "rect");
        String str = null;
        if (ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            return null;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            try {
                short[] sArr = new short[(i + 1)];
                long j = this.pagePtr;
                double d = (double) rectF2.left;
                double d2 = (double) rectF2.top;
                double d3 = (double) rectF2.right;
                double d4 = (double) rectF2.bottom;
                short[] sArr2 = sArr;
                int nativeTextGetBoundedText = nativeTextGetBoundedText(j, d, d2, d3, d4, sArr) - 1;
                byte[] bArr = new byte[(nativeTextGetBoundedText * 2)];
                ByteBuffer wrap = ByteBuffer.wrap(bArr);
                wrap.order(ByteOrder.LITTLE_ENDIAN);
                for (int i2 = 0; i2 < nativeTextGetBoundedText; i2++) {
                    wrap.putShort(sArr2[i2]);
                }
                Charset charset = StandardCharsets.UTF_16LE;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_16LE");
                str = new String(bArr, charset);
            } catch (NullPointerException e) {
                Logger logger = Logger.INSTANCE;
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger.e(str2, e, "mContext may be null");
            } catch (Exception e2) {
                Logger logger2 = Logger.INSTANCE;
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                logger2.e(str3, e2, "Exception throw from native");
            }
        }
        return str;
    }

    public final double getFontSize(int i) {
        double nativeGetFontSize;
        if (ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            return 0.0d;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            nativeGetFontSize = nativeGetFontSize(this.pagePtr, i);
        }
        return nativeGetFontSize;
    }

    public void close() {
        if (!ConfigKt.handleAlreadyClosed(this.isClosed || this.doc.isClosed())) {
            synchronized (PdfiumCore.Companion.getLock()) {
                PdfDocument.PageCount pageCount = this.pageMap.get(Integer.valueOf(this.pageIndex));
                if (pageCount == null || pageCount.getCount() <= 1) {
                    this.pageMap.remove(Integer.valueOf(this.pageIndex));
                    this.isClosed = true;
                    nativeCloseTextPage(this.pagePtr);
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                pageCount.setCount(pageCount.getCount() - 1);
            }
        }
    }
}
