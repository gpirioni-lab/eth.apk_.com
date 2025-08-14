package okio;

import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Buffer.kt */
public final class Buffer$outputStream$1 extends OutputStream {
    final /* synthetic */ Buffer this$0;

    public void close() {
    }

    public void flush() {
    }

    Buffer$outputStream$1(Buffer buffer) {
        this.this$0 = buffer;
    }

    public void write(int i) {
        this.this$0.writeByte(i);
    }

    public void write(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        this.this$0.write(bArr, i, i2);
    }

    public String toString() {
        return this.this$0 + ".outputStream()";
    }
}
