package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$PRINTABLE_STRING$1 implements BasicDerAdapter.Codec<String> {
    Adapters$PRINTABLE_STRING$1() {
    }

    public String decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return derReader.readUtf8String();
    }

    public void encode(DerWriter derWriter, String str) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        Intrinsics.checkNotNullParameter(str, "value");
        derWriter.writeUtf8(str);
    }
}
