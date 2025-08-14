package okhttp3.tls.internal.der;

import java.net.ProtocolException;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.DerAdapter;
import okio.ByteString;

/* compiled from: Adapters.kt */
public final class Adapters$choice$1 implements DerAdapter<Pair> {
    final /* synthetic */ DerAdapter<?>[] $choices;

    public boolean matches(DerHeader derHeader) {
        Intrinsics.checkNotNullParameter(derHeader, "header");
        return true;
    }

    Adapters$choice$1(DerAdapter<?>[] derAdapterArr) {
        this.$choices = derAdapterArr;
    }

    public BasicDerAdapter<List<Pair>> asSequenceOf(String str, int i, long j) {
        return DerAdapter.DefaultImpls.asSequenceOf(this, str, i, j);
    }

    public BasicDerAdapter<List<Pair>> asSetOf() {
        return DerAdapter.DefaultImpls.asSetOf(this);
    }

    public Pair fromDer(ByteString byteString) {
        return (Pair) DerAdapter.DefaultImpls.fromDer(this, byteString);
    }

    public ByteString toDer(Pair pair) {
        return DerAdapter.DefaultImpls.toDer(this, pair);
    }

    public BasicDerAdapter<Pair> withExplicitBox(int i, long j, Boolean bool) {
        return DerAdapter.DefaultImpls.withExplicitBox(this, i, j, bool);
    }

    public Pair fromDer(DerReader derReader) {
        DerAdapter<?> derAdapter;
        Intrinsics.checkNotNullParameter(derReader, "reader");
        DerHeader peekHeader = derReader.peekHeader();
        if (peekHeader != null) {
            DerAdapter<?>[] derAdapterArr = this.$choices;
            int length = derAdapterArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    derAdapter = null;
                    break;
                }
                derAdapter = derAdapterArr[i];
                if (derAdapter.matches(peekHeader)) {
                    break;
                }
                i++;
            }
            if (derAdapter != null) {
                return TuplesKt.to(derAdapter, derAdapter.fromDer(derReader));
            }
            throw new ProtocolException("expected a matching choice but was " + peekHeader + " at " + derReader);
        }
        throw new ProtocolException(Intrinsics.stringPlus("expected a value at ", derReader));
    }

    public void toDer(DerWriter derWriter, Pair pair) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        Intrinsics.checkNotNullParameter(pair, "value");
        ((DerAdapter) pair.component1()).toDer(derWriter, pair.component2());
    }

    public String toString() {
        return ArraysKt___ArraysKt.joinToString$default((Object[]) this.$choices, (CharSequence) " OR ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
