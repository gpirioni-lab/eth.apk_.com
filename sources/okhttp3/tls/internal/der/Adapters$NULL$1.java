package okhttp3.tls.internal.der;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$NULL$1 implements BasicDerAdapter.Codec<Unit> {
    Adapters$NULL$1() {
    }

    public Void decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return null;
    }

    public void encode(DerWriter derWriter, Unit unit) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
    }
}
