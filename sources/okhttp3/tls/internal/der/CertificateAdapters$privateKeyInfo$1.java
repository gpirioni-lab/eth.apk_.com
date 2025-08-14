package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$privateKeyInfo$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$privateKeyInfo$1 INSTANCE = new CertificateAdapters$privateKeyInfo$1();

    CertificateAdapters$privateKeyInfo$1() {
        super(1);
    }

    public final List<?> invoke(PrivateKeyInfo privateKeyInfo) {
        Intrinsics.checkNotNullParameter(privateKeyInfo, "it");
        return CollectionsKt__CollectionsKt.listOf(Long.valueOf(privateKeyInfo.getVersion()), privateKeyInfo.getAlgorithmIdentifier(), privateKeyInfo.getPrivateKey());
    }
}
