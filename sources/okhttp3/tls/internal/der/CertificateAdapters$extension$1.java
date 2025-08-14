package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$extension$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$extension$1 INSTANCE = new CertificateAdapters$extension$1();

    CertificateAdapters$extension$1() {
        super(1);
    }

    public final List<?> invoke(Extension extension) {
        Intrinsics.checkNotNullParameter(extension, "it");
        return CollectionsKt__CollectionsKt.listOf(extension.getId(), Boolean.valueOf(extension.getCritical()), extension.getValue());
    }
}
