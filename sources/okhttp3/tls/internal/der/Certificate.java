package okhttp3.tls.internal.der;

import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;

/* compiled from: certificates.kt */
public final class Certificate {
    private final AlgorithmIdentifier signatureAlgorithm;
    private final BitString signatureValue;
    private final TbsCertificate tbsCertificate;

    public static /* synthetic */ Certificate copy$default(Certificate certificate, TbsCertificate tbsCertificate2, AlgorithmIdentifier algorithmIdentifier, BitString bitString, int i, Object obj) {
        if ((i & 1) != 0) {
            tbsCertificate2 = certificate.tbsCertificate;
        }
        if ((i & 2) != 0) {
            algorithmIdentifier = certificate.signatureAlgorithm;
        }
        if ((i & 4) != 0) {
            bitString = certificate.signatureValue;
        }
        return certificate.copy(tbsCertificate2, algorithmIdentifier, bitString);
    }

    public final TbsCertificate component1() {
        return this.tbsCertificate;
    }

    public final AlgorithmIdentifier component2() {
        return this.signatureAlgorithm;
    }

    public final BitString component3() {
        return this.signatureValue;
    }

    public final Certificate copy(TbsCertificate tbsCertificate2, AlgorithmIdentifier algorithmIdentifier, BitString bitString) {
        Intrinsics.checkNotNullParameter(tbsCertificate2, "tbsCertificate");
        Intrinsics.checkNotNullParameter(algorithmIdentifier, "signatureAlgorithm");
        Intrinsics.checkNotNullParameter(bitString, "signatureValue");
        return new Certificate(tbsCertificate2, algorithmIdentifier, bitString);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Certificate)) {
            return false;
        }
        Certificate certificate = (Certificate) obj;
        return Intrinsics.areEqual(this.tbsCertificate, certificate.tbsCertificate) && Intrinsics.areEqual(this.signatureAlgorithm, certificate.signatureAlgorithm) && Intrinsics.areEqual(this.signatureValue, certificate.signatureValue);
    }

    public int hashCode() {
        return (((this.tbsCertificate.hashCode() * 31) + this.signatureAlgorithm.hashCode()) * 31) + this.signatureValue.hashCode();
    }

    public String toString() {
        return "Certificate(tbsCertificate=" + this.tbsCertificate + ", signatureAlgorithm=" + this.signatureAlgorithm + ", signatureValue=" + this.signatureValue + ')';
    }

    public Certificate(TbsCertificate tbsCertificate2, AlgorithmIdentifier algorithmIdentifier, BitString bitString) {
        Intrinsics.checkNotNullParameter(tbsCertificate2, "tbsCertificate");
        Intrinsics.checkNotNullParameter(algorithmIdentifier, "signatureAlgorithm");
        Intrinsics.checkNotNullParameter(bitString, "signatureValue");
        this.tbsCertificate = tbsCertificate2;
        this.signatureAlgorithm = algorithmIdentifier;
        this.signatureValue = bitString;
    }

    public final TbsCertificate getTbsCertificate() {
        return this.tbsCertificate;
    }

    public final AlgorithmIdentifier getSignatureAlgorithm() {
        return this.signatureAlgorithm;
    }

    public final BitString getSignatureValue() {
        return this.signatureValue;
    }

    public final Object getCommonName() {
        Object obj;
        Iterator it = CollectionsKt__IterablesKt.flatten(this.tbsCertificate.getSubject()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((AttributeTypeAndValue) obj).getType(), ObjectIdentifiers.commonName)) {
                break;
            }
        }
        AttributeTypeAndValue attributeTypeAndValue = (AttributeTypeAndValue) obj;
        if (attributeTypeAndValue == null) {
            return null;
        }
        return attributeTypeAndValue.getValue();
    }

    public final Object getOrganizationalUnitName() {
        Object obj;
        Iterator it = CollectionsKt__IterablesKt.flatten(this.tbsCertificate.getSubject()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((AttributeTypeAndValue) obj).getType(), ObjectIdentifiers.organizationalUnitName)) {
                break;
            }
        }
        AttributeTypeAndValue attributeTypeAndValue = (AttributeTypeAndValue) obj;
        if (attributeTypeAndValue == null) {
            return null;
        }
        return attributeTypeAndValue.getValue();
    }

    public final Extension getSubjectAlternativeNames() {
        T t;
        Iterator<T> it = this.tbsCertificate.getExtensions().iterator();
        while (true) {
            if (!it.hasNext()) {
                t = null;
                break;
            }
            t = it.next();
            if (Intrinsics.areEqual(((Extension) t).getId(), ObjectIdentifiers.subjectAlternativeName)) {
                break;
            }
        }
        return (Extension) t;
    }

    public final Extension getBasicConstraints() {
        for (Extension extension : this.tbsCertificate.getExtensions()) {
            if (Intrinsics.areEqual(extension.getId(), ObjectIdentifiers.basicConstraints)) {
                return extension;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final boolean checkSignature(PublicKey publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "issuer");
        ByteString der = CertificateAdapters.INSTANCE.getTbsCertificate$okhttp_tls().toDer(this.tbsCertificate);
        Signature instance = Signature.getInstance(this.tbsCertificate.getSignatureAlgorithmName());
        instance.initVerify(publicKey);
        instance.update(der.toByteArray());
        return instance.verify(getSignatureValue().getByteString().toByteArray());
    }

    public final X509Certificate toX509Certificate() {
        try {
            Collection<? extends java.security.cert.Certificate> generateCertificates = CertificateFactory.getInstance("X.509").generateCertificates(new Buffer().write(CertificateAdapters.INSTANCE.getCertificate$okhttp_tls().toDer(this)).inputStream());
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
}
