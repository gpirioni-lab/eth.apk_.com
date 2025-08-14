package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$basicConstraints$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$basicConstraints$1 INSTANCE = new CertificateAdapters$basicConstraints$1();

    CertificateAdapters$basicConstraints$1() {
        super(1);
    }

    public final List<?> invoke(BasicConstraints basicConstraints) {
        Intrinsics.checkNotNullParameter(basicConstraints, "it");
        return CollectionsKt__CollectionsKt.listOf(Boolean.valueOf(basicConstraints.getCa()), basicConstraints.getMaxIntermediateCas());
    }
}
