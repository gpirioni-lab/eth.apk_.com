package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$algorithmIdentifier$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$algorithmIdentifier$2 INSTANCE = new CertificateAdapters$algorithmIdentifier$2();

    CertificateAdapters$algorithmIdentifier$2() {
        super(1);
    }

    public final AlgorithmIdentifier invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            return new AlgorithmIdentifier((String) obj, list.get(1));
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
