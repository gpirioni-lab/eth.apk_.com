package okhttp3.tls.internal.der;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$extensionValue$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$extensionValue$1 INSTANCE = new CertificateAdapters$extensionValue$1();

    CertificateAdapters$extensionValue$1() {
        super(1);
    }

    public final DerAdapter<?> invoke(Object obj) {
        if (Intrinsics.areEqual(obj, ObjectIdentifiers.subjectAlternativeName)) {
            return CertificateAdapters.subjectAlternativeName;
        }
        if (Intrinsics.areEqual(obj, ObjectIdentifiers.basicConstraints)) {
            return CertificateAdapters.basicConstraints;
        }
        return null;
    }
}
