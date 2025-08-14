package okhttp3.tls;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import okio.Buffer;
import okio.ByteString;

/* compiled from: Certificates.kt */
public final class Certificates {
    public static final X509Certificate decodeCertificatePem(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Collection<? extends Certificate> generateCertificates = CertificateFactory.getInstance("X.509").generateCertificates(new Buffer().writeUtf8(str).inputStream());
            Intrinsics.checkNotNullExpressionValue(generateCertificates, "certificates");
            Object single = CollectionsKt___CollectionsKt.single((Iterable) generateCertificates);
            if (single != null) {
                return (X509Certificate) single;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("failed to decode certificate", e);
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException("failed to decode certificate", e2);
        } catch (GeneralSecurityException e3) {
            throw new IllegalArgumentException("failed to decode certificate", e3);
        }
    }

    public static final String certificatePem(X509Certificate x509Certificate) {
        Intrinsics.checkNotNullParameter(x509Certificate, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("-----BEGIN CERTIFICATE-----\n");
        ByteString.Companion companion = ByteString.Companion;
        byte[] encoded = x509Certificate.getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "encoded");
        encodeBase64Lines(sb, ByteString.Companion.of$default(companion, encoded, 0, 0, 3, (Object) null));
        sb.append("-----END CERTIFICATE-----\n");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public static final void encodeBase64Lines(StringBuilder sb, ByteString byteString) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "data");
        String base64 = byteString.base64();
        IntProgression step = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, base64.length()), 64);
        int first = step.getFirst();
        int last = step.getLast();
        int step2 = step.getStep();
        if ((step2 > 0 && first <= last) || (step2 < 0 && last <= first)) {
            while (true) {
                int i = first + step2;
                sb.append(base64, first, Math.min(first + 64, base64.length()));
                sb.append(10);
                if (first != last) {
                    first = i;
                } else {
                    return;
                }
            }
        }
    }
}
