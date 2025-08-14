package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$attributeTypeAndValue$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$attributeTypeAndValue$2 INSTANCE = new CertificateAdapters$attributeTypeAndValue$2();

    CertificateAdapters$attributeTypeAndValue$2() {
        super(1);
    }

    public final AttributeTypeAndValue invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            return new AttributeTypeAndValue((String) obj, list.get(1));
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
