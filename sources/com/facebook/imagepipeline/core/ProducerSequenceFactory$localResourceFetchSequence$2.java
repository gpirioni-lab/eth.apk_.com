package com.facebook.imagepipeline.core;

import com.facebook.imagepipeline.producers.LocalResourceFetchProducer;
import com.facebook.imagepipeline.producers.Producer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProducerSequenceFactory.kt */
final class ProducerSequenceFactory$localResourceFetchSequence$2 extends Lambda implements Function0 {
    final /* synthetic */ ProducerSequenceFactory this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ProducerSequenceFactory$localResourceFetchSequence$2(ProducerSequenceFactory producerSequenceFactory) {
        super(0);
        this.this$0 = producerSequenceFactory;
    }

    public final Producer invoke() {
        LocalResourceFetchProducer newLocalResourceFetchProducer = this.this$0.producerFactory.newLocalResourceFetchProducer();
        Intrinsics.checkNotNullExpressionValue(newLocalResourceFetchProducer, "producerFactory.newLocalResourceFetchProducer()");
        return this.this$0.newBitmapCacheGetToLocalTransformSequence(newLocalResourceFetchProducer);
    }
}
