package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.ByteArrayPool;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.common.util.UriUtil;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.CloseableReferenceFactory;
import com.facebook.imagepipeline.decoder.ImageDecoder;
import com.facebook.imagepipeline.decoder.ProgressiveJpegConfig;
import com.facebook.imagepipeline.decoder.ProgressiveJpegParser;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import com.facebook.imagepipeline.transcoder.DownsampleUtil;
import com.facebook.imageutils.BitmapUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DecodeProducer.kt */
public final class DecodeProducer implements Producer {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final ByteArrayPool byteArrayPool;
    private final CloseableReferenceFactory closeableReferenceFactory;
    private final boolean decodeCancellationEnabled;
    private final boolean downsampleEnabled;
    private final boolean downsampleEnabledForNetwork;
    private final Executor executor;
    private final ImageDecoder imageDecoder;
    private final Producer inputProducer;
    private final int maxBitmapSize;
    private final ProgressiveJpegConfig progressiveJpegConfig;
    private final Runnable reclaimMemoryRunnable;
    private final Supplier recoverFromDecoderOOM;

    /* compiled from: DecodeProducer.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: DecodeProducer.kt */
    private abstract class ProgressiveDecoder extends DelegatingConsumer {
        private final String TAG = "ProgressiveDecoder";
        private final ImageDecodeOptions imageDecodeOptions;
        private boolean isFinished;
        /* access modifiers changed from: private */
        public final JobScheduler jobScheduler;
        private int lastScheduledScanNumber;
        /* access modifiers changed from: private */
        public final ProducerContext producerContext;
        private final ProducerListener2 producerListener;
        final /* synthetic */ DecodeProducer this$0;

        /* access modifiers changed from: protected */
        public abstract int getIntermediateImageEndOffset(EncodedImage encodedImage);

        /* access modifiers changed from: protected */
        public abstract QualityInfo getQualityInfo();

