package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CertificateAdapters.kt */
final class CertificateAdapters$tbsCertificate$2 extends Lambda implements Function1 {
    public static final CertificateAdapters$tbsCertificate$2 INSTANCE = new CertificateAdapters$tbsCertificate$2();

    CertificateAdapters$tbsCertificate$2() {
        super(1);
    }

    public final TbsCertificate invoke(List<?> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Object obj = list.get(0);
        if (obj != null) {
            long longValue = ((Long) obj).longValue();
            Object obj2 = list.get(1);
            if (obj2 != null) {
                BigInteger bigInteger = (BigInteger) obj2;
                Object obj3 = list.get(2);
                if (obj3 != null) {
                    AlgorithmIdentifier algorithmIdentifier = (AlgorithmIdentifier) obj3;
                    Object obj4 = list.get(3);
                    if (obj4 != null) {
                        Object second = ((Pair) obj4).getSecond();
                        if (second != null) {
                            List list2 = (List) second;
                            Object obj5 = list.get(4);
                            if (obj5 != null) {
                                Validity validity = (Validity) obj5;
                                Object obj6 = list.get(5);
                                if (obj6 != null) {
                                    Object second2 = ((Pair) obj6).getSecond();
                                    if (second2 != null) {
                                        List list3 = (List) second2;
                                        Object obj7 = list.get(6);
                                        if (obj7 != null) {
                                            SubjectPublicKeyInfo subjectPublicKeyInfo = (SubjectPublicKeyInfo) obj7;
                                            BitString bitString = (BitString) list.get(7);
                                            BitString bitString2 = (BitString) list.get(8);
                                            Object obj8 = list.get(9);
                                            if (obj8 != null) {
                                                return new TbsCertificate(longValue, bigInteger, algorithmIdentifier, list2, validity, list3, subjectPublicKeyInfo, bitString, bitString2, (List) obj8);
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.tls.internal.der.Extension>");
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.SubjectPublicKeyInfo");
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<okhttp3.tls.internal.der.AttributeTypeAndValue>>");
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Pair<*, *>");
                            }
                            throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.Validity");
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<okhttp3.tls.internal.der.AttributeTypeAndValue>>");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Pair<*, *>");
                }
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.AlgorithmIdentifier");
            }
            throw new NullPointerException("null cannot be cast to non-null type java.math.BigInteger");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }
}
