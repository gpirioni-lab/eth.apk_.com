package com.google.firebase.components;

import com.google.firebase.inject.Deferred$DeferredHandler;
import com.google.firebase.inject.Provider;

class OptionalProvider implements Provider {
    private static final Provider EMPTY_PROVIDER = new OptionalProvider$$ExternalSyntheticLambda1();
    private static final Deferred$DeferredHandler NOOP_HANDLER = new OptionalProvider$$ExternalSyntheticLambda0();
    private volatile Provider delegate;
    private Deferred$DeferredHandler handler;

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Provider provider) {
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object lambda$static$1() {
        return null;
    }

    private OptionalProvider(Deferred$DeferredHandler deferred$DeferredHandler, Provider provider) {
        this.handler = deferred$DeferredHandler;
        this.delegate = provider;
    }

    static OptionalProvider empty() {
        return new OptionalProvider(NOOP_HANDLER, EMPTY_PROVIDER);
    }

    public Object get() {
        return this.delegate.get();
    }

    /* access modifiers changed from: package-private */
    public void set(Provider provider) {
        Deferred$DeferredHandler deferred$DeferredHandler;
        if (this.delegate == EMPTY_PROVIDER) {
            synchronized (this) {
                deferred$DeferredHandler = this.handler;
                this.handler = null;
                this.delegate = provider;
            }
            deferred$DeferredHandler.handle(provider);
            return;
        }
        throw new IllegalStateException("provide() can be called only once.");
    }
}
