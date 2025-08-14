package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.common.ResizeOptions;

/* compiled from: ThumbnailProducer.kt */
public interface ThumbnailProducer extends Producer {
    boolean canProvideImageForSize(ResizeOptions resizeOptions);
}
