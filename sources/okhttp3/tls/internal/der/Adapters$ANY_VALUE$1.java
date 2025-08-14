package okhttp3.tls.internal.der;

import java.net.ProtocolException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.DerAdapter;
import okio.ByteString;

/* compiled from: Adapters.kt */
public final class Adapters$ANY_VALUE$1 implements DerAdapter<AnyValue> {
    Adapters$ANY_VALUE$1() {
    }

    public boolean matches(DerHeader derHeader) {
        Intrinsics.checkNotNullParameter(derHeader, "header");
        return true;
    }

    public AnyValue fromDer(DerReader derReader) {
        DerReader derReader2 = derReader;
        Intrinsics.checkNotNullParameter(derReader2, "reader");
        if (derReader.hasNext()) {
            DerHeader access$getPeekedHeader$p = derReader.peekedHeader;
            Intrinsics.checkNotNull(access$getPeekedHeader$p);
            derReader2.peekedHeader = null;
            long access$getLimit$p = derReader.limit;
            boolean access$getConstructed$p = derReader.constructed;
            long access$getByteCount = access$getPeekedHeader$p.getLength() != -1 ? derReader.getByteCount() + access$getPeekedHeader$p.getLength() : -1;
            if (access$getLimit$p == -1 || access$getByteCount <= access$getLimit$p) {
                derReader2.limit = access$getByteCount;
                derReader2.constructed = access$getPeekedHeader$p.getConstructed();
                derReader.path.add("ANY");
                try {
                    return new AnyValue(access$getPeekedHeader$p.getTagClass(), access$getPeekedHeader$p.getTag(), access$getPeekedHeader$p.getConstructed(), access$getPeekedHeader$p.getLength(), derReader.readUnknown());
                } finally {
                    derReader2.peekedHeader = null;
                    derReader2.limit = access$getLimit$p;
                    derReader2.constructed = access$getConstructed$p;
                    derReader.path.remove(derReader.path.size() - 1);
                }
            } else {
                throw new ProtocolException("enclosed object too large");
            }
        } else {
            throw new ProtocolException("expected a value");
        }
    }

    public BasicDerAdapter<List<AnyValue>> asSequenceOf(String str, int i, long j) {
        return DerAdapter.DefaultImpls.asSequenceOf(this, str, i, j);
    }

    public BasicDerAdapter<List<AnyValue>> asSetOf() {
        return DerAdapter.DefaultImpls.asSetOf(this);
    }

    public AnyValue fromDer(ByteString byteString) {
        return (AnyValue) DerAdapter.DefaultImpls.fromDer(this, byteString);
    }

    public ByteString toDer(AnyValue anyValue) {
        return DerAdapter.DefaultImpls.toDer(this, anyValue);
    }

    public BasicDerAdapter<AnyValue> withExplicitBox(int i, long j, Boolean bool) {
        return DerAdapter.DefaultImpls.withExplicitBox(this, i, j, bool);
    }

    public void toDer(DerWriter derWriter, AnyValue anyValue) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        Intrinsics.checkNotNullParameter(anyValue, "value");
        derWriter.write("ANY", anyValue.getTagClass(), anyValue.getTag(), new Adapters$ANY_VALUE$1$toDer$1(derWriter, anyValue));
    }
}
