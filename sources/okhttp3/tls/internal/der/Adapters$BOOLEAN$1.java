package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$BOOLEAN$1 implements BasicDerAdapter.Codec<Boolean> {
    Adapters$BOOLEAN$1() {
    }

    public /* bridge */ /* synthetic */ void encode(DerWriter derWriter, Object obj) {
        encode(derWriter, ((Boolean) obj).booleanValue());
    }

    public Boolean decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return Boolean.valueOf(derReader.readBoolean());
    }

    public void encode(DerWriter derWriter, boolean z) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        derWriter.writeBoolean(z);
    }
}
