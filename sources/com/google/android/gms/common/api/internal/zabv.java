package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.GoogleApi;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
public final class zabv extends zaag {
    private final GoogleApi zaa;

    public zabv(GoogleApi googleApi) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.zaa = googleApi;
    }

    public final BaseImplementation$ApiMethodImpl execute(BaseImplementation$ApiMethodImpl baseImplementation$ApiMethodImpl) {
        return this.zaa.doWrite(baseImplementation$ApiMethodImpl);
    }

    public final Looper getLooper() {
        return this.zaa.getLooper();
    }
}
