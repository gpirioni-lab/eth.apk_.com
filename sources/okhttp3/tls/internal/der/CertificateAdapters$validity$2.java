package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$validity$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$validity$2 INSTANCE = new CertificateAdapters$validity$2();

    CertificateAdapters$validity$2() {
        super(1);
    }

    public final Validity invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            long longValue = ((Long) obj).longValue();
            Object obj2 = list.get(1);
            if (obj2 != null) {
                return new Validity(longValue, ((Long) obj2).longValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }
}
