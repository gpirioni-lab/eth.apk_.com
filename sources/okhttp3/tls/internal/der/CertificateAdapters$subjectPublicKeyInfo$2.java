package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$subjectPublicKeyInfo$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$subjectPublicKeyInfo$2 INSTANCE = new CertificateAdapters$subjectPublicKeyInfo$2();

    CertificateAdapters$subjectPublicKeyInfo$2() {
        super(1);
    }

    public final SubjectPublicKeyInfo invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            AlgorithmIdentifier algorithmIdentifier = (AlgorithmIdentifier) obj;
            Object obj2 = list.get(1);
            if (obj2 != null) {
                return new SubjectPublicKeyInfo(algorithmIdentifier, (BitString) obj2);
            }
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.BitString");
        }
        throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.AlgorithmIdentifier");
    }
}
