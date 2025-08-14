package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: Adapters.kt */
public final class Adapters$sequence$codec$1 implements BasicDerAdapter.Codec<T> {
    final /* synthetic */ Function1 $construct;
    final /* synthetic */ Function1 $decompose;
    final /* synthetic */ DerAdapter<?>[] $members;

    Adapters$sequence$codec$1(DerAdapter<?>[] derAdapterArr, Function1 function1, Function1 function12) {
        this.$members = derAdapterArr;
        this.$construct = function1;
        this.$decompose = function12;
    }

    public T decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        return derReader.withTypeHint(new Adapters$sequence$codec$1$decode$1(this.$members, derReader, this.$construct));
    }

    public void encode(DerWriter derWriter, T t) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        derWriter.withTypeHint(new Adapters$sequence$codec$1$encode$1((List) this.$decompose.invoke(t), this.$members, derWriter));
    }
}
