package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$tbsCertificate$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$tbsCertificate$1 INSTANCE = new CertificateAdapters$tbsCertificate$1();

    CertificateAdapters$tbsCertificate$1() {
        super(1);
    }

    public final List<?> invoke(TbsCertificate tbsCertificate) {
        Intrinsics.checkNotNullParameter(tbsCertificate, "it");
        Long valueOf = Long.valueOf(tbsCertificate.getVersion());
        BigInteger serialNumber = tbsCertificate.getSerialNumber();
        AlgorithmIdentifier signature = tbsCertificate.getSignature();
        CertificateAdapters certificateAdapters = CertificateAdapters.INSTANCE;
        return CollectionsKt__CollectionsKt.listOf(valueOf, serialNumber, signature, TuplesKt.to(certificateAdapters.getRdnSequence$okhttp_tls(), tbsCertificate.getIssuer()), tbsCertificate.getValidity(), TuplesKt.to(certificateAdapters.getRdnSequence$okhttp_tls(), tbsCertificate.getSubject()), tbsCertificate.getSubjectPublicKeyInfo(), tbsCertificate.getIssuerUniqueID(), tbsCertificate.getSubjectUniqueID(), tbsCertificate.getExtensions());
    }
}
