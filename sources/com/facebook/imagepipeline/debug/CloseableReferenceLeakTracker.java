package com.facebook.imagepipeline.debug;

import com.facebook.common.references.SharedReference;

/* compiled from: CloseableReferenceLeakTracker.kt */
public interface CloseableReferenceLeakTracker {
    boolean isSet();

    void trackCloseableReferenceLeak(SharedReference sharedReference, Throwable th);
}
