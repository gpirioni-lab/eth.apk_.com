package com.facebook.binaryresource;

import java.io.InputStream;

/* compiled from: BinaryResource.kt */
public interface BinaryResource {
    InputStream openStream();

    long size();
}
