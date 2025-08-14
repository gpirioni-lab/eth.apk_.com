package com.facebook.imagepipeline.core;

import android.content.ContentResolver;
import android.net.Uri;
import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.media.MediaUtils;
import com.facebook.common.webp.WebpSupportStatus;
import com.facebook.imagepipeline.producers.AddImageTransformMetaDataProducer;
import com.facebook.imagepipeline.producers.BitmapMemoryCacheGetProducer;
import com.facebook.imagepipeline.producers.BitmapMemoryCacheKeyMultiplexProducer;
import com.facebook.imagepipeline.producers.BitmapMemoryCacheProducer;
import com.facebook.imagepipeline.producers.BitmapProbeProducer;
import com.facebook.imagepipeline.producers.BranchOnSeparateImagesProducer;
import com.facebook.imagepipeline.producers.DecodeProducer;
import com.facebook.imagepipeline.producers.DelayProducer;
import com.facebook.imagepipeline.producers.DiskCacheReadProducer;
import com.facebook.imagepipeline.producers.DiskCacheWriteProducer;
import com.facebook.imagepipeline.producers.EncodedCacheKeyMultiplexProducer;
import com.facebook.imagepipeline.producers.EncodedProbeProducer;
import com.facebook.imagepipeline.producers.LocalExifThumbnailProducer;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.PartialDiskCacheProducer;
import com.facebook.imagepipeline.producers.PostprocessorProducer;
import com.facebook.imagepipeline.producers.Producer;
import com.facebook.imagepipeline.producers.ResizeAndRotateProducer;
import com.facebook.imagepipeline.producers.ThreadHandoffProducerQueue;
import com.facebook.imagepipeline.producers.ThrottlingProducer;
import com.facebook.imagepipeline.producers.ThumbnailBranchProducer;
import com.facebook.imagepipeline.producers.ThumbnailProducer;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import com.facebook.imagepipeline.transcoder.ImageTranscoderFactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProducerSequenceFactory.kt */
public final class ProducerSequenceFactory {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final boolean allowDelay;
    private final Lazy backgroundLocalContentUriFetchToEncodeMemorySequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$backgroundLocalContentUriFetchToEncodeMemorySequence$2(this));
    private final Lazy backgroundLocalFileFetchToEncodeMemorySequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$backgroundLocalFileFetchToEncodeMemorySequence$2(this));
    private final Lazy backgroundNetworkFetchToEncodedMemorySequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$backgroundNetworkFetchToEncodedMemorySequence$2(this));
    private Map bitmapPrepareSequences = new LinkedHashMap();
    private Map closeableImagePrefetchSequences = new LinkedHashMap();
    private final Lazy commonNetworkFetchToEncodedMemorySequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$commonNetworkFetchToEncodedMemorySequence$2(this));
    private final ContentResolver contentResolver;
    private final Set customProducerSequenceFactories;
    private final Lazy dataFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$dataFetchSequence$2(this));
    private final boolean diskCacheEnabled;
    private final boolean downSampleEnabled;
    /* access modifiers changed from: private */
    public final ImageTranscoderFactory imageTranscoderFactory;
    private final boolean isDiskCacheProbingEnabled;
    private final boolean isEncodedMemoryCacheProbingEnabled;
    private final Lazy localAssetFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localAssetFetchSequence$2(this));
    private final Lazy localContentUriFetchEncodedImageProducerSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localContentUriFetchEncodedImageProducerSequence$2(this));
    private final Lazy localContentUriFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localContentUriFetchSequence$2(this));
    private final Lazy localContentUriThumbnailFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localContentUriThumbnailFetchSequence$2(this));
    private final Lazy localFileFetchEncodedImageProducerSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localFileFetchEncodedImageProducerSequence$2(this));
    private final Lazy localFileFetchToEncodedMemoryPrefetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localFileFetchToEncodedMemoryPrefetchSequence$2(this));
    private final Lazy localImageFileFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localImageFileFetchSequence$2(this));
    private final Lazy localResourceFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localResourceFetchSequence$2(this));
    private final Lazy localVideoFileFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$localVideoFileFetchSequence$2(this));
    private final Lazy networkFetchEncodedImageProducerSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$networkFetchEncodedImageProducerSequence$2(this));
    private final Lazy networkFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$networkFetchSequence$2(this));
    private final Lazy networkFetchToEncodedMemoryPrefetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$networkFetchToEncodedMemoryPrefetchSequence$2(this));
    /* access modifiers changed from: private */
    public final NetworkFetcher networkFetcher;
    private final boolean partialImageCachingEnabled;
    private Map postprocessorSequences = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final ProducerFactory producerFactory;
    private final Lazy qualifiedResourceFetchSequence$delegate = LazyKt__LazyJVMKt.lazy(new ProducerSequenceFactory$qualifiedResourceFetchSequence$2(this));
    private final boolean resizeAndRotateEnabledForNetwork;
    /* access modifiers changed from: private */
    public final ThreadHandoffProducerQueue threadHandoffProducerQueue;
    private final boolean useBitmapPrepareToDraw;
    /* access modifiers changed from: private */
    public final boolean webpSupportEnabled;

    public ProducerSequenceFactory(ContentResolver contentResolver2, ProducerFactory producerFactory2, NetworkFetcher networkFetcher2, boolean z, boolean z2, ThreadHandoffProducerQueue threadHandoffProducerQueue2, boolean z3, boolean z4, boolean z5, boolean z6, ImageTranscoderFactory imageTranscoderFactory2, boolean z7, boolean z8, boolean z9, Set set) {
        ImageTranscoderFactory imageTranscoderFactory3 = imageTranscoderFactory2;
        Intrinsics.checkNotNullParameter(contentResolver2, "contentResolver");
        Intrinsics.checkNotNullParameter(producerFactory2, "producerFactory");
        Intrinsics.checkNotNullParameter(networkFetcher2, "networkFetcher");
        Intrinsics.checkNotNullParameter(threadHandoffProducerQueue2, "threadHandoffProducerQueue");
        Intrinsics.checkNotNullParameter(imageTranscoderFactory3, "imageTranscoderFactory");
        this.contentResolver = contentResolver2;
        this.producerFactory = producerFactory2;
        this.networkFetcher = networkFetcher2;
        this.resizeAndRotateEnabledForNetwork = z;
        this.webpSupportEnabled = z2;
        this.threadHandoffProducerQueue = threadHandoffProducerQueue2;
        this.downSampleEnabled = z3;
        this.useBitmapPrepareToDraw = z4;
        this.partialImageCachingEnabled = z5;
        this.diskCacheEnabled = z6;
        this.imageTranscoderFactory = imageTranscoderFactory3;
        this.isEncodedMemoryCacheProbingEnabled = z7;
        this.isDiskCacheProbingEnabled = z8;
        this.allowDelay = z9;
        this.customProducerSequenceFactories = set;
    }

    private final Producer getBasicDecodedImageSequence(ImageRequest imageRequest) {
        Producer producer;
        if (!FrescoSystrace.isTracing()) {
            Uri sourceUri = imageRequest.getSourceUri();
            Intrinsics.checkNotNullExpressionValue(sourceUri, "imageRequest.sourceUri");
            if (sourceUri != null) {
                int sourceUriType = imageRequest.getSourceUriType();
                if (sourceUriType == 0) {
                    return getNetworkFetchSequence();
                }
                switch (sourceUriType) {
                    case 2:
                        return getLocalVideoFileFetchSequence();
                    case 3:
                        return getLocalImageFileFetchSequence();
                    case 4:
                        if (imageRequest.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                            return getLocalContentUriThumbnailFetchSequence();
                        }
                        if (MediaUtils.isVideo(this.contentResolver.getType(sourceUri))) {
                            return getLocalVideoFileFetchSequence();
                        }
                        return getLocalContentUriFetchSequence();
                    case 5:
                        return getLocalAssetFetchSequence();
                    case 6:
                        return getLocalResourceFetchSequence();
                    case 7:
                        return getDataFetchSequence();
                    case 8:
                        return getQualifiedResourceFetchSequence();
                    default:
                        Set set = this.customProducerSequenceFactories;
                        if (set != null) {
                            Iterator it = set.iterator();
                            if (it.hasNext()) {
                                MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
                                throw null;
                            }
                        }
                        throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + Companion.getShortenedUriString(sourceUri));
                }
            } else {
                throw new IllegalStateException("Uri is null.".toString());
            }
        } else {
            FrescoSystrace.beginSection("ProducerSequenceFactory#getBasicDecodedImageSequence");
            try {
                Uri sourceUri2 = imageRequest.getSourceUri();
                Intrinsics.checkNotNullExpressionValue(sourceUri2, "imageRequest.sourceUri");
                if (sourceUri2 != null) {
                    int sourceUriType2 = imageRequest.getSourceUriType();
                    if (sourceUriType2 != 0) {
                        switch (sourceUriType2) {
                            case 2:
                                producer = getLocalVideoFileFetchSequence();
                                break;
                            case 3:
                                producer = getLocalImageFileFetchSequence();
                                break;
                            case 4:
                                if (!imageRequest.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                                    if (!MediaUtils.isVideo(this.contentResolver.getType(sourceUri2))) {
                                        producer = getLocalContentUriFetchSequence();
                                        break;
                                    } else {
                                        Producer localVideoFileFetchSequence = getLocalVideoFileFetchSequence();
                                        FrescoSystrace.endSection();
                                        return localVideoFileFetchSequence;
                                    }
                                } else {
                                    Producer localContentUriThumbnailFetchSequence = getLocalContentUriThumbnailFetchSequence();
                                    FrescoSystrace.endSection();
                                    return localContentUriThumbnailFetchSequence;
                                }
                            case 5:
                                producer = getLocalAssetFetchSequence();
                                break;
                            case 6:
                                producer = getLocalResourceFetchSequence();
                                break;
                            case 7:
                                producer = getDataFetchSequence();
                                break;
                            case 8:
                                producer = getQualifiedResourceFetchSequence();
                                break;
                            default:
                                Set set2 = this.customProducerSequenceFactories;
                                if (set2 != null) {
                                    Iterator it2 = set2.iterator();
                                    if (it2.hasNext()) {
                                        MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(it2.next());
                                        throw null;
                                    }
                                }
                                throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + Companion.getShortenedUriString(sourceUri2));
                        }
                    } else {
                        producer = getNetworkFetchSequence();
                    }
                    return producer;
                }
                throw new IllegalStateException("Uri is null.".toString());
            } finally {
                FrescoSystrace.endSection();
            }
        }
    }

    private final Producer newDiskCacheSequence(Producer producer) {
        DiskCacheWriteProducer diskCacheWriteProducer;
        DiskCacheWriteProducer diskCacheWriteProducer2;
        if (!FrescoSystrace.isTracing()) {
            if (this.partialImageCachingEnabled) {
                PartialDiskCacheProducer newPartialDiskCacheProducer = this.producerFactory.newPartialDiskCacheProducer(producer);
                Intrinsics.checkNotNullExpressionValue(newPartialDiskCacheProducer, "producerFactory.newParti…heProducer(inputProducer)");
                diskCacheWriteProducer2 = this.producerFactory.newDiskCacheWriteProducer(newPartialDiskCacheProducer);
            } else {
                diskCacheWriteProducer2 = this.producerFactory.newDiskCacheWriteProducer(producer);
            }
            Intrinsics.checkNotNullExpressionValue(diskCacheWriteProducer2, "if (partialImageCachingE…utProducer)\n            }");
            DiskCacheReadProducer newDiskCacheReadProducer = this.producerFactory.newDiskCacheReadProducer(diskCacheWriteProducer2);
            Intrinsics.checkNotNullExpressionValue(newDiskCacheReadProducer, "producerFactory.newDiskC…ducer(cacheWriteProducer)");
            return newDiskCacheReadProducer;
        }
        FrescoSystrace.beginSection("ProducerSequenceFactory#newDiskCacheSequence");
        try {
            if (this.partialImageCachingEnabled) {
                PartialDiskCacheProducer newPartialDiskCacheProducer2 = this.producerFactory.newPartialDiskCacheProducer(producer);
                Intrinsics.checkNotNullExpressionValue(newPartialDiskCacheProducer2, "producerFactory.newParti…heProducer(inputProducer)");
                diskCacheWriteProducer = this.producerFactory.newDiskCacheWriteProducer(newPartialDiskCacheProducer2);
            } else {
                diskCacheWriteProducer = this.producerFactory.newDiskCacheWriteProducer(producer);
            }
            Intrinsics.checkNotNullExpressionValue(diskCacheWriteProducer, "if (partialImageCachingE…utProducer)\n            }");
            DiskCacheReadProducer newDiskCacheReadProducer2 = this.producerFactory.newDiskCacheReadProducer(diskCacheWriteProducer);
            Intrinsics.checkNotNullExpressionValue(newDiskCacheReadProducer2, "producerFactory.newDiskC…ducer(cacheWriteProducer)");
            return newDiskCacheReadProducer2;
        } finally {
            FrescoSystrace.endSection();
        }
    }

    public final Producer getDecodedImageProducerSequence(ImageRequest imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (!FrescoSystrace.isTracing()) {
            Producer basicDecodedImageSequence = getBasicDecodedImageSequence(imageRequest);
            if (imageRequest.getPostprocessor() != null) {
                basicDecodedImageSequence = getPostprocessorSequence(basicDecodedImageSequence);
            }
            if (this.useBitmapPrepareToDraw) {
                basicDecodedImageSequence = getBitmapPrepareSequence(basicDecodedImageSequence);
            }
            if (!this.allowDelay || imageRequest.getDelayMs() <= 0) {
                return basicDecodedImageSequence;
            }
            return getDelaySequence(basicDecodedImageSequence);
        }
        FrescoSystrace.beginSection("ProducerSequenceFactory#getDecodedImageProducerSequence");
        try {
            Producer basicDecodedImageSequence2 = getBasicDecodedImageSequence(imageRequest);
            if (imageRequest.getPostprocessor() != null) {
                basicDecodedImageSequence2 = getPostprocessorSequence(basicDecodedImageSequence2);
            }
            if (this.useBitmapPrepareToDraw) {
                basicDecodedImageSequence2 = getBitmapPrepareSequence(basicDecodedImageSequence2);
            }
            if (this.allowDelay && imageRequest.getDelayMs() > 0) {
                basicDecodedImageSequence2 = getDelaySequence(basicDecodedImageSequence2);
            }
            return basicDecodedImageSequence2;
        } finally {
            FrescoSystrace.endSection();
        }
    }

    public final Producer newBitmapCacheGetToDecodeSequence(Producer producer) {
        Intrinsics.checkNotNullParameter(producer, "inputProducer");
        if (!FrescoSystrace.isTracing()) {
            DecodeProducer newDecodeProducer = this.producerFactory.newDecodeProducer(producer);
            Intrinsics.checkNotNullExpressionValue(newDecodeProducer, "producerFactory.newDecodeProducer(inputProducer)");
            return newBitmapCacheGetToBitmapCacheSequence(newDecodeProducer);
        }
        FrescoSystrace.beginSection("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        try {
            DecodeProducer newDecodeProducer2 = this.producerFactory.newDecodeProducer(producer);
            Intrinsics.checkNotNullExpressionValue(newDecodeProducer2, "producerFactory.newDecodeProducer(inputProducer)");
            return newBitmapCacheGetToBitmapCacheSequence(newDecodeProducer2);
        } finally {
            FrescoSystrace.endSection();
        }
    }

    public final synchronized Producer newCommonNetworkFetchToEncodedMemorySequence(NetworkFetcher networkFetcher2) {
        Intrinsics.checkNotNullParameter(networkFetcher2, "networkFetcher");
        boolean z = true;
        if (!FrescoSystrace.isTracing()) {
            Producer newNetworkFetchProducer = this.producerFactory.newNetworkFetchProducer(networkFetcher2);
            Intrinsics.checkNotNullExpressionValue(newNetworkFetchProducer, "producerFactory.newNetwo…hProducer(networkFetcher)");
            AddImageTransformMetaDataProducer newAddImageTransformMetaDataProducer = ProducerFactory.newAddImageTransformMetaDataProducer(newEncodedCacheMultiplexToTranscodeSequence(newNetworkFetchProducer));
            Intrinsics.checkNotNullExpressionValue(newAddImageTransformMetaDataProducer, "newAddImageTransformMeta…taProducer(inputProducer)");
            ProducerFactory producerFactory2 = this.producerFactory;
            if (!this.resizeAndRotateEnabledForNetwork || this.downSampleEnabled) {
                z = false;
            }
            ResizeAndRotateProducer newResizeAndRotateProducer = producerFactory2.newResizeAndRotateProducer(newAddImageTransformMetaDataProducer, z, this.imageTranscoderFactory);
            Intrinsics.checkNotNullExpressionValue(newResizeAndRotateProducer, "producerFactory.newResiz…  imageTranscoderFactory)");
            Intrinsics.checkNotNullExpressionValue(newResizeAndRotateProducer, "networkFetchToEncodedMemorySequence");
            return newResizeAndRotateProducer;
        }
        FrescoSystrace.beginSection("ProducerSequenceFactory#createCommonNetworkFetchToEncodedMemorySequence");
        try {
            Producer newNetworkFetchProducer2 = this.producerFactory.newNetworkFetchProducer(networkFetcher2);
            Intrinsics.checkNotNullExpressionValue(newNetworkFetchProducer2, "producerFactory.newNetwo…hProducer(networkFetcher)");
            AddImageTransformMetaDataProducer newAddImageTransformMetaDataProducer2 = ProducerFactory.newAddImageTransformMetaDataProducer(newEncodedCacheMultiplexToTranscodeSequence(newNetworkFetchProducer2));
            Intrinsics.checkNotNullExpressionValue(newAddImageTransformMetaDataProducer2, "newAddImageTransformMeta…taProducer(inputProducer)");
            ProducerFactory producerFactory3 = this.producerFactory;
            if (!this.resizeAndRotateEnabledForNetwork || this.downSampleEnabled) {
                z = false;
            }
            ResizeAndRotateProducer newResizeAndRotateProducer2 = producerFactory3.newResizeAndRotateProducer(newAddImageTransformMetaDataProducer2, z, this.imageTranscoderFactory);
            Intrinsics.checkNotNullExpressionValue(newResizeAndRotateProducer2, "producerFactory.newResiz…  imageTranscoderFactory)");
            Intrinsics.checkNotNullExpressionValue(newResizeAndRotateProducer2, "networkFetchToEncodedMemorySequence");
            return newResizeAndRotateProducer2;
        } finally {
            FrescoSystrace.endSection();
        }
    }

    public final Producer getEncodedImagePrefetchProducerSequence(ImageRequest imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Companion companion = Companion;
        companion.validateEncodedImageRequest(imageRequest);
        int sourceUriType = imageRequest.getSourceUriType();
        if (sourceUriType == 0) {
            return getNetworkFetchToEncodedMemoryPrefetchSequence();
        }
        if (sourceUriType == 2 || sourceUriType == 3) {
            return getLocalFileFetchToEncodedMemoryPrefetchSequence();
        }
        Uri sourceUri = imageRequest.getSourceUri();
        Intrinsics.checkNotNullExpressionValue(sourceUri, "imageRequest.sourceUri");
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + companion.getShortenedUriString(sourceUri));
    }

    public final Producer getNetworkFetchSequence() {
        return (Producer) this.networkFetchSequence$delegate.getValue();
    }

    public final Producer getBackgroundNetworkFetchToEncodedMemorySequence() {
        Object value = this.backgroundNetworkFetchToEncodedMemorySequence$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-backgroundNetworkFe…codedMemorySequence>(...)");
        return (Producer) value;
    }

    public final Producer getNetworkFetchToEncodedMemoryPrefetchSequence() {
        Object value = this.networkFetchToEncodedMemoryPrefetchSequence$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-networkFetchToEncod…oryPrefetchSequence>(...)");
        return (Producer) value;
    }

    public final Producer getCommonNetworkFetchToEncodedMemorySequence() {
        return (Producer) this.commonNetworkFetchToEncodedMemorySequence$delegate.getValue();
    }

    public final Producer getLocalFileFetchToEncodedMemoryPrefetchSequence() {
        Object value = this.localFileFetchToEncodedMemoryPrefetchSequence$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-localFileFetchToEnc…oryPrefetchSequence>(...)");
        return (Producer) value;
    }

    public final Producer getBackgroundLocalFileFetchToEncodeMemorySequence() {
        Object value = this.backgroundLocalFileFetchToEncodeMemorySequence$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-backgroundLocalFile…ncodeMemorySequence>(...)");
        return (Producer) value;
    }

    public final Producer getBackgroundLocalContentUriFetchToEncodeMemorySequence() {
        Object value = this.backgroundLocalContentUriFetchToEncodeMemorySequence$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-backgroundLocalCont…ncodeMemorySequence>(...)");
        return (Producer) value;
    }

    public final Producer getLocalImageFileFetchSequence() {
        return (Producer) this.localImageFileFetchSequence$delegate.getValue();
    }

    public final Producer getLocalVideoFileFetchSequence() {
        return (Producer) this.localVideoFileFetchSequence$delegate.getValue();
    }

    public final Producer getLocalContentUriFetchSequence() {
        return (Producer) this.localContentUriFetchSequence$delegate.getValue();
    }

    public final Producer getLocalContentUriThumbnailFetchSequence() {
        return (Producer) this.localContentUriThumbnailFetchSequence$delegate.getValue();
    }

    public final Producer getQualifiedResourceFetchSequence() {
        return (Producer) this.qualifiedResourceFetchSequence$delegate.getValue();
    }

    public final Producer getLocalResourceFetchSequence() {
        return (Producer) this.localResourceFetchSequence$delegate.getValue();
    }

    public final Producer getLocalAssetFetchSequence() {
        return (Producer) this.localAssetFetchSequence$delegate.getValue();
    }

    public final Producer getDataFetchSequence() {
        return (Producer) this.dataFetchSequence$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final Producer newBitmapCacheGetToLocalTransformSequence(Producer producer) {
        LocalExifThumbnailProducer newLocalExifThumbnailProducer = this.producerFactory.newLocalExifThumbnailProducer();
        Intrinsics.checkNotNullExpressionValue(newLocalExifThumbnailProducer, "producerFactory.newLocalExifThumbnailProducer()");
        return newBitmapCacheGetToLocalTransformSequence(producer, new ThumbnailProducer[]{newLocalExifThumbnailProducer});
    }

    /* access modifiers changed from: private */
    public final Producer newBitmapCacheGetToLocalTransformSequence(Producer producer, ThumbnailProducer[] thumbnailProducerArr) {
        return newBitmapCacheGetToDecodeSequence(newLocalTransformationsSequence(newEncodedCacheMultiplexToTranscodeSequence(producer), thumbnailProducerArr));
    }

    /* access modifiers changed from: private */
    public final Producer newEncodedCacheMultiplexToTranscodeSequence(Producer producer) {
        if (WebpSupportStatus.sIsWebpSupportRequired) {
            boolean z = this.webpSupportEnabled;
            producer = this.producerFactory.newWebpTranscodeProducer(producer);
            Intrinsics.checkNotNullExpressionValue(producer, "producerFactory.newWebpTranscodeProducer(ip)");
        }
        if (this.diskCacheEnabled) {
            producer = newDiskCacheSequence(producer);
        }
        Producer newEncodedMemoryCacheProducer = this.producerFactory.newEncodedMemoryCacheProducer(producer);
        Intrinsics.checkNotNullExpressionValue(newEncodedMemoryCacheProducer, "producerFactory.newEncodedMemoryCacheProducer(ip)");
        if (this.isDiskCacheProbingEnabled) {
            EncodedProbeProducer newEncodedProbeProducer = this.producerFactory.newEncodedProbeProducer(newEncodedMemoryCacheProducer);
            Intrinsics.checkNotNullExpressionValue(newEncodedProbeProducer, "producerFactory.newEncod…codedMemoryCacheProducer)");
            EncodedCacheKeyMultiplexProducer newEncodedCacheKeyMultiplexProducer = this.producerFactory.newEncodedCacheKeyMultiplexProducer(newEncodedProbeProducer);
            Intrinsics.checkNotNullExpressionValue(newEncodedCacheKeyMultiplexProducer, "producerFactory.newEncod…exProducer(probeProducer)");
            return newEncodedCacheKeyMultiplexProducer;
        }
        EncodedCacheKeyMultiplexProducer newEncodedCacheKeyMultiplexProducer2 = this.producerFactory.newEncodedCacheKeyMultiplexProducer(newEncodedMemoryCacheProducer);
        Intrinsics.checkNotNullExpressionValue(newEncodedCacheKeyMultiplexProducer2, "producerFactory.newEncod…codedMemoryCacheProducer)");
        return newEncodedCacheKeyMultiplexProducer2;
    }

    /* access modifiers changed from: private */
    public final Producer newBitmapCacheGetToBitmapCacheSequence(Producer producer) {
        BitmapMemoryCacheProducer newBitmapMemoryCacheProducer = this.producerFactory.newBitmapMemoryCacheProducer(producer);
        Intrinsics.checkNotNullExpressionValue(newBitmapMemoryCacheProducer, "producerFactory.newBitma…heProducer(inputProducer)");
        BitmapMemoryCacheKeyMultiplexProducer newBitmapMemoryCacheKeyMultiplexProducer = this.producerFactory.newBitmapMemoryCacheKeyMultiplexProducer(newBitmapMemoryCacheProducer);
        Intrinsics.checkNotNullExpressionValue(newBitmapMemoryCacheKeyMultiplexProducer, "producerFactory.newBitma…itmapMemoryCacheProducer)");
        Producer newBackgroundThreadHandoffProducer = this.producerFactory.newBackgroundThreadHandoffProducer(newBitmapMemoryCacheKeyMultiplexProducer, this.threadHandoffProducerQueue);
        Intrinsics.checkNotNullExpressionValue(newBackgroundThreadHandoffProducer, "producerFactory.newBackg…readHandoffProducerQueue)");
        if (this.isEncodedMemoryCacheProbingEnabled || this.isDiskCacheProbingEnabled) {
            BitmapMemoryCacheGetProducer newBitmapMemoryCacheGetProducer = this.producerFactory.newBitmapMemoryCacheGetProducer(newBackgroundThreadHandoffProducer);
            Intrinsics.checkNotNullExpressionValue(newBitmapMemoryCacheGetProducer, "producerFactory.newBitma…er(threadHandoffProducer)");
            BitmapProbeProducer newBitmapProbeProducer = this.producerFactory.newBitmapProbeProducer(newBitmapMemoryCacheGetProducer);
            Intrinsics.checkNotNullExpressionValue(newBitmapProbeProducer, "producerFactory.newBitma…apMemoryCacheGetProducer)");
            return newBitmapProbeProducer;
        }
        BitmapMemoryCacheGetProducer newBitmapMemoryCacheGetProducer2 = this.producerFactory.newBitmapMemoryCacheGetProducer(newBackgroundThreadHandoffProducer);
        Intrinsics.checkNotNullExpressionValue(newBitmapMemoryCacheGetProducer2, "producerFactory.newBitma…er(threadHandoffProducer)");
        return newBitmapMemoryCacheGetProducer2;
    }

    private final Producer newLocalTransformationsSequence(Producer producer, ThumbnailProducer[] thumbnailProducerArr) {
        AddImageTransformMetaDataProducer newAddImageTransformMetaDataProducer = ProducerFactory.newAddImageTransformMetaDataProducer(producer);
        Intrinsics.checkNotNullExpressionValue(newAddImageTransformMetaDataProducer, "newAddImageTransformMeta…taProducer(inputProducer)");
        ResizeAndRotateProducer newResizeAndRotateProducer = this.producerFactory.newResizeAndRotateProducer(newAddImageTransformMetaDataProducer, true, this.imageTranscoderFactory);
        Intrinsics.checkNotNullExpressionValue(newResizeAndRotateProducer, "producerFactory.newResiz…, imageTranscoderFactory)");
        ThrottlingProducer newThrottlingProducer = this.producerFactory.newThrottlingProducer(newResizeAndRotateProducer);
        Intrinsics.checkNotNullExpressionValue(newThrottlingProducer, "producerFactory.newThrot…ducer(localImageProducer)");
        BranchOnSeparateImagesProducer newBranchOnSeparateImagesProducer = ProducerFactory.newBranchOnSeparateImagesProducer(newLocalThumbnailProducer(thumbnailProducerArr), newThrottlingProducer);
        Intrinsics.checkNotNullExpressionValue(newBranchOnSeparateImagesProducer, "newBranchOnSeparateImage…lImageThrottlingProducer)");
        return newBranchOnSeparateImagesProducer;
    }

    private final Producer newLocalThumbnailProducer(ThumbnailProducer[] thumbnailProducerArr) {
        ThumbnailBranchProducer newThumbnailBranchProducer = this.producerFactory.newThumbnailBranchProducer(thumbnailProducerArr);
        Intrinsics.checkNotNullExpressionValue(newThumbnailBranchProducer, "producerFactory.newThumb…ducer(thumbnailProducers)");
        ResizeAndRotateProducer newResizeAndRotateProducer = this.producerFactory.newResizeAndRotateProducer(newThumbnailBranchProducer, true, this.imageTranscoderFactory);
        Intrinsics.checkNotNullExpressionValue(newResizeAndRotateProducer, "producerFactory.newResiz…, imageTranscoderFactory)");
        return newResizeAndRotateProducer;
    }

    private final synchronized Producer getPostprocessorSequence(Producer producer) {
        Producer producer2;
        producer2 = (Producer) this.postprocessorSequences.get(producer);
        if (producer2 == null) {
            PostprocessorProducer newPostprocessorProducer = this.producerFactory.newPostprocessorProducer(producer);
            Intrinsics.checkNotNullExpressionValue(newPostprocessorProducer, "producerFactory.newPostp…orProducer(inputProducer)");
            producer2 = this.producerFactory.newPostprocessorBitmapMemoryCacheProducer(newPostprocessorProducer);
            this.postprocessorSequences.put(producer, producer2);
        }
        return producer2;
    }

    private final synchronized Producer getBitmapPrepareSequence(Producer producer) {
        Producer producer2;
        producer2 = (Producer) this.bitmapPrepareSequences.get(producer);
        if (producer2 == null) {
            producer2 = this.producerFactory.newBitmapPrepareProducer(producer);
            this.bitmapPrepareSequences.put(producer, producer2);
        }
        return producer2;
    }

    private final synchronized Producer getDelaySequence(Producer producer) {
        DelayProducer newDelayProducer;
        newDelayProducer = this.producerFactory.newDelayProducer(producer);
        Intrinsics.checkNotNullExpressionValue(newDelayProducer, "producerFactory.newDelayProducer(inputProducer)");
        return newDelayProducer;
    }

    /* compiled from: ProducerSequenceFactory.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void validateEncodedImageRequest(ImageRequest imageRequest) {
            Preconditions.checkArgument(Boolean.valueOf(imageRequest.getLowestPermittedRequestLevel().getValue() <= ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE.getValue()));
        }

        /* access modifiers changed from: private */
        public final String getShortenedUriString(Uri uri) {
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "uri.toString()");
            if (uri2.length() <= 30) {
                return uri2;
            }
            StringBuilder sb = new StringBuilder();
            String substring = uri2.substring(0, 30);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(substring);
            sb.append("...");
            return sb.toString();
        }
    }
}
