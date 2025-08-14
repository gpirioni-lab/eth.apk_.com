package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;
import okio.ByteString;

/* compiled from: Adapters.kt */
public final class Adapters$OCTET_STRING$1 implements BasicDerAdapter.Codec<ByteString> {
    Adapters$OCTET_STRING$1() {
    }

    public ByteString decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return derReader.readOctetString();
    }

    public void encode(DerWriter derWriter, ByteString byteString) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        Intrinsics.checkNotNullParameter(byteString, "value");
        derWriter.writeOctetString(byteString);
    }
}
