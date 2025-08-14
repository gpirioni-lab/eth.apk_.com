package com.google.android.gms.common.api;

import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
public abstract class PendingResult {

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface StatusListener {
        void onComplete(Status status);
    }

    public abstract void addStatusListener(StatusListener statusListener);

    public abstract Result await(long j, TimeUnit timeUnit);
}
