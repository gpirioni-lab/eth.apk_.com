package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* compiled from: DefaultByteArrayPoolParams.kt */
public final class DefaultByteArrayPoolParams {
    public static final DefaultByteArrayPoolParams INSTANCE = new DefaultByteArrayPoolParams();

    private DefaultByteArrayPoolParams() {
    }

    public static final PoolParams get() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(16384, 5);
        return new PoolParams(81920, PKIFailureInfo.badCertTemplate, sparseIntArray);
    }
}
