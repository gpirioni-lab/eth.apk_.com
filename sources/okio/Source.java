package okio;

import java.io.Closeable;

/* compiled from: Source.kt */
public interface Source extends Closeable {
    void close();

    long read(Buffer buffer, long j);

    Timeout timeout();
}
