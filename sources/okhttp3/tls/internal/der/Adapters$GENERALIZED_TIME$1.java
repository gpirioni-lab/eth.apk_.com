package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$GENERALIZED_TIME$1 implements BasicDerAdapter.Codec<Long> {
    Adapters$GENERALIZED_TIME$1() {
    }

    public /* bridge */ /* synthetic */ void encode(DerWriter derWriter, Object obj) {
        encode(derWriter, ((Number) obj).longValue());
    }

    public Long decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return Long.valueOf(Adapters.INSTANCE.parseGeneralizedTime$okhttp_tls(derReader.readUtf8String()));
    }

    public void encode(DerWriter derWriter, long j) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        derWriter.writeUtf8(Adapters.INSTANCE.formatGeneralizedTime$okhttp_tls(j));
    }
}
