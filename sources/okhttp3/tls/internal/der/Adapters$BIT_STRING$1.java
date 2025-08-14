package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$BIT_STRING$1 implements BasicDerAdapter.Codec<BitString> {
    Adapters$BIT_STRING$1() {
    }

    public BitString decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return derReader.readBitString();
    }

    public void encode(DerWriter derWriter, BitString bitString) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        Intrinsics.checkNotNullParameter(bitString, "value");
        derWriter.writeBitString(bitString);
    }
}
