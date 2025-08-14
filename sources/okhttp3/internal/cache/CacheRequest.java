package okhttp3.internal.cache;

import okio.Sink;

/* compiled from: CacheRequest.kt */
public interface CacheRequest {
    void abort();

    Sink body();
}
