package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
final class zag extends BasePendingResult {
    private final Result zae;

    public zag(GoogleApiClient googleApiClient, Result result) {
        super(googleApiClient);
        this.zae = result;
    }

    /* access modifiers changed from: protected */
    public final Result createFailedResult(Status status) {
        return this.zae;
    }
}