        public void onNewResultImpl(EncodedImage encodedImage, int i) {
            if (!FrescoSystrace.isTracing()) {
                boolean isLast = BaseConsumer.isLast(i);
                if (isLast) {
                    if (encodedImage == null) {
                        boolean areEqual = Intrinsics.areEqual(this.producerContext.getExtra("cached_value_found"), Boolean.TRUE);
                        if (!this.producerContext.getImagePipelineConfig().getExperiments().getCancelDecodeOnCacheMiss() || this.producerContext.getLowestPermittedRequestLevel() == ImageRequest.RequestLevel.FULL_FETCH || areEqual) {
                            handleError(new ExceptionWithNoStacktrace("Encoded image is null."));
                            return;
                        }
                    } else if (!encodedImage.isValid()) {
                        handleError(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        return;
                    }
                }
                if (updateDecodeJob(encodedImage, i)) {
                    boolean statusHasFlag = BaseConsumer.statusHasFlag(i, 4);
                    if (isLast || statusHasFlag || this.producerContext.isIntermediateResultExpected()) {
                        this.jobScheduler.scheduleJob();
                        return;
                    }
                    return;
                }
                return;
            }
            FrescoSystrace.beginSection("DecodeProducer#onNewResultImpl");
            try {
                boolean isLast2 = BaseConsumer.isLast(i);
                if (isLast2) {
                    if (encodedImage == null) {
                        boolean areEqual2 = Intrinsics.areEqual(this.producerContext.getExtra("cached_value_found"), Boolean.TRUE);
                        if (!this.producerContext.getImagePipelineConfig().getExperiments().getCancelDecodeOnCacheMiss() || this.producerContext.getLowestPermittedRequestLevel() == ImageRequest.RequestLevel.FULL_FETCH || areEqual2) {
                            handleError(new ExceptionWithNoStacktrace("Encoded image is null."));
                            return;
                        }
                    } else if (!encodedImage.isValid()) {
                        handleError(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        FrescoSystrace.endSection();
                        return;
                    }
                }
                if (!updateDecodeJob(encodedImage, i)) {
                    FrescoSystrace.endSection();
                    return;
                }
                boolean statusHasFlag2 = BaseConsumer.statusHasFlag(i, 4);
                if (isLast2 || statusHasFlag2 || this.producerContext.isIntermediateResultExpected()) {
                    this.jobScheduler.scheduleJob();
                }
                Unit unit = Unit.INSTANCE;
                FrescoSystrace.endSection();
            } finally {
                FrescoSystrace.endSection();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ProgressiveDecoder(DecodeProducer decodeProducer, Consumer consumer, ProducerContext producerContext2, final boolean z, int i) {
            super(consumer);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext2, "producerContext");
            this.this$0 = decodeProducer;
            this.producerContext = producerContext2;
            this.producerListener = producerContext2.getProducerListener();
            ImageDecodeOptions imageDecodeOptions2 = producerContext2.getImageRequest().getImageDecodeOptions();
            Intrinsics.checkNotNullExpressionValue(imageDecodeOptions2, "producerContext.imageRequest.imageDecodeOptions");
            this.imageDecodeOptions = imageDecodeOptions2;
            this.jobScheduler = new JobScheduler(decodeProducer.getExecutor(), new DecodeProducer$ProgressiveDecoder$$ExternalSyntheticLambda0(this, decodeProducer, i), imageDecodeOptions2.minDecodeIntervalMs);
            producerContext2.addCallbacks(new BaseProducerContextCallbacks(this) {
                final /* synthetic */ ProgressiveDecoder this$0;

                {
                    this.this$0 = r1;
                }

                public void onIsIntermediateResultExpectedChanged() {
                    if (this.this$0.producerContext.isIntermediateResultExpected()) {
                        this.this$0.jobScheduler.scheduleJob();
                    }
                }

                public void onCancellationRequested() {
                    if (z) {
                        this.this$0.handleCancellation();
                    }
                }
            });
        }

        /* access modifiers changed from: protected */
        public final int getLastScheduledScanNumber() {
            return this.lastScheduledScanNumber;
        }

        /* access modifiers changed from: protected */
        public final void setLastScheduledScanNumber(int i) {
            this.lastScheduledScanNumber = i;
        }

        private final void maybeIncreaseSampleSize(EncodedImage encodedImage) {
            if (encodedImage.getImageFormat() == DefaultImageFormats.JPEG) {
                encodedImage.setSampleSize(DownsampleUtil.determineSampleSizeJPEG(encodedImage, BitmapUtil.getPixelSizeForBitmapConfig(this.imageDecodeOptions.bitmapConfig), 104857600));
            }
        }

        /* access modifiers changed from: protected */
        public void onProgressUpdateImpl(float f) {
            super.onProgressUpdateImpl(f * 0.99f);
        }

        public void onFailureImpl(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "t");
            handleError(th);
        }

        public void onCancellationImpl() {
            handleCancellation();
        }

        /* access modifiers changed from: protected */
        public boolean updateDecodeJob(EncodedImage encodedImage, int i) {
            return this.jobScheduler.updateJob(encodedImage, i);
        }

        /* JADX WARNING: Removed duplicated region for block: B:33:0x00c0 A[Catch:{ all -> 0x0159 }] */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x00e1  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void doDecode(com.facebook.imagepipeline.image.EncodedImage r20, int r21, int r22) {
            /*
                r19 = this;
                r11 = r19
                r12 = r20
                r0 = r21
                java.lang.String r1 = "quality"
                java.lang.String r13 = "DecodeProducer"
                com.facebook.imageformat.ImageFormat r2 = r20.getImageFormat()
                com.facebook.imageformat.ImageFormat r3 = com.facebook.imageformat.DefaultImageFormats.JPEG
                if (r2 == r3) goto L_0x0019
                boolean r2 = com.facebook.imagepipeline.producers.BaseConsumer.isNotLast(r21)
                if (r2 == 0) goto L_0x0019
                return
            L_0x0019:
                boolean r2 = r11.isFinished
                if (r2 != 0) goto L_0x015e
                boolean r2 = com.facebook.imagepipeline.image.EncodedImage.isValid(r20)
                if (r2 != 0) goto L_0x0025
                goto L_0x015e
            L_0x0025:
                com.facebook.imageformat.ImageFormat r2 = r20.getImageFormat()
                java.lang.String r3 = "unknown"
                if (r2 == 0) goto L_0x0037
                java.lang.String r2 = r2.getName()
                if (r2 != 0) goto L_0x0035
                goto L_0x0037
            L_0x0035:
                r7 = r2
                goto L_0x0038
            L_0x0037:
                r7 = r3
            L_0x0038:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                int r4 = r20.getWidth()
                r2.append(r4)
                r4 = 120(0x78, float:1.68E-43)
                r2.append(r4)
                int r5 = r20.getHeight()
                r2.append(r5)
                java.lang.String r8 = r2.toString()
                int r2 = r20.getSampleSize()
                java.lang.String r10 = java.lang.String.valueOf(r2)
                boolean r6 = com.facebook.imagepipeline.producers.BaseConsumer.isLast(r21)
                if (r6 == 0) goto L_0x006c
                r9 = 8
                boolean r9 = com.facebook.imagepipeline.producers.BaseConsumer.statusHasFlag(r0, r9)
                if (r9 != 0) goto L_0x006c
                r9 = 1
                goto L_0x006d
            L_0x006c:
                r9 = 0
            L_0x006d:
                r14 = 4
                boolean r15 = com.facebook.imagepipeline.producers.BaseConsumer.statusHasFlag(r0, r14)
                com.facebook.imagepipeline.producers.ProducerContext r2 = r11.producerContext
                com.facebook.imagepipeline.request.ImageRequest r2 = r2.getImageRequest()
                com.facebook.imagepipeline.common.ResizeOptions r2 = r2.getResizeOptions()
                if (r2 == 0) goto L_0x0096
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                int r14 = r2.width
                r3.append(r14)
                r3.append(r4)
                int r2 = r2.height
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                r14 = r2
                goto L_0x0097
            L_0x0096:
                r14 = r3
            L_0x0097:
                com.facebook.imagepipeline.producers.JobScheduler r2 = r11.jobScheduler     // Catch:{ all -> 0x0159 }
                long r3 = r2.getQueuedTime()     // Catch:{ all -> 0x0159 }
                com.facebook.imagepipeline.producers.ProducerContext r2 = r11.producerContext     // Catch:{ all -> 0x0159 }
                com.facebook.imagepipeline.request.ImageRequest r2 = r2.getImageRequest()     // Catch:{ all -> 0x0159 }
                android.net.Uri r2 = r2.getSourceUri()     // Catch:{ all -> 0x0159 }
                java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0159 }
                java.lang.String r5 = "producerContext.imageRequest.sourceUri.toString()"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)     // Catch:{ all -> 0x0159 }
                if (r9 != 0) goto L_0x00ba
                if (r15 == 0) goto L_0x00b5
                goto L_0x00ba
            L_0x00b5:
                int r5 = r19.getIntermediateImageEndOffset(r20)     // Catch:{ all -> 0x0159 }
                goto L_0x00be
            L_0x00ba:
                int r5 = r20.getSize()     // Catch:{ all -> 0x0159 }
            L_0x00be:
                if (r9 != 0) goto L_0x00c8
                if (r15 == 0) goto L_0x00c3
                goto L_0x00c8
            L_0x00c3:
                com.facebook.imagepipeline.image.QualityInfo r9 = r19.getQualityInfo()     // Catch:{ all -> 0x0159 }
                goto L_0x00ca
            L_0x00c8:
                com.facebook.imagepipeline.image.QualityInfo r9 = com.facebook.imagepipeline.image.ImmutableQualityInfo.FULL_QUALITY     // Catch:{ all -> 0x0159 }
            L_0x00ca:
                com.facebook.imagepipeline.producers.ProducerListener2 r15 = r11.producerListener     // Catch:{ all -> 0x0159 }
                r18 = r2
                com.facebook.imagepipeline.producers.ProducerContext r2 = r11.producerContext     // Catch:{ all -> 0x0159 }
                r15.onProducerStart(r2, r13)     // Catch:{ all -> 0x0159 }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)     // Catch:{ DecodeException -> 0x0109 }
                com.facebook.imagepipeline.image.CloseableImage r15 = r11.internalDecode(r12, r5, r9)     // Catch:{ DecodeException -> 0x0109 }
                int r1 = r20.getSampleSize()     // Catch:{ Exception -> 0x00ff }
                r2 = 1
                if (r1 == r2) goto L_0x00e3
                r0 = r0 | 16
            L_0x00e3:
                r1 = r19
                r2 = r15
                r5 = r9
                r9 = r14
                java.util.Map r1 = r1.getExtraMap(r2, r3, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0159 }
                com.facebook.imagepipeline.producers.ProducerListener2 r2 = r11.producerListener     // Catch:{ all -> 0x0159 }
                com.facebook.imagepipeline.producers.ProducerContext r3 = r11.producerContext     // Catch:{ all -> 0x0159 }
                r2.onProducerFinishWithSuccess(r3, r13, r1)     // Catch:{ all -> 0x0159 }
                r1 = r22
                r11.setImageExtras(r12, r15, r1)     // Catch:{ all -> 0x0159 }
                r11.handleResult(r15, r0)     // Catch:{ all -> 0x0159 }
                com.facebook.imagepipeline.image.EncodedImage.closeSafely(r20)
                return
            L_0x00ff:
                r0 = move-exception
                r16 = r13
                r2 = r15
                goto L_0x013e
            L_0x0104:
                r0 = move-exception
                r16 = r13
            L_0x0107:
                r2 = 0
                goto L_0x013e
            L_0x0109:
                r0 = move-exception
                com.facebook.imagepipeline.image.EncodedImage r5 = r0.getEncodedImage()     // Catch:{ Exception -> 0x0104 }
                java.lang.String r15 = r11.TAG     // Catch:{ Exception -> 0x0104 }
                java.lang.String r2 = "%s, {uri: %s, firstEncodedBytes: %s, length: %d}"
                r12 = 4
                java.lang.Object[] r12 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x0104 }
                java.lang.String r17 = r0.getMessage()     // Catch:{ Exception -> 0x0104 }
                r16 = 0
                r12[r16] = r17     // Catch:{ Exception -> 0x0104 }
                r16 = 1
                r12[r16] = r18     // Catch:{ Exception -> 0x0104 }
                r16 = r13
                r13 = 10
                java.lang.String r13 = r5.getFirstBytesAsHexString(r13)     // Catch:{ Exception -> 0x013c }
                r17 = 2
                r12[r17] = r13     // Catch:{ Exception -> 0x013c }
                int r5 = r5.getSize()     // Catch:{ Exception -> 0x013c }
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x013c }
                r13 = 3
                r12[r13] = r5     // Catch:{ Exception -> 0x013c }
                com.facebook.common.logging.FLog.w((java.lang.String) r15, (java.lang.String) r2, (java.lang.Object[]) r12)     // Catch:{ Exception -> 0x013c }
                throw r0     // Catch:{ Exception -> 0x013c }
            L_0x013c:
                r0 = move-exception
                goto L_0x0107
            L_0x013e:
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r1)     // Catch:{ all -> 0x0159 }
                r1 = r19
                r5 = r9
                r9 = r14
                java.util.Map r1 = r1.getExtraMap(r2, r3, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0159 }
                com.facebook.imagepipeline.producers.ProducerListener2 r2 = r11.producerListener     // Catch:{ all -> 0x0159 }
                com.facebook.imagepipeline.producers.ProducerContext r3 = r11.producerContext     // Catch:{ all -> 0x0159 }
                r4 = r16
                r2.onProducerFinishWithFailure(r3, r4, r0, r1)     // Catch:{ all -> 0x0159 }
                r11.handleError(r0)     // Catch:{ all -> 0x0159 }
                com.facebook.imagepipeline.image.EncodedImage.closeSafely(r20)
                return
            L_0x0159:
                r0 = move-exception
                com.facebook.imagepipeline.image.EncodedImage.closeSafely(r20)
                throw r0
            L_0x015e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder.doDecode(com.facebook.imagepipeline.image.EncodedImage, int, int):void");
        }

        private final CloseableImage internalDecode(EncodedImage encodedImage, int i, QualityInfo qualityInfo) {
            boolean z;
            if (this.this$0.getReclaimMemoryRunnable() != null) {
                Object obj = this.this$0.getRecoverFromDecoderOOM().get();
                Intrinsics.checkNotNullExpressionValue(obj, "recoverFromDecoderOOM.get()");
                if (((Boolean) obj).booleanValue()) {
                    z = true;
                    return this.this$0.getImageDecoder().decode(encodedImage, i, qualityInfo, this.imageDecodeOptions);
                }
            }
            z = false;
            try {
                return this.this$0.getImageDecoder().decode(encodedImage, i, qualityInfo, this.imageDecodeOptions);
            } catch (OutOfMemoryError e) {
                if (z) {
                    Runnable reclaimMemoryRunnable = this.this$0.getReclaimMemoryRunnable();
                    if (reclaimMemoryRunnable != null) {
                        reclaimMemoryRunnable.run();
                    }
                    System.gc();
                    return this.this$0.getImageDecoder().decode(encodedImage, i, qualityInfo, this.imageDecodeOptions);
                }
                throw e;
            }
        }

        private final void setImageExtras(EncodedImage encodedImage, CloseableImage closeableImage, int i) {
            this.producerContext.putExtra("encoded_width", Integer.valueOf(encodedImage.getWidth()));
            this.producerContext.putExtra("encoded_height", Integer.valueOf(encodedImage.getHeight()));
            this.producerContext.putExtra("encoded_size", Integer.valueOf(encodedImage.getSize()));
            this.producerContext.putExtra("image_color_space", encodedImage.getColorSpace());
            if (closeableImage instanceof CloseableBitmap) {
                this.producerContext.putExtra("bitmap_config", String.valueOf(((CloseableBitmap) closeableImage).getUnderlyingBitmap().getConfig()));
            }
            if (closeableImage != null) {
                closeableImage.putExtras(this.producerContext.getExtras());
            }
            this.producerContext.putExtra("last_scan_num", Integer.valueOf(i));
        }

        private final Map getExtraMap(CloseableImage closeableImage, long j, QualityInfo qualityInfo, boolean z, String str, String str2, String str3, String str4) {
            Map extras;
            Object obj;
            CloseableImage closeableImage2 = closeableImage;
            String str5 = str;
            String str6 = str2;
            String str7 = str3;
            String str8 = str4;
            String str9 = null;
            if (!this.producerListener.requiresExtraMap(this.producerContext, "DecodeProducer")) {
                return null;
            }
            String valueOf = String.valueOf(j);
            String valueOf2 = String.valueOf(qualityInfo.isOfGoodEnoughQuality());
            String valueOf3 = String.valueOf(z);
            if (!(closeableImage2 == null || (extras = closeableImage.getExtras()) == null || (obj = extras.get("non_fatal_decode_error")) == null)) {
                str9 = obj.toString();
            }
            Object obj2 = "non_fatal_decode_error";
            String str10 = str9;
            if (closeableImage2 instanceof CloseableStaticBitmap) {
                Bitmap underlyingBitmap = ((CloseableStaticBitmap) closeableImage2).getUnderlyingBitmap();
                Intrinsics.checkNotNullExpressionValue(underlyingBitmap, "image.underlyingBitmap");
                StringBuilder sb = new StringBuilder();
                sb.append(underlyingBitmap.getWidth());
                sb.append('x');
                sb.append(underlyingBitmap.getHeight());
                String sb2 = sb.toString();
                HashMap hashMap = new HashMap(8);
                hashMap.put("bitmapSize", sb2);
                hashMap.put("queueTime", valueOf);
                hashMap.put("hasGoodQuality", valueOf2);
                hashMap.put("isFinal", valueOf3);
                hashMap.put("encodedImageSize", str6);
                hashMap.put("imageFormat", str5);
                hashMap.put("requestedImageSize", str7);
                hashMap.put("sampleSize", str4);
                hashMap.put("byteCount", underlyingBitmap.getByteCount() + "");
                if (str10 != null) {
                    hashMap.put(obj2, str10);
                }
                return ImmutableMap.copyOf(hashMap);
            }
            String str11 = str8;
            String str12 = str10;
            HashMap hashMap2 = new HashMap(7);
            hashMap2.put("queueTime", valueOf);
            hashMap2.put("hasGoodQuality", valueOf2);
            hashMap2.put("isFinal", valueOf3);
            hashMap2.put("encodedImageSize", str6);
            hashMap2.put("imageFormat", str5);
            hashMap2.put("requestedImageSize", str7);
            hashMap2.put("sampleSize", str11);
            if (str10 != null) {
                hashMap2.put(obj2, str10);
            }
            return ImmutableMap.copyOf(hashMap2);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0021, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void maybeFinish(boolean r2) {
            /*
                r1 = this;
                monitor-enter(r1)
                if (r2 == 0) goto L_0x0020
                boolean r2 = r1.isFinished     // Catch:{ all -> 0x001d }
                if (r2 == 0) goto L_0x0008
                goto L_0x0020
            L_0x0008:
                com.facebook.imagepipeline.producers.Consumer r2 = r1.getConsumer()     // Catch:{ all -> 0x001d }
                r0 = 1065353216(0x3f800000, float:1.0)
                r2.onProgressUpdate(r0)     // Catch:{ all -> 0x001d }
                r2 = 1
                r1.isFinished = r2     // Catch:{ all -> 0x001d }
                kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x001d }
                monitor-exit(r1)
                com.facebook.imagepipeline.producers.JobScheduler r2 = r1.jobScheduler
                r2.clearJob()
                return
            L_0x001d:
                r2 = move-exception
                monitor-exit(r1)
                throw r2
            L_0x0020:
                monitor-exit(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder.maybeFinish(boolean):void");
        }

        private final void handleResult(CloseableImage closeableImage, int i) {
            CloseableReference create = this.this$0.getCloseableReferenceFactory().create(closeableImage);
            try {
                maybeFinish(BaseConsumer.isLast(i));
                getConsumer().onNewResult(create, i);
            } finally {
                CloseableReference.closeSafely(create);
            }
        }

        private final void handleError(Throwable th) {
            maybeFinish(true);
            getConsumer().onFailure(th);
        }

        /* access modifiers changed from: private */
        public final void handleCancellation() {
            maybeFinish(true);
            getConsumer().onCancellation();
        }

        /* access modifiers changed from: private */
        public static final void _init_$lambda$2(ProgressiveDecoder progressiveDecoder, DecodeProducer decodeProducer, int i, EncodedImage encodedImage, int i2) {
            Intrinsics.checkNotNullParameter(progressiveDecoder, "this$0");
            Intrinsics.checkNotNullParameter(decodeProducer, "this$1");
            if (encodedImage != null) {
                ImageRequest imageRequest = progressiveDecoder.producerContext.getImageRequest();
                progressiveDecoder.producerContext.putExtra("image_format", encodedImage.getImageFormat().getName());
                Uri sourceUri = imageRequest.getSourceUri();
                encodedImage.setSource(sourceUri != null ? sourceUri.toString() : null);
                if ((decodeProducer.getDownsampleEnabled() || !BaseConsumer.statusHasFlag(i2, 16)) && (decodeProducer.getDownsampleEnabledForNetwork() || !UriUtil.isNetworkUri(imageRequest.getSourceUri()))) {
                    RotationOptions rotationOptions = imageRequest.getRotationOptions();
                    Intrinsics.checkNotNullExpressionValue(rotationOptions, "request.rotationOptions");
                    encodedImage.setSampleSize(DownsampleUtil.determineSampleSize(rotationOptions, imageRequest.getResizeOptions(), encodedImage, i));
                }
                if (progressiveDecoder.producerContext.getImagePipelineConfig().getExperiments().getDownsampleIfLargeBitmap()) {
                    progressiveDecoder.maybeIncreaseSampleSize(encodedImage);
                }
                progressiveDecoder.doDecode(encodedImage, i2, progressiveDecoder.lastScheduledScanNumber);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: com.facebook.imagepipeline.producers.DecodeProducer$NetworkImagesProgressiveDecoder} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: com.facebook.imagepipeline.producers.DecodeProducer$NetworkImagesProgressiveDecoder} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void produceResults(com.facebook.imagepipeline.producers.Consumer r11, com.facebook.imagepipeline.producers.ProducerContext r12) {
        /*
            r10 = this;
            java.lang.String r1 = "consumer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            boolean r1 = com.facebook.imagepipeline.systrace.FrescoSystrace.isTracing()
            if (r1 != 0) goto L_0x0049
            com.facebook.imagepipeline.request.ImageRequest r1 = r12.getImageRequest()
            android.net.Uri r1 = r1.getSourceUri()
            boolean r1 = com.facebook.common.util.UriUtil.isNetworkUri(r1)
            if (r1 != 0) goto L_0x002c
            com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder r7 = new com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder
            boolean r5 = r10.decodeCancellationEnabled
            int r6 = r10.maxBitmapSize
            r1 = r7
            r2 = r10
            r3 = r11
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0043
        L_0x002c:
            com.facebook.imagepipeline.decoder.ProgressiveJpegParser r5 = new com.facebook.imagepipeline.decoder.ProgressiveJpegParser
            com.facebook.common.memory.ByteArrayPool r1 = r10.byteArrayPool
            r5.<init>(r1)
            com.facebook.imagepipeline.producers.DecodeProducer$NetworkImagesProgressiveDecoder r9 = new com.facebook.imagepipeline.producers.DecodeProducer$NetworkImagesProgressiveDecoder
            com.facebook.imagepipeline.decoder.ProgressiveJpegConfig r6 = r10.progressiveJpegConfig
            boolean r7 = r10.decodeCancellationEnabled
            int r8 = r10.maxBitmapSize
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r7 = r9
        L_0x0043:
            com.facebook.imagepipeline.producers.Producer r1 = r10.inputProducer
            r1.produceResults(r7, r12)
            goto L_0x008b
        L_0x0049:
            java.lang.String r1 = "DecodeProducer#produceResults"
            com.facebook.imagepipeline.systrace.FrescoSystrace.beginSection(r1)
            com.facebook.imagepipeline.request.ImageRequest r1 = r12.getImageRequest()     // Catch:{ all -> 0x008c }
            android.net.Uri r1 = r1.getSourceUri()     // Catch:{ all -> 0x008c }
            boolean r1 = com.facebook.common.util.UriUtil.isNetworkUri(r1)     // Catch:{ all -> 0x008c }
            if (r1 != 0) goto L_0x006a
            com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder r7 = new com.facebook.imagepipeline.producers.DecodeProducer$LocalImagesProgressiveDecoder     // Catch:{ all -> 0x008c }
            boolean r5 = r10.decodeCancellationEnabled     // Catch:{ all -> 0x008c }
            int r6 = r10.maxBitmapSize     // Catch:{ all -> 0x008c }
            r1 = r7
            r2 = r10
            r3 = r11
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x008c }
            goto L_0x0081
        L_0x006a:
            com.facebook.imagepipeline.decoder.ProgressiveJpegParser r5 = new com.facebook.imagepipeline.decoder.ProgressiveJpegParser     // Catch:{ all -> 0x008c }
            com.facebook.common.memory.ByteArrayPool r1 = r10.byteArrayPool     // Catch:{ all -> 0x008c }
            r5.<init>(r1)     // Catch:{ all -> 0x008c }
            com.facebook.imagepipeline.producers.DecodeProducer$NetworkImagesProgressiveDecoder r9 = new com.facebook.imagepipeline.producers.DecodeProducer$NetworkImagesProgressiveDecoder     // Catch:{ all -> 0x008c }
            com.facebook.imagepipeline.decoder.ProgressiveJpegConfig r6 = r10.progressiveJpegConfig     // Catch:{ all -> 0x008c }
            boolean r7 = r10.decodeCancellationEnabled     // Catch:{ all -> 0x008c }
            int r8 = r10.maxBitmapSize     // Catch:{ all -> 0x008c }
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x008c }
            r7 = r9
        L_0x0081:
            com.facebook.imagepipeline.producers.Producer r1 = r10.inputProducer     // Catch:{ all -> 0x008c }
            r1.produceResults(r7, r12)     // Catch:{ all -> 0x008c }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x008c }
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()
        L_0x008b:
            return
        L_0x008c:
            r0 = move-exception
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.DecodeProducer.produceResults(com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ProducerContext):void");
    }

    public DecodeProducer(ByteArrayPool byteArrayPool2, Executor executor2, ImageDecoder imageDecoder2, ProgressiveJpegConfig progressiveJpegConfig2, boolean z, boolean z2, boolean z3, Producer producer, int i, CloseableReferenceFactory closeableReferenceFactory2, Runnable runnable, Supplier supplier) {
        Intrinsics.checkNotNullParameter(byteArrayPool2, "byteArrayPool");
        Intrinsics.checkNotNullParameter(executor2, "executor");
        Intrinsics.checkNotNullParameter(imageDecoder2, "imageDecoder");
        Intrinsics.checkNotNullParameter(progressiveJpegConfig2, "progressiveJpegConfig");
        Intrinsics.checkNotNullParameter(producer, "inputProducer");
        Intrinsics.checkNotNullParameter(closeableReferenceFactory2, "closeableReferenceFactory");
        Intrinsics.checkNotNullParameter(supplier, "recoverFromDecoderOOM");
        this.byteArrayPool = byteArrayPool2;
        this.executor = executor2;
        this.imageDecoder = imageDecoder2;
        this.progressiveJpegConfig = progressiveJpegConfig2;
        this.downsampleEnabled = z;
        this.downsampleEnabledForNetwork = z2;
        this.decodeCancellationEnabled = z3;
        this.inputProducer = producer;
        this.maxBitmapSize = i;
        this.closeableReferenceFactory = closeableReferenceFactory2;
        this.reclaimMemoryRunnable = runnable;
        this.recoverFromDecoderOOM = supplier;
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    public final ImageDecoder getImageDecoder() {
        return this.imageDecoder;
    }

    public final boolean getDownsampleEnabled() {
        return this.downsampleEnabled;
    }

    public final boolean getDownsampleEnabledForNetwork() {
        return this.downsampleEnabledForNetwork;
    }

    public final CloseableReferenceFactory getCloseableReferenceFactory() {
        return this.closeableReferenceFactory;
    }

    public final Runnable getReclaimMemoryRunnable() {
        return this.reclaimMemoryRunnable;
    }

    public final Supplier getRecoverFromDecoderOOM() {
        return this.recoverFromDecoderOOM;
    }

    /* compiled from: DecodeProducer.kt */
    private final class LocalImagesProgressiveDecoder extends ProgressiveDecoder {
        final /* synthetic */ DecodeProducer this$0;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public LocalImagesProgressiveDecoder(DecodeProducer decodeProducer, Consumer consumer, ProducerContext producerContext, boolean z, int i) {
            super(decodeProducer, consumer, producerContext, z, i);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            this.this$0 = decodeProducer;
        }

        /* access modifiers changed from: protected */
        public synchronized boolean updateDecodeJob(EncodedImage encodedImage, int i) {
            boolean z;
            if (BaseConsumer.isNotLast(i)) {
                z = false;
            } else {
                z = super.updateDecodeJob(encodedImage, i);
            }
            return z;
        }

        /* access modifiers changed from: protected */
        public int getIntermediateImageEndOffset(EncodedImage encodedImage) {
            Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
            return encodedImage.getSize();
        }

        /* access modifiers changed from: protected */
        public QualityInfo getQualityInfo() {
            QualityInfo of = ImmutableQualityInfo.of(0, false, false);
            Intrinsics.checkNotNullExpressionValue(of, "of(0, false, false)");
            return of;
        }
    }

    /* compiled from: DecodeProducer.kt */
    private final class NetworkImagesProgressiveDecoder extends ProgressiveDecoder {
        private final ProgressiveJpegConfig progressiveJpegConfig;
        private final ProgressiveJpegParser progressiveJpegParser;
        final /* synthetic */ DecodeProducer this$0;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public NetworkImagesProgressiveDecoder(DecodeProducer decodeProducer, Consumer consumer, ProducerContext producerContext, ProgressiveJpegParser progressiveJpegParser2, ProgressiveJpegConfig progressiveJpegConfig2, boolean z, int i) {
            super(decodeProducer, consumer, producerContext, z, i);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            Intrinsics.checkNotNullParameter(progressiveJpegParser2, "progressiveJpegParser");
            Intrinsics.checkNotNullParameter(progressiveJpegConfig2, "progressiveJpegConfig");
            this.this$0 = decodeProducer;
            this.progressiveJpegParser = progressiveJpegParser2;
            this.progressiveJpegConfig = progressiveJpegConfig2;
            setLastScheduledScanNumber(0);
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x005f, code lost:
            return r1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public synchronized boolean updateDecodeJob(com.facebook.imagepipeline.image.EncodedImage r4, int r5) {
            /*
                r3 = this;
                monitor-enter(r3)
                r0 = 0
                if (r4 != 0) goto L_0x0006
                monitor-exit(r3)
                return r0
            L_0x0006:
                boolean r1 = super.updateDecodeJob(r4, r5)     // Catch:{ all -> 0x0060 }
                boolean r2 = com.facebook.imagepipeline.producers.BaseConsumer.isNotLast(r5)     // Catch:{ all -> 0x0060 }
                if (r2 != 0) goto L_0x0018
                r2 = 8
                boolean r2 = com.facebook.imagepipeline.producers.BaseConsumer.statusHasFlag(r5, r2)     // Catch:{ all -> 0x0060 }
                if (r2 == 0) goto L_0x005e
            L_0x0018:
                r2 = 4
                boolean r5 = com.facebook.imagepipeline.producers.BaseConsumer.statusHasFlag(r5, r2)     // Catch:{ all -> 0x0060 }
                if (r5 != 0) goto L_0x005e
                boolean r5 = com.facebook.imagepipeline.image.EncodedImage.isValid(r4)     // Catch:{ all -> 0x0060 }
                if (r5 == 0) goto L_0x005e
                com.facebook.imageformat.ImageFormat r5 = r4.getImageFormat()     // Catch:{ all -> 0x0060 }
                com.facebook.imageformat.ImageFormat r2 = com.facebook.imageformat.DefaultImageFormats.JPEG     // Catch:{ all -> 0x0060 }
                if (r5 != r2) goto L_0x005e
                com.facebook.imagepipeline.decoder.ProgressiveJpegParser r5 = r3.progressiveJpegParser     // Catch:{ all -> 0x0060 }
                boolean r4 = r5.parseMoreData(r4)     // Catch:{ all -> 0x0060 }
                if (r4 != 0) goto L_0x0037
                monitor-exit(r3)
                return r0
            L_0x0037:
                com.facebook.imagepipeline.decoder.ProgressiveJpegParser r4 = r3.progressiveJpegParser     // Catch:{ all -> 0x0060 }
                int r4 = r4.getBestScanNumber()     // Catch:{ all -> 0x0060 }
                int r5 = r3.getLastScheduledScanNumber()     // Catch:{ all -> 0x0060 }
                if (r4 > r5) goto L_0x0045
                monitor-exit(r3)
                return r0
            L_0x0045:
                com.facebook.imagepipeline.decoder.ProgressiveJpegConfig r5 = r3.progressiveJpegConfig     // Catch:{ all -> 0x0060 }
                int r2 = r3.getLastScheduledScanNumber()     // Catch:{ all -> 0x0060 }
                int r5 = r5.getNextScanNumberToDecode(r2)     // Catch:{ all -> 0x0060 }
                if (r4 >= r5) goto L_0x005b
                com.facebook.imagepipeline.decoder.ProgressiveJpegParser r5 = r3.progressiveJpegParser     // Catch:{ all -> 0x0060 }
                boolean r5 = r5.isEndMarkerRead()     // Catch:{ all -> 0x0060 }
                if (r5 != 0) goto L_0x005b
                monitor-exit(r3)
                return r0
            L_0x005b:
                r3.setLastScheduledScanNumber(r4)     // Catch:{ all -> 0x0060 }
            L_0x005e:
                monitor-exit(r3)
                return r1
            L_0x0060:
                r4 = move-exception
                monitor-exit(r3)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.DecodeProducer.NetworkImagesProgressiveDecoder.updateDecodeJob(com.facebook.imagepipeline.image.EncodedImage, int):boolean");
        }

        /* access modifiers changed from: protected */
        public int getIntermediateImageEndOffset(EncodedImage encodedImage) {
            Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
            return this.progressiveJpegParser.getBestScanEndOffset();
        }

        /* access modifiers changed from: protected */
        public QualityInfo getQualityInfo() {
            QualityInfo qualityInfo = this.progressiveJpegConfig.getQualityInfo(this.progressiveJpegParser.getBestScanNumber());
            Intrinsics.checkNotNullExpressionValue(qualityInfo, "progressiveJpegConfig.ge…pegParser.bestScanNumber)");
            return qualityInfo;
        }
    }
}
