package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import androidx.core.util.Pools$Pool;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.common.streams.LimitedInputStream;
import com.facebook.common.streams.TailAppendingInputStream;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.memory.BitmapPool;
import com.facebook.imagepipeline.memory.DummyBitmapPool;
import java.io.IOException;
import java.io.InputStream;

public abstract class DefaultDecoder implements PlatformDecoder {
    private static final byte[] EOI_TAIL = {-1, -39};
    private static final Class TAG = DefaultDecoder.class;
    private boolean mAvoidPoolGet;
    private boolean mAvoidPoolRelease;
    private final BitmapPool mBitmapPool;
    final Pools$Pool mDecodeBuffers;
    private final PreverificationHelper mPreverificationHelper;

    private static final class NoOpResourceReleaser implements ResourceReleaser {
        /* access modifiers changed from: private */
        public static final NoOpResourceReleaser INSTANCE = new NoOpResourceReleaser();

        private NoOpResourceReleaser() {
        }

        public void release(Bitmap bitmap) {
        }
    }

    public abstract int getBitmapSize(int i, int i2, BitmapFactory.Options options);

    public DefaultDecoder(BitmapPool bitmapPool, Pools$Pool pools$Pool, PlatformDecoderOptions platformDecoderOptions) {
        this.mPreverificationHelper = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
        this.mBitmapPool = bitmapPool;
        if (bitmapPool instanceof DummyBitmapPool) {
            this.mAvoidPoolGet = platformDecoderOptions.getAvoidPoolGet();
            this.mAvoidPoolRelease = platformDecoderOptions.getAvoidPoolRelease();
        }
        this.mDecodeBuffers = pools$Pool;
    }

