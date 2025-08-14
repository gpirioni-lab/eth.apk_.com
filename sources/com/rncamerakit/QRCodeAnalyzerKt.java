package com.rncamerakit;

import java.nio.ByteBuffer;

/* compiled from: QRCodeAnalyzer.kt */
public abstract class QRCodeAnalyzerKt {
    /* access modifiers changed from: private */
    public static final byte[] toByteArray(ByteBuffer byteBuffer) {
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }
}
