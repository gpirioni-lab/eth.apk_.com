package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$certificate$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$certificate$1 INSTANCE = new CertificateAdapters$certificate$1();

    CertificateAdapters$certificate$1() {
        super(1);
    }

    public final List<?> invoke(Certificate certificate) {
        Intrinsics.checkNotNullParameter(certificate, "it");
        return CollectionsKt__CollectionsKt.listOf(certificate.getTbsCertificate(), certificate.getSignatureAlgorithm(), certificate.getSignatureValue());
    }
}
