package org.bouncycastle.util.io;

import java.io.OutputStream;

public abstract class SimpleOutputStream extends OutputStream {
    public void close() {
    }

    public void flush() {
    }

    public void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }
}
