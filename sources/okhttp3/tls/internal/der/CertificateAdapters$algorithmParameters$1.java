package okhttp3.tls.internal.der;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$algorithmParameters$1 extends Lambda implements Function1 {
    public static final CertificateAdapters$algorithmParameters$1 INSTANCE = new CertificateAdapters$algorithmParameters$1();

    CertificateAdapters$algorithmParameters$1() {
        super(1);
    }

    public final DerAdapter<?> invoke(Object obj) {
        if (Intrinsics.areEqual(obj, ObjectIdentifiers.sha256WithRSAEncryption)) {
            return Adapters.INSTANCE.getNULL();
        }
        if (Intrinsics.areEqual(obj, ObjectIdentifiers.rsaEncryption)) {
            return Adapters.INSTANCE.getNULL();
        }
        if (Intrinsics.areEqual(obj, ObjectIdentifiers.ecPublicKey)) {
            return Adapters.INSTANCE.getOBJECT_IDENTIFIER();
        }
        return null;
    }
}
