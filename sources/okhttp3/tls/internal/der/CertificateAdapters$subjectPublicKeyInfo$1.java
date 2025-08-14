package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$subjectPublicKeyInfo$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$subjectPublicKeyInfo$1 INSTANCE = new CertificateAdapters$subjectPublicKeyInfo$1();

    CertificateAdapters$subjectPublicKeyInfo$1() {
        super(1);
    }

    public final List<?> invoke(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        Intrinsics.checkNotNullParameter(subjectPublicKeyInfo, "it");
        return CollectionsKt__CollectionsKt.listOf(subjectPublicKeyInfo.getAlgorithm(), subjectPublicKeyInfo.getSubjectPublicKey());
    }
}
