package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okio.ByteString;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$privateKeyInfo$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$privateKeyInfo$2 INSTANCE = new CertificateAdapters$privateKeyInfo$2();

    CertificateAdapters$privateKeyInfo$2() {
        super(1);
    }

    public final PrivateKeyInfo invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            long longValue = ((Long) obj).longValue();
            Object obj2 = list.get(1);
            if (obj2 != null) {
                AlgorithmIdentifier algorithmIdentifier = (AlgorithmIdentifier) obj2;
                Object obj3 = list.get(2);
                if (obj3 != null) {
                    return new PrivateKeyInfo(longValue, algorithmIdentifier, (ByteString) obj3);
                }
                throw new NullPointerException("null cannot be cast to non-null type okio.ByteString");
            }
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.AlgorithmIdentifier");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }
}
