package com.facebook.imagepipeline.datasource;

import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.listener.RequestListener2;
import com.facebook.imagepipeline.producers.Producer;
import com.facebook.imagepipeline.producers.SettableProducerContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProducerToDataSourceAdapter.kt */
public final class ProducerToDataSourceAdapter extends AbstractProducerToDataSourceAdapter {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    public /* synthetic */ ProducerToDataSourceAdapter(Producer producer, SettableProducerContext settableProducerContext, RequestListener2 requestListener2, DefaultConstructorMarker defaultConstructorMarker) {
        this(producer, settableProducerContext, requestListener2);
    }

    public static final DataSource create(Producer producer, SettableProducerContext settableProducerContext, RequestListener2 requestListener2) {
        return Companion.create(producer, settableProducerContext, requestListener2);
    }

    private ProducerToDataSourceAdapter(Producer producer, SettableProducerContext settableProducerContext, RequestListener2 requestListener2) {
        super(producer, settableProducerContext, requestListener2);
    }

    /* compiled from: ProducerToDataSourceAdapter.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DataSource create(Producer producer, SettableProducerContext settableProducerContext, RequestListener2 requestListener2) {
            Intrinsics.checkNotNullParameter(producer, "producer");
            Intrinsics.checkNotNullParameter(settableProducerContext, "settableProducerContext");
            Intrinsics.checkNotNullParameter(requestListener2, "listener");
            return new ProducerToDataSourceAdapter(producer, settableProducerContext, requestListener2, (DefaultConstructorMarker) null);
        }
    }
}
