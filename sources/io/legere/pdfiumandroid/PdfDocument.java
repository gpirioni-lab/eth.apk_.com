package io.legere.pdfiumandroid;

import android.graphics.RectF;
import android.os.ParcelFileDescriptor;
import io.legere.pdfiumandroid.util.ConfigKt;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PdfDocument.kt */
public final class PdfDocument implements Closeable {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final int FPDF_INCREMENTAL = 1;
    public static final int FPDF_NO_INCREMENTAL = 2;
    public static final int FPDF_REMOVE_SECURITY = 3;
    private static final String TAG = PdfDocument.class.getName();
    private boolean isClosed;
    private final long mNativeDocPtr;
    private final Map<Integer, PageCount> pageMap = new LinkedHashMap();
    private ParcelFileDescriptor parcelFileDescriptor;
    private final Map<Integer, PageCount> textPageMap = new LinkedHashMap();

    /* compiled from: PdfDocument.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final native void nativeCloseDocument(long j);

    private final native long nativeGetBookmarkDestIndex(long j, long j2);

    private final native String nativeGetBookmarkTitle(long j);

    private final native String nativeGetDocumentMetaText(long j, String str);

    private final native Long nativeGetFirstChildBookmark(long j, Long l);

    private final native int[] nativeGetPageCharCounts(long j);

    private final native int nativeGetPageCount(long j);

    private final native Long nativeGetSiblingBookmark(long j, long j2);

    private final native long nativeLoadPage(long j, int i);

    private final native long[] nativeLoadPages(long j, int i, int i2);

    private final native long nativeLoadTextPage(long j, long j2);

    private final native boolean nativeSaveAsCopy(long j, PdfWriteCallback pdfWriteCallback, int i);

    public PdfDocument(long j) {
        this.mNativeDocPtr = j;
    }

    public final long getMNativeDocPtr() {
        return this.mNativeDocPtr;
    }

    public final boolean isClosed() {
        return this.isClosed;
    }

    public final ParcelFileDescriptor getParcelFileDescriptor() {
        return this.parcelFileDescriptor;
    }

    public final void setParcelFileDescriptor(ParcelFileDescriptor parcelFileDescriptor2) {
        this.parcelFileDescriptor = parcelFileDescriptor2;
    }

    public final int getPageCount() {
        int nativeGetPageCount;
        if (ConfigKt.handleAlreadyClosed(this.isClosed)) {
            return 0;
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            nativeGetPageCount = nativeGetPageCount(this.mNativeDocPtr);
        }
        return nativeGetPageCount;
    }

    public final int[] getPageCharCounts() {
        int[] nativeGetPageCharCounts;
        if (ConfigKt.handleAlreadyClosed(this.isClosed)) {
            return new int[0];
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            nativeGetPageCharCounts = nativeGetPageCharCounts(this.mNativeDocPtr);
        }
        return nativeGetPageCharCounts;
    }

    public final PdfPage openPage(int i) {
        PageCount pageCount;
        if (!this.isClosed) {
            synchronized (PdfiumCore.Companion.getLock()) {
                if (!this.pageMap.containsKey(Integer.valueOf(i)) || (pageCount = this.pageMap.get(Integer.valueOf(i))) == null) {
                    long nativeLoadPage = nativeLoadPage(this.mNativeDocPtr, i);
                    this.pageMap.put(Integer.valueOf(i), new PageCount(nativeLoadPage, 1));
                    PdfPage pdfPage = new PdfPage(this, i, nativeLoadPage, this.pageMap);
                    return pdfPage;
                }
                pageCount.setCount(pageCount.getCount() + 1);
                PdfPage pdfPage2 = new PdfPage(this, i, pageCount.getPagePtr(), this.pageMap);
                return pdfPage2;
            }
        }
        throw new IllegalStateException("Already closed".toString());
    }

    public final List<PdfPage> openPages(int i, int i2) {
        ArrayList arrayList;
        if (ConfigKt.handleAlreadyClosed(this.isClosed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            long[] nativeLoadPages = nativeLoadPages(this.mNativeDocPtr, i, i2);
            for (long j : nativeLoadPages) {
                if (i > i2) {
                    break;
                }
                i++;
            }
            arrayList = new ArrayList(nativeLoadPages.length);
            for (long pdfPage : nativeLoadPages) {
                arrayList.add(new PdfPage(this, i, pdfPage, this.pageMap));
            }
        }
        return arrayList;
    }

    public final Meta getDocumentMeta() {
        Meta meta;
        if (ConfigKt.handleAlreadyClosed(this.isClosed)) {
            return new Meta();
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            meta = new Meta();
            meta.setTitle(nativeGetDocumentMetaText(this.mNativeDocPtr, "Title"));
            meta.setAuthor(nativeGetDocumentMetaText(this.mNativeDocPtr, "Author"));
            meta.setSubject(nativeGetDocumentMetaText(this.mNativeDocPtr, "Subject"));
            meta.setKeywords(nativeGetDocumentMetaText(this.mNativeDocPtr, "Keywords"));
            meta.setCreator(nativeGetDocumentMetaText(this.mNativeDocPtr, "Creator"));
            meta.setProducer(nativeGetDocumentMetaText(this.mNativeDocPtr, "Producer"));
            meta.setCreationDate(nativeGetDocumentMetaText(this.mNativeDocPtr, "CreationDate"));
            meta.setModDate(nativeGetDocumentMetaText(this.mNativeDocPtr, "ModDate"));
        }
        return meta;
    }

    private final void recursiveGetBookmark(List<Bookmark> list, long j, long j2) {
        long j3;
        long j4 = j;
        if (!ConfigKt.handleAlreadyClosed(this.isClosed)) {
            Bookmark bookmark = new Bookmark();
            bookmark.setMNativePtr(j4);
            bookmark.setTitle(nativeGetBookmarkTitle(j4));
            bookmark.setPageIdx(nativeGetBookmarkDestIndex(this.mNativeDocPtr, j4));
            List<Bookmark> list2 = list;
            list.add(bookmark);
            Long nativeGetFirstChildBookmark = nativeGetFirstChildBookmark(this.mNativeDocPtr, Long.valueOf(j));
            if (nativeGetFirstChildBookmark == null || j2 >= 16) {
                j3 = j2;
            } else {
                recursiveGetBookmark(bookmark.getChildren(), nativeGetFirstChildBookmark.longValue(), j2);
                j3 = j2 + 1;
            }
            Long nativeGetSiblingBookmark = nativeGetSiblingBookmark(this.mNativeDocPtr, j4);
            if (nativeGetSiblingBookmark != null && j3 < 16) {
                recursiveGetBookmark(list, nativeGetSiblingBookmark.longValue(), j3);
            }
        }
    }

    public final List<Bookmark> getTableOfContents() {
        ArrayList arrayList;
        if (ConfigKt.handleAlreadyClosed(this.isClosed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            arrayList = new ArrayList();
            Long nativeGetFirstChildBookmark = nativeGetFirstChildBookmark(this.mNativeDocPtr, (Long) null);
            if (nativeGetFirstChildBookmark != null) {
                recursiveGetBookmark(arrayList, nativeGetFirstChildBookmark.longValue(), 1);
            }
        }
        return arrayList;
    }

    public final PdfTextPage openTextPage(PdfPage pdfPage) {
        PageCount pageCount;
        Intrinsics.checkNotNullParameter(pdfPage, "page");
        if (!this.isClosed) {
            synchronized (PdfiumCore.Companion.getLock()) {
                if (!this.textPageMap.containsKey(Integer.valueOf(pdfPage.getPageIndex())) || (pageCount = this.textPageMap.get(Integer.valueOf(pdfPage.getPageIndex()))) == null) {
                    long nativeLoadTextPage = nativeLoadTextPage(this.mNativeDocPtr, pdfPage.getPagePtr());
                    this.textPageMap.put(Integer.valueOf(pdfPage.getPageIndex()), new PageCount(nativeLoadTextPage, 1));
                    PdfTextPage pdfTextPage = new PdfTextPage(this, pdfPage.getPageIndex(), nativeLoadTextPage, this.textPageMap);
                    return pdfTextPage;
                }
                pageCount.setCount(pageCount.getCount() + 1);
                PdfTextPage pdfTextPage2 = new PdfTextPage(this, pdfPage.getPageIndex(), pageCount.getPagePtr(), this.textPageMap);
                return pdfTextPage2;
            }
        }
        throw new IllegalStateException("Already closed".toString());
    }

    public final List<PdfTextPage> openTextPages(int i, int i2) {
        ArrayList arrayList;
        if (ConfigKt.handleAlreadyClosed(this.isClosed)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        synchronized (PdfiumCore.Companion.getLock()) {
            long[] nativeLoadPages = nativeLoadPages(this.mNativeDocPtr, i, i2);
            arrayList = new ArrayList(nativeLoadPages.length);
            int length = nativeLoadPages.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = i4 + 1;
                arrayList.add(new PdfTextPage(this, i + i4, nativeLoadPages[i3], this.textPageMap));
                i3++;
                i4 = i5;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ boolean saveAsCopy$default(PdfDocument pdfDocument, PdfWriteCallback pdfWriteCallback, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return pdfDocument.saveAsCopy(pdfWriteCallback, i);
    }

    public final boolean saveAsCopy(PdfWriteCallback pdfWriteCallback, int i) {
        Intrinsics.checkNotNullParameter(pdfWriteCallback, "callback");
        if (ConfigKt.handleAlreadyClosed(this.isClosed)) {
            return false;
        }
        return nativeSaveAsCopy(this.mNativeDocPtr, pdfWriteCallback, i);
    }

    public void close() {
        if (!ConfigKt.handleAlreadyClosed(this.isClosed)) {
            Logger logger = Logger.INSTANCE;
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            logger.d(str, "PdfDocument.close");
            synchronized (PdfiumCore.Companion.getLock()) {
                this.isClosed = true;
                nativeCloseDocument(this.mNativeDocPtr);
                ParcelFileDescriptor parcelFileDescriptor2 = this.parcelFileDescriptor;
                if (parcelFileDescriptor2 != null) {
                    parcelFileDescriptor2.close();
                }
                this.parcelFileDescriptor = null;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: PdfDocument.kt */
    public static final class Meta {
        private String author;
        private String creationDate;
        private String creator;
        private String keywords;
        private String modDate;
        private String producer;
        private String subject;
        private String title;

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final String getAuthor() {
            return this.author;
        }

