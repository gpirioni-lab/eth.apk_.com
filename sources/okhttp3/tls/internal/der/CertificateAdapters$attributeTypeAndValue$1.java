package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$attributeTypeAndValue$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$attributeTypeAndValue$1 INSTANCE = new CertificateAdapters$attributeTypeAndValue$1();

    CertificateAdapters$attributeTypeAndValue$1() {
        super(1);
    }

    public final List<?> invoke(AttributeTypeAndValue attributeTypeAndValue) {
        Intrinsics.checkNotNullParameter(attributeTypeAndValue, "it");
        return CollectionsKt__CollectionsKt.listOf(attributeTypeAndValue.getType(), attributeTypeAndValue.getValue());
    }
}
