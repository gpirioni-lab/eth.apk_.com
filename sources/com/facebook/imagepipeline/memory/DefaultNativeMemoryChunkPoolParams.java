package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* compiled from: DefaultNativeMemoryChunkPoolParams.kt */
public final class DefaultNativeMemoryChunkPoolParams {
    public static final DefaultNativeMemoryChunkPoolParams INSTANCE = new DefaultNativeMemoryChunkPoolParams();

    private DefaultNativeMemoryChunkPoolParams() {
    }

    public static final PoolParams get() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(1024, 5);
        sparseIntArray.put(2048, 5);
        sparseIntArray.put(PKIFailureInfo.certConfirmed, 5);
        sparseIntArray.put(PKIFailureInfo.certRevoked, 5);
        sparseIntArray.put(16384, 5);
        sparseIntArray.put(32768, 5);
        sparseIntArray.put(PKIFailureInfo.notAuthorized, 5);
        sparseIntArray.put(PKIFailureInfo.unsupportedVersion, 5);
        sparseIntArray.put(PKIFailureInfo.transactionIdInUse, 2);
        sparseIntArray.put(PKIFailureInfo.signerNotTrusted, 2);
        sparseIntArray.put(PKIFailureInfo.badCertTemplate, 2);
        DefaultNativeMemoryChunkPoolParams defaultNativeMemoryChunkPoolParams = INSTANCE;
        return new PoolParams(defaultNativeMemoryChunkPoolParams.getMaxSizeSoftCap(), defaultNativeMemoryChunkPoolParams.getMaxSizeHardCap(), sparseIntArray);
    }

    private final int getMaxSizeSoftCap() {
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (min < 16777216) {
            return 3145728;
        }
        return min < 33554432 ? 6291456 : 12582912;
    }

    private final int getMaxSizeHardCap() {
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (min < 16777216) {
            return min / 2;
        }
        return (min / 4) * 3;
    }
}