        public final void setAuthor(String str) {
            this.author = str;
        }

        public final String getSubject() {
            return this.subject;
        }

        public final void setSubject(String str) {
            this.subject = str;
        }

        public final String getKeywords() {
            return this.keywords;
        }

        public final void setKeywords(String str) {
            this.keywords = str;
        }

        public final String getCreator() {
            return this.creator;
        }

        public final void setCreator(String str) {
            this.creator = str;
        }

        public final String getProducer() {
            return this.producer;
        }

        public final void setProducer(String str) {
            this.producer = str;
        }

        public final String getCreationDate() {
            return this.creationDate;
        }

        public final void setCreationDate(String str) {
            this.creationDate = str;
        }

        public final String getModDate() {
            return this.modDate;
        }

        public final void setModDate(String str) {
            this.modDate = str;
        }
    }

    /* compiled from: PdfDocument.kt */
    public static final class Bookmark {
        private final List<Bookmark> children = new ArrayList();
        private long mNativePtr;
        private long pageIdx;
        private String title;

        public final List<Bookmark> getChildren() {
            return this.children;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final long getPageIdx() {
            return this.pageIdx;
        }

        public final void setPageIdx(long j) {
            this.pageIdx = j;
        }

        public final long getMNativePtr() {
            return this.mNativePtr;
        }

        public final void setMNativePtr(long j) {
            this.mNativePtr = j;
        }
    }

