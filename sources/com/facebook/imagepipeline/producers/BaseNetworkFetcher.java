package com.facebook.imagepipeline.producers;

/* compiled from: BaseNetworkFetcher.kt */
public abstract class BaseNetworkFetcher implements NetworkFetcher {
    public boolean shouldPropagate(FetchState fetchState) {
        return true;
    }
}
