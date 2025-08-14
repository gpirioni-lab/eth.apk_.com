package com.facebook.imagepipeline.core;

import android.os.Build;
import com.facebook.imagepipeline.producers.LocalThumbnailBitmapProducer;
import com.facebook.imagepipeline.producers.Producer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProducerSequenceFactory.kt */
final class ProducerSequenceFactory$localContentUriThumbnailFetchSequence$2 extends Lambda implements Function0 {
    final /* synthetic */ ProducerSequenceFactory this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ProducerSequenceFactory$localContentUriThumbnailFetchSequence$2(ProducerSequenceFactory producerSequenceFactory) {
        super(0);
        this.this$0 = producerSequenceFactory;
    }

    public final Producer invoke() {
        if (Build.VERSION.SDK_INT >= 29) {
            ProducerSequenceFactory producerSequenceFactory = this.this$0;
            LocalThumbnailBitmapProducer newLocalThumbnailBitmapProducer = producerSequenceFactory.producerFactory.newLocalThumbnailBitmapProducer();
            Intrinsics.checkNotNullExpressionValue(newLocalThumbnailBitmapProducer, "producerFactory.newLocalThumbnailBitmapProducer()");
            return producerSequenceFactory.newBitmapCacheGetToBitmapCacheSequence(newLocalThumbnailBitmapProducer);
        }
        throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
    }
}