    /* compiled from: PdfDocument.kt */
    public static final class Link {
        private final RectF bounds;
        private final Integer destPageIdx;
        private final String uri;

        public Link(RectF rectF, Integer num, String str) {
            Intrinsics.checkNotNullParameter(rectF, "bounds");
            this.bounds = rectF;
            this.destPageIdx = num;
            this.uri = str;
        }

        public final RectF getBounds() {
            return this.bounds;
        }

        public final Integer getDestPageIdx() {
            return this.destPageIdx;
        }

        public final String getUri() {
            return this.uri;
        }
    }

    /* compiled from: PdfDocument.kt */
    public static final class PageCount {
        private int count;
        private final long pagePtr;

        public static /* synthetic */ PageCount copy$default(PageCount pageCount, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = pageCount.pagePtr;
            }
            if ((i2 & 2) != 0) {
                i = pageCount.count;
            }
            return pageCount.copy(j, i);
        }

        public final long component1() {
            return this.pagePtr;
        }

        public final int component2() {
            return this.count;
        }

        public final PageCount copy(long j, int i) {
            return new PageCount(j, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PageCount)) {
                return false;
            }
            PageCount pageCount = (PageCount) obj;
            return this.pagePtr == pageCount.pagePtr && this.count == pageCount.count;
        }

        public int hashCode() {
            return (Long.hashCode(this.pagePtr) * 31) + Integer.hashCode(this.count);
        }

        public String toString() {
            return "PageCount(pagePtr=" + this.pagePtr + ", count=" + this.count + ')';
        }

        public PageCount(long j, int i) {
            this.pagePtr = j;
            this.count = i;
        }

        public final int getCount() {
            return this.count;
        }

        public final long getPagePtr() {
            return this.pagePtr;
        }

        public final void setCount(int i) {
            this.count = i;
        }
    }
}
