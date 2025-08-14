package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.DerAdapter;
import okio.ByteString;

/* compiled from: Adapters.kt */
public final class Adapters$usingTypeHint$1 implements DerAdapter<Object> {
    final /* synthetic */ Function1 $chooser;

    public boolean matches(DerHeader derHeader) {
        Intrinsics.checkNotNullParameter(derHeader, "header");
        return true;
    }

    Adapters$usingTypeHint$1(Function1 function1) {
        this.$chooser = function1;
    }

    public BasicDerAdapter<List<Object>> asSequenceOf(String str, int i, long j) {
        return DerAdapter.DefaultImpls.asSequenceOf(this, str, i, j);
    }

    public BasicDerAdapter<List<Object>> asSetOf() {
        return DerAdapter.DefaultImpls.asSetOf(this);
    }

    public Object fromDer(ByteString byteString) {
        return DerAdapter.DefaultImpls.fromDer(this, byteString);
    }

    public ByteString toDer(Object obj) {
        return DerAdapter.DefaultImpls.toDer(this, obj);
    }

    public BasicDerAdapter<Object> withExplicitBox(int i, long j, Boolean bool) {
        return DerAdapter.DefaultImpls.withExplicitBox(this, i, j, bool);
    }

    public void toDer(DerWriter derWriter, Object obj) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        DerAdapter derAdapter = (DerAdapter) this.$chooser.invoke(derWriter.getTypeHint());
        if (derAdapter != null) {
            derAdapter.toDer(derWriter, obj);
        } else if (obj != null) {
            derWriter.writeOctetString((ByteString) obj);
        } else {
            throw new NullPointerException("null cannot be cast to non-null type okio.ByteString");
        }
    }

    public Object fromDer(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        DerAdapter derAdapter = (DerAdapter) this.$chooser.invoke(derReader.getTypeHint());
        if (derAdapter != null) {
            return derAdapter.fromDer(derReader);
        }
        return derReader.readUnknown();
    }
}
