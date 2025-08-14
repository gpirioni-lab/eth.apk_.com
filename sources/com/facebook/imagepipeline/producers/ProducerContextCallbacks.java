package com.facebook.imagepipeline.producers;

/* compiled from: ProducerContextCallbacks.kt */
public interface ProducerContextCallbacks {
    void onCancellationRequested();

    void onIsIntermediateResultExpectedChanged();

    void onIsPrefetchChanged();

    void onPriorityChanged();
}
