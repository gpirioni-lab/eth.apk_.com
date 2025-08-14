package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: DerAdapter.kt */
public final class DerAdapter$withExplicitBox$codec$1 implements BasicDerAdapter.Codec<T> {
    final /* synthetic */ Boolean $forceConstructed;
    final /* synthetic */ DerAdapter<T> this$0;

    DerAdapter$withExplicitBox$codec$1(DerAdapter<T> derAdapter, Boolean bool) {
        this.this$0 = derAdapter;
        this.$forceConstructed = bool;
    }

    public T decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return this.this$0.fromDer(derReader);
    }

    public void encode(DerWriter derWriter, T t) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        this.this$0.toDer(derWriter, t);
        Boolean bool = this.$forceConstructed;
        if (bool != null) {
            derWriter.setConstructed(bool.booleanValue());
        }
    }
}