    public CloseableReference decodeFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options decodeOptionsForStream = getDecodeOptionsForStream(encodedImage, config, this.mAvoidPoolGet);
        boolean z = decodeOptionsForStream.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return decodeFromStream((InputStream) Preconditions.checkNotNull(encodedImage.getInputStream()), decodeOptionsForStream, rect, colorSpace);
        } catch (RuntimeException e) {
            if (z) {
                return decodeFromEncodedImageWithColorSpace(encodedImage, Bitmap.Config.ARGB_8888, rect, colorSpace);
            }
            throw e;
        }
    }

    public CloseableReference decodeJPEGFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config config, Rect rect, int i, ColorSpace colorSpace) {
        boolean isCompleteAt = encodedImage.isCompleteAt(i);
        BitmapFactory.Options decodeOptionsForStream = getDecodeOptionsForStream(encodedImage, config, this.mAvoidPoolGet);
        TailAppendingInputStream inputStream = encodedImage.getInputStream();
        Preconditions.checkNotNull(inputStream);
        if (encodedImage.getSize() > i) {
            inputStream = new LimitedInputStream(inputStream, i);
        }
        if (!isCompleteAt) {
            inputStream = new TailAppendingInputStream(inputStream, EOI_TAIL);
        }
        boolean z = decodeOptionsForStream.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            CloseableReference decodeFromStream = decodeFromStream(inputStream, decodeOptionsForStream, rect, colorSpace);
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return decodeFromStream;
        } catch (RuntimeException e2) {
            if (z) {
                CloseableReference decodeJPEGFromEncodedImageWithColorSpace = decodeJPEGFromEncodedImageWithColorSpace(encodedImage, Bitmap.Config.ARGB_8888, rect, i, colorSpace);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return decodeJPEGFromEncodedImageWithColorSpace;
            }
            throw e2;
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        com.facebook.common.logging.FLog.e(TAG, "Could not decode region %s, decoding full bitmap instead.", r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ae, code lost:
        if (r0 != null) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        r0.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00b4, code lost:
        r10 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00b5, code lost:
        r7 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00b8, code lost:
        r7.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001f, code lost:
        r6 = r8.mPreverificationHelper;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00a3 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:95:0x011b */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0094 A[SYNTHETIC, Splitter:B:42:0x0094] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x009c A[SYNTHETIC, Splitter:B:46:0x009c] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00b8 A[Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2, all -> 0x00f0, IOException -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00bf A[Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2, all -> 0x00f0, IOException -> 0x011b }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00ca A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00e9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.facebook.common.references.CloseableReference decodeFromStream(java.io.InputStream r9, android.graphics.BitmapFactory.Options r10, android.graphics.Rect r11, android.graphics.ColorSpace r12) {
        /*
            r8 = this;
            com.facebook.common.internal.Preconditions.checkNotNull(r9)
            int r0 = r10.outWidth
            int r1 = r10.outHeight
            if (r11 == 0) goto L_0x0017
            int r0 = r11.width()
            int r1 = r10.inSampleSize
            int r0 = r0 / r1
            int r1 = r11.height()
            int r2 = r10.inSampleSize
            int r1 = r1 / r2
        L_0x0017:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 1
            r4 = 26
            r5 = 0
            if (r2 < r4) goto L_0x002d
            com.facebook.imagepipeline.platform.PreverificationHelper r6 = r8.mPreverificationHelper
            if (r6 == 0) goto L_0x002d
            android.graphics.Bitmap$Config r7 = r10.inPreferredConfig
            boolean r6 = r6.shouldUseHardwareBitmapConfig(r7)
            if (r6 == 0) goto L_0x002d
            r6 = r3
            goto L_0x002e
        L_0x002d:
            r6 = r5
        L_0x002e:
            r7 = 0
            if (r11 != 0) goto L_0x0036
            if (r6 == 0) goto L_0x0036
            r10.inMutable = r5
            goto L_0x0059
        L_0x0036:
            if (r11 == 0) goto L_0x003e
            if (r6 == 0) goto L_0x003e
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            r10.inPreferredConfig = r5
        L_0x003e:
            boolean r5 = r8.mAvoidPoolGet
            if (r5 != 0) goto L_0x0059
            int r5 = r8.getBitmapSize(r0, r1, r10)
            com.facebook.imagepipeline.memory.BitmapPool r6 = r8.mBitmapPool
            java.lang.Object r5 = r6.get(r5)
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            if (r5 == 0) goto L_0x0051
            goto L_0x005a
        L_0x0051:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r10 = "BitmapPool.get returned null"
            r9.<init>(r10)
            throw r9
        L_0x0059:
            r5 = r7
        L_0x005a:
            r10.inBitmap = r5
            if (r2 < r4) goto L_0x006b
            if (r12 != 0) goto L_0x0068
            android.graphics.ColorSpace$Named r12 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r12 = android.graphics.ColorSpace.get(r12)
        L_0x0068:
            r10.inPreferredColorSpace = r12
        L_0x006b:
            androidx.core.util.Pools$Pool r12 = r8.mDecodeBuffers
            java.lang.Object r12 = r12.acquire()
            java.nio.ByteBuffer r12 = (java.nio.ByteBuffer) r12
            if (r12 != 0) goto L_0x007d
            int r12 = com.facebook.common.memory.DecodeBufferHelper.getRecommendedDecodeBufferSize()
            java.nio.ByteBuffer r12 = java.nio.ByteBuffer.allocate(r12)
        L_0x007d:
            byte[] r2 = r12.array()     // Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2 }
            r10.inTempStorage = r2     // Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2 }
            if (r11 == 0) goto L_0x00bc
            if (r5 == 0) goto L_0x00bc
            android.graphics.Bitmap$Config r2 = r10.inPreferredConfig     // Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2 }
            if (r2 == 0) goto L_0x00bc
            r5.reconfigure(r0, r1, r2)     // Catch:{ IOException -> 0x00a2, all -> 0x00a0 }
            android.graphics.BitmapRegionDecoder r0 = android.graphics.BitmapRegionDecoder.newInstance(r9, r3)     // Catch:{ IOException -> 0x00a2, all -> 0x00a0 }
            if (r0 == 0) goto L_0x0099
            android.graphics.Bitmap r11 = r0.decodeRegion(r11, r10)     // Catch:{ IOException -> 0x00a3 }
            goto L_0x009a
        L_0x0099:
            r11 = r7
        L_0x009a:
            if (r0 == 0) goto L_0x00bd
            r0.recycle()     // Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2 }
            goto L_0x00bd
        L_0x00a0:
            r10 = move-exception
            goto L_0x00b6
        L_0x00a2:
            r0 = r7
        L_0x00a3:
            java.lang.Class r1 = TAG     // Catch:{ all -> 0x00b4 }
            java.lang.String r2 = "Could not decode region %s, decoding full bitmap instead."
            java.lang.Object[] r11 = new java.lang.Object[]{r11}     // Catch:{ all -> 0x00b4 }
            com.facebook.common.logging.FLog.e((java.lang.Class) r1, (java.lang.String) r2, (java.lang.Object[]) r11)     // Catch:{ all -> 0x00b4 }
            if (r0 == 0) goto L_0x00bc
            r0.recycle()     // Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2 }
            goto L_0x00bc
        L_0x00b4:
            r10 = move-exception
            r7 = r0
        L_0x00b6:
            if (r7 == 0) goto L_0x00bb
            r7.recycle()     // Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2 }
        L_0x00bb:
            throw r10     // Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2 }
        L_0x00bc:
            r11 = r7
        L_0x00bd:
            if (r11 != 0) goto L_0x00c3
            android.graphics.Bitmap r11 = android.graphics.BitmapFactory.decodeStream(r9, r7, r10)     // Catch:{ IllegalArgumentException -> 0x00fb, RuntimeException -> 0x00f2 }
        L_0x00c3:
            androidx.core.util.Pools$Pool r9 = r8.mDecodeBuffers
            r9.release(r12)
            if (r5 == 0) goto L_0x00dc
            if (r5 == r11) goto L_0x00dc
            com.facebook.imagepipeline.memory.BitmapPool r9 = r8.mBitmapPool
            r9.release(r5)
            if (r11 == 0) goto L_0x00d6
            r11.recycle()
        L_0x00d6:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>()
            throw r9
        L_0x00dc:
            boolean r9 = r8.mAvoidPoolRelease
            if (r9 == 0) goto L_0x00e9
            com.facebook.imagepipeline.platform.DefaultDecoder$NoOpResourceReleaser r9 = com.facebook.imagepipeline.platform.DefaultDecoder.NoOpResourceReleaser.INSTANCE
            com.facebook.common.references.CloseableReference r9 = com.facebook.common.references.CloseableReference.of((java.lang.Object) r11, (com.facebook.common.references.ResourceReleaser) r9)
            return r9
        L_0x00e9:
            com.facebook.imagepipeline.memory.BitmapPool r9 = r8.mBitmapPool
            com.facebook.common.references.CloseableReference r9 = com.facebook.common.references.CloseableReference.of((java.lang.Object) r11, (com.facebook.common.references.ResourceReleaser) r9)
            return r9
        L_0x00f0:
            r9 = move-exception
            goto L_0x011c
        L_0x00f2:
            r9 = move-exception
            if (r5 == 0) goto L_0x00fa
            com.facebook.imagepipeline.memory.BitmapPool r10 = r8.mBitmapPool     // Catch:{ all -> 0x00f0 }
            r10.release(r5)     // Catch:{ all -> 0x00f0 }
        L_0x00fa:
            throw r9     // Catch:{ all -> 0x00f0 }
        L_0x00fb:
            r10 = move-exception
            if (r5 == 0) goto L_0x0103
            com.facebook.imagepipeline.memory.BitmapPool r11 = r8.mBitmapPool     // Catch:{ all -> 0x00f0 }
            r11.release(r5)     // Catch:{ all -> 0x00f0 }
        L_0x0103:
            r9.reset()     // Catch:{ IOException -> 0x011b }
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeStream(r9)     // Catch:{ IOException -> 0x011b }
            if (r9 == 0) goto L_0x011a
            com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser r11 = com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser.getInstance()     // Catch:{ IOException -> 0x011b }
            com.facebook.common.references.CloseableReference r9 = com.facebook.common.references.CloseableReference.of((java.lang.Object) r9, (com.facebook.common.references.ResourceReleaser) r11)     // Catch:{ IOException -> 0x011b }
            androidx.core.util.Pools$Pool r10 = r8.mDecodeBuffers
            r10.release(r12)
            return r9
        L_0x011a:
            throw r10     // Catch:{ IOException -> 0x011b }
        L_0x011b:
            throw r10     // Catch:{ all -> 0x00f0 }
        L_0x011c:
            androidx.core.util.Pools$Pool r10 = r8.mDecodeBuffers
            r10.release(r12)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.platform.DefaultDecoder.decodeFromStream(java.io.InputStream, android.graphics.BitmapFactory$Options, android.graphics.Rect, android.graphics.ColorSpace):com.facebook.common.references.CloseableReference");
    }

    private static BitmapFactory.Options getDecodeOptionsForStream(EncodedImage encodedImage, Bitmap.Config config, boolean z) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = encodedImage.getSampleSize();
        options.inJustDecodeBounds = true;
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inMutable = true;
        if (!z) {
            BitmapFactory.decodeStream(encodedImage.getInputStream(), (Rect) null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        options.inJustDecodeBounds = false;
        return options;
    }
}
