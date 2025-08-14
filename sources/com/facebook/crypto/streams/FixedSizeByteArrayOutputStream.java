package com.facebook.crypto.streams;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class FixedSizeByteArrayOutputStream extends ByteArrayOutputStream {
    public FixedSizeByteArrayOutputStream(int i) {
        super(i);
    }

    public byte[] getBytes() {
        byte[] bArr = this.buf;
        if (bArr.length == this.count) {
            return bArr;
        }
        throw new IOException("Size supplied is too small");
    }
}
