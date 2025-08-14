package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$OBJECT_IDENTIFIER$1 implements BasicDerAdapter.Codec<String> {
    Adapters$OBJECT_IDENTIFIER$1() {
    }

    public String decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return derReader.readObjectIdentifier();
    }

    public void encode(DerWriter derWriter, String str) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        Intrinsics.checkNotNullParameter(str, "value");
        derWriter.writeObjectIdentifier(str);
    }
}
