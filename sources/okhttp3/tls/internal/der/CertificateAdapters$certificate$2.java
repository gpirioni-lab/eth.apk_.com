package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$certificate$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$certificate$2 INSTANCE = new CertificateAdapters$certificate$2();

    CertificateAdapters$certificate$2() {
        super(1);
    }

    public final Certificate invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            TbsCertificate tbsCertificate = (TbsCertificate) obj;
            Object obj2 = list.get(1);
            if (obj2 != null) {
                AlgorithmIdentifier algorithmIdentifier = (AlgorithmIdentifier) obj2;
                Object obj3 = list.get(2);
                if (obj3 != null) {
                    return new Certificate(tbsCertificate, algorithmIdentifier, (BitString) obj3);
                }
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.BitString");
            }
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.AlgorithmIdentifier");
        }
        throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.TbsCertificate");
    }
}
