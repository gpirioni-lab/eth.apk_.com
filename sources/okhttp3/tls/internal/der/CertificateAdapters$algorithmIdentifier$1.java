package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$algorithmIdentifier$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$algorithmIdentifier$1 INSTANCE = new CertificateAdapters$algorithmIdentifier$1();

    CertificateAdapters$algorithmIdentifier$1() {
        super(1);
    }

    public final List<?> invoke(AlgorithmIdentifier algorithmIdentifier) {
        Intrinsics.checkNotNullParameter(algorithmIdentifier, "it");
        return CollectionsKt__CollectionsKt.listOf(algorithmIdentifier.getAlgorithm(), algorithmIdentifier.getParameters());
    }
}
