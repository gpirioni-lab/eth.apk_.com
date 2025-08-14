package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$extension$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$extension$2 INSTANCE = new CertificateAdapters$extension$2();

    CertificateAdapters$extension$2() {
        super(1);
    }

    public final Extension invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            String str = (String) obj;
            Object obj2 = list.get(1);
            if (obj2 != null) {
                return new Extension(str, ((Boolean) obj2).booleanValue(), list.get(2));
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
