package com.facebook.imagepipeline.datasource;

import com.facebook.common.internal.Preconditions;
import com.facebook.datasource.AbstractDataSource;
import com.facebook.imagepipeline.listener.RequestListener2;
import com.facebook.imagepipeline.producers.BaseConsumer;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.SettableProducerContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbstractProducerToDataSourceAdapter.kt */
public abstract class AbstractProducerToDataSourceAdapter extends AbstractDataSource {
    private final RequestListener2 requestListener;
    private final SettableProducerContext settableProducerContext;

    public final SettableProducerContext getSettableProducerContext() {
        return this.settableProducerContext;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ad, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b1, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected AbstractProducerToDataSourceAdapter(com.facebook.imagepipeline.producers.Producer r4, com.facebook.imagepipeline.producers.SettableProducerContext r5, com.facebook.imagepipeline.listener.RequestListener2 r6) {
        /*
            r3 = this;
            java.lang.String r0 = "producer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "settableProducerContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "requestListener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3.<init>()
            r3.settableProducerContext = r5
            r3.requestListener = r6
            boolean r0 = com.facebook.imagepipeline.systrace.FrescoSystrace.isTracing()
            java.lang.String r1 = "AbstractProducerToDataSourceAdapter()->produceResult"
            java.lang.String r2 = "AbstractProducerToDataSourceAdapter()->onRequestStart"
            if (r0 != 0) goto L_0x0064
            java.util.Map r0 = r5.getExtras()
            r3.setExtras(r0)
            boolean r0 = com.facebook.imagepipeline.systrace.FrescoSystrace.isTracing()
            if (r0 != 0) goto L_0x0031
            r6.onRequestStart(r5)
            goto L_0x003c
        L_0x0031:
            com.facebook.imagepipeline.systrace.FrescoSystrace.beginSection(r2)
            r6.onRequestStart(r5)     // Catch:{ all -> 0x005f }
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x005f }
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()
        L_0x003c:
            boolean r6 = com.facebook.imagepipeline.systrace.FrescoSystrace.isTracing()
            if (r6 != 0) goto L_0x004a
            com.facebook.imagepipeline.producers.Consumer r6 = r3.createConsumer()
            r4.produceResults(r6, r5)
            goto L_0x00a7
        L_0x004a:
            com.facebook.imagepipeline.systrace.FrescoSystrace.beginSection(r1)
            com.facebook.imagepipeline.producers.Consumer r6 = r3.createConsumer()     // Catch:{ all -> 0x005a }
            r4.produceResults(r6, r5)     // Catch:{ all -> 0x005a }
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x005a }
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()
            goto L_0x00a7
        L_0x005a:
            r4 = move-exception
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()
            throw r4
        L_0x005f:
            r4 = move-exception
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()
            throw r4
        L_0x0064:
            java.lang.String r0 = "AbstractProducerToDataSourceAdapter()"
            com.facebook.imagepipeline.systrace.FrescoSystrace.beginSection(r0)
            java.util.Map r0 = r5.getExtras()     // Catch:{ all -> 0x00b2 }
            r3.setExtras(r0)     // Catch:{ all -> 0x00b2 }
            boolean r0 = com.facebook.imagepipeline.systrace.FrescoSystrace.isTracing()     // Catch:{ all -> 0x00b2 }
            if (r0 != 0) goto L_0x007a
            r6.onRequestStart(r5)     // Catch:{ all -> 0x00b2 }
            goto L_0x0085
        L_0x007a:
            com.facebook.imagepipeline.systrace.FrescoSystrace.beginSection(r2)     // Catch:{ all -> 0x00b2 }
            r6.onRequestStart(r5)     // Catch:{ all -> 0x00ad }
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00ad }
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()     // Catch:{ all -> 0x00b2 }
        L_0x0085:
            boolean r6 = com.facebook.imagepipeline.systrace.FrescoSystrace.isTracing()     // Catch:{ all -> 0x00b2 }
            if (r6 != 0) goto L_0x0093
            com.facebook.imagepipeline.producers.Consumer r6 = r3.createConsumer()     // Catch:{ all -> 0x00b2 }
            r4.produceResults(r6, r5)     // Catch:{ all -> 0x00b2 }
            goto L_0x00a2
        L_0x0093:
            com.facebook.imagepipeline.systrace.FrescoSystrace.beginSection(r1)     // Catch:{ all -> 0x00b2 }
            com.facebook.imagepipeline.producers.Consumer r6 = r3.createConsumer()     // Catch:{ all -> 0x00a8 }
            r4.produceResults(r6, r5)     // Catch:{ all -> 0x00a8 }
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00a8 }
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()     // Catch:{ all -> 0x00b2 }
        L_0x00a2:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00b2 }
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()
        L_0x00a7:
            return
        L_0x00a8:
            r4 = move-exception
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()     // Catch:{ all -> 0x00b2 }
            throw r4     // Catch:{ all -> 0x00b2 }
        L_0x00ad:
            r4 = move-exception
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()     // Catch:{ all -> 0x00b2 }
            throw r4     // Catch:{ all -> 0x00b2 }
        L_0x00b2:
            r4 = move-exception
            com.facebook.imagepipeline.systrace.FrescoSystrace.endSection()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.datasource.AbstractProducerToDataSourceAdapter.<init>(com.facebook.imagepipeline.producers.Producer, com.facebook.imagepipeline.producers.SettableProducerContext, com.facebook.imagepipeline.listener.RequestListener2):void");
    }

    private final Consumer createConsumer() {
        return new AbstractProducerToDataSourceAdapter$createConsumer$1(this);
    }

    /* access modifiers changed from: protected */
    public void onNewResultImpl(Object obj, int i, ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        boolean isLast = BaseConsumer.isLast(i);
        if (super.setResult(obj, isLast, getExtras(producerContext)) && isLast) {
            this.requestListener.onRequestSuccess(this.settableProducerContext);
        }
    }

    /* access modifiers changed from: protected */
    public final Map getExtras(ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        return producerContext.getExtras();
    }

    /* access modifiers changed from: private */
    public final void onFailureImpl(Throwable th) {
        if (super.setFailure(th, getExtras(this.settableProducerContext))) {
            this.requestListener.onRequestFailure(this.settableProducerContext, th);
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void onCancellationImpl() {
        Preconditions.checkState(isClosed());
    }

    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (super.isFinished()) {
            return true;
        }
        this.requestListener.onRequestCancellation(this.settableProducerContext);
        this.settableProducerContext.cancel();
        return true;
    }
}
