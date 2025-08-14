package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$validity$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$validity$1 INSTANCE = new CertificateAdapters$validity$1();

    CertificateAdapters$validity$1() {
        super(1);
    }

    public final List<?> invoke(Validity validity) {
        Intrinsics.checkNotNullParameter(validity, "it");
        return CollectionsKt__CollectionsKt.listOf(Long.valueOf(validity.getNotBefore()), Long.valueOf(validity.getNotAfter()));
    }
}
