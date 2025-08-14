package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$INTEGER_AS_LONG$1 implements BasicDerAdapter.Codec<Long> {
    Adapters$INTEGER_AS_LONG$1() {
    }

    public /* bridge */ /* synthetic */ void encode(DerWriter derWriter, Object obj) {
        encode(derWriter, ((Number) obj).longValue());
    }

    public Long decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return Long.valueOf(derReader.readLong());
    }

    public void encode(DerWriter derWriter, long j) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        derWriter.writeLong(j);
    }
}
