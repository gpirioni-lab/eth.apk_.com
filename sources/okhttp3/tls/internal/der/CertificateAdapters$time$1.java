package okhttp3.tls.internal.der;

import java.net.ProtocolException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.DerAdapter;
import okio.ByteString;

/* compiled from: CertificateAdapters.kt */
public final class CertificateAdapters$time$1 implements DerAdapter<Long> {
    CertificateAdapters$time$1() {
    }

    public BasicDerAdapter<List<Long>> asSequenceOf(String str, int i, long j) {
        return DerAdapter.DefaultImpls.asSequenceOf(this, str, i, j);
    }

    public BasicDerAdapter<List<Long>> asSetOf() {
        return DerAdapter.DefaultImpls.asSetOf(this);
    }

    public Long fromDer(ByteString byteString) {
        return (Long) DerAdapter.DefaultImpls.fromDer(this, byteString);
    }

    public ByteString toDer(long j) {
        return DerAdapter.DefaultImpls.toDer(this, Long.valueOf(j));
    }

    public /* bridge */ /* synthetic */ ByteString toDer(Object obj) {
        return toDer(((Number) obj).longValue());
    }

    public /* bridge */ /* synthetic */ void toDer(DerWriter derWriter, Object obj) {
        toDer(derWriter, ((Number) obj).longValue());
    }

    public BasicDerAdapter<Long> withExplicitBox(int i, long j, Boolean bool) {
        return DerAdapter.DefaultImpls.withExplicitBox(this, i, j, bool);
    }

    public boolean matches(DerHeader derHeader) {
        Intrinsics.checkNotNullParameter(derHeader, "header");
        Adapters adapters = Adapters.INSTANCE;
        return adapters.getUTC_TIME().matches(derHeader) || adapters.getGENERALIZED_TIME().matches(derHeader);
    }

    public Long fromDer(DerReader derReader) {
        long j;
        Intrinsics.checkNotNullParameter(derReader, "reader");
        DerHeader peekHeader = derReader.peekHeader();
        if (peekHeader != null) {
            int tagClass = peekHeader.getTagClass();
            Adapters adapters = Adapters.INSTANCE;
            if (tagClass == adapters.getUTC_TIME().getTagClass() && peekHeader.getTag() == adapters.getUTC_TIME().getTag()) {
                j = adapters.getUTC_TIME().fromDer(derReader).longValue();
            } else if (peekHeader.getTagClass() == adapters.getGENERALIZED_TIME().getTagClass() && peekHeader.getTag() == adapters.getGENERALIZED_TIME().getTag()) {
                j = adapters.getGENERALIZED_TIME().fromDer(derReader).longValue();
            } else {
                throw new ProtocolException("expected time but was " + peekHeader + " at " + derReader);
            }
            return Long.valueOf(j);
        }
        throw new ProtocolException(Intrinsics.stringPlus("expected time but was exhausted at ", derReader));
    }

    public void toDer(DerWriter derWriter, long j) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        boolean z = false;
        if (-631152000000L <= j && j < 2524608000000L) {
            z = true;
        }
        if (z) {
            Adapters.INSTANCE.getUTC_TIME().toDer(derWriter, Long.valueOf(j));
        } else {
            Adapters.INSTANCE.getGENERALIZED_TIME().toDer(derWriter, Long.valueOf(j));
        }
    }
}
