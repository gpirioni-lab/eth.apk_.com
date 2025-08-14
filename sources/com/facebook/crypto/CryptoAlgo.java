package com.facebook.crypto;

import java.io.InputStream;
import java.io.OutputStream;

public interface CryptoAlgo {
    int getCipherMetaDataLength();

    InputStream wrap(InputStream inputStream, Entity entity);

    OutputStream wrap(OutputStream outputStream, Entity entity, byte[] bArr);
}
