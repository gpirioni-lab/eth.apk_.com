package com.google.firebase.encoders;

import java.io.Writer;

public interface DataEncoder {
    void encode(Object obj, Writer writer);
}
