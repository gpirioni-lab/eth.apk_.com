package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$basicConstraints$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$basicConstraints$2 INSTANCE = new CertificateAdapters$basicConstraints$2();

    CertificateAdapters$basicConstraints$2() {
        super(1);
    }

    public final BasicConstraints invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            return new BasicConstraints(((Boolean) obj).booleanValue(), (Long) list.get(1));
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
