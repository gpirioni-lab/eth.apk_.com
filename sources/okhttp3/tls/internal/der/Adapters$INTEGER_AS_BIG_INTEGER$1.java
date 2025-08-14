package okhttp3.tls.internal.der;

import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$INTEGER_AS_BIG_INTEGER$1 implements BasicDerAdapter.Codec<BigInteger> {
    Adapters$INTEGER_AS_BIG_INTEGER$1() {
    }

    public BigInteger decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return derReader.readBigInteger();
    }

    public void encode(DerWriter derWriter, BigInteger bigInteger) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        Intrinsics.checkNotNullParameter(bigInteger, "value");
        derWriter.writeBigInteger(bigInteger);
    }
}
