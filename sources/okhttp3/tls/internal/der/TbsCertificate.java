package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: certificates.kt */
public final class TbsCertificate {
    private final List<Extension> extensions;
    private final List<List<AttributeTypeAndValue>> issuer;
    private final BitString issuerUniqueID;
    private final BigInteger serialNumber;
    private final AlgorithmIdentifier signature;
    private final List<List<AttributeTypeAndValue>> subject;
    private final SubjectPublicKeyInfo subjectPublicKeyInfo;
    private final BitString subjectUniqueID;
    private final Validity validity;
    private final long version;

    public static /* synthetic */ TbsCertificate copy$default(TbsCertificate tbsCertificate, long j, BigInteger bigInteger, AlgorithmIdentifier algorithmIdentifier, List list, Validity validity2, List list2, SubjectPublicKeyInfo subjectPublicKeyInfo2, BitString bitString, BitString bitString2, List list3, int i, Object obj) {
        TbsCertificate tbsCertificate2 = tbsCertificate;
        int i2 = i;
        return tbsCertificate.copy((i2 & 1) != 0 ? tbsCertificate2.version : j, (i2 & 2) != 0 ? tbsCertificate2.serialNumber : bigInteger, (i2 & 4) != 0 ? tbsCertificate2.signature : algorithmIdentifier, (i2 & 8) != 0 ? tbsCertificate2.issuer : list, (i2 & 16) != 0 ? tbsCertificate2.validity : validity2, (i2 & 32) != 0 ? tbsCertificate2.subject : list2, (i2 & 64) != 0 ? tbsCertificate2.subjectPublicKeyInfo : subjectPublicKeyInfo2, (i2 & 128) != 0 ? tbsCertificate2.issuerUniqueID : bitString, (i2 & 256) != 0 ? tbsCertificate2.subjectUniqueID : bitString2, (i2 & 512) != 0 ? tbsCertificate2.extensions : list3);
    }

    public final long component1() {
        return this.version;
    }

    public final List<Extension> component10() {
        return this.extensions;
    }

    public final BigInteger component2() {
        return this.serialNumber;
    }

    public final AlgorithmIdentifier component3() {
        return this.signature;
    }

    public final List<List<AttributeTypeAndValue>> component4() {
        return this.issuer;
    }

    public final Validity component5() {
        return this.validity;
    }

    public final List<List<AttributeTypeAndValue>> component6() {
        return this.subject;
    }

    public final SubjectPublicKeyInfo component7() {
        return this.subjectPublicKeyInfo;
    }

    public final BitString component8() {
        return this.issuerUniqueID;
    }

    public final BitString component9() {
        return this.subjectUniqueID;
    }

    public final TbsCertificate copy(long j, BigInteger bigInteger, AlgorithmIdentifier algorithmIdentifier, List<? extends List<AttributeTypeAndValue>> list, Validity validity2, List<? extends List<AttributeTypeAndValue>> list2, SubjectPublicKeyInfo subjectPublicKeyInfo2, BitString bitString, BitString bitString2, List<Extension> list3) {
        BigInteger bigInteger2 = bigInteger;
        Intrinsics.checkNotNullParameter(bigInteger2, "serialNumber");
        AlgorithmIdentifier algorithmIdentifier2 = algorithmIdentifier;
        Intrinsics.checkNotNullParameter(algorithmIdentifier2, "signature");
        List<? extends List<AttributeTypeAndValue>> list4 = list;
        Intrinsics.checkNotNullParameter(list4, "issuer");
        Validity validity3 = validity2;
        Intrinsics.checkNotNullParameter(validity3, "validity");
        List<? extends List<AttributeTypeAndValue>> list5 = list2;
        Intrinsics.checkNotNullParameter(list5, "subject");
        SubjectPublicKeyInfo subjectPublicKeyInfo3 = subjectPublicKeyInfo2;
        Intrinsics.checkNotNullParameter(subjectPublicKeyInfo3, "subjectPublicKeyInfo");
        List<Extension> list6 = list3;
        Intrinsics.checkNotNullParameter(list6, "extensions");
        return new TbsCertificate(j, bigInteger2, algorithmIdentifier2, list4, validity3, list5, subjectPublicKeyInfo3, bitString, bitString2, list6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TbsCertificate)) {
            return false;
        }
        TbsCertificate tbsCertificate = (TbsCertificate) obj;
        return this.version == tbsCertificate.version && Intrinsics.areEqual(this.serialNumber, tbsCertificate.serialNumber) && Intrinsics.areEqual(this.signature, tbsCertificate.signature) && Intrinsics.areEqual(this.issuer, tbsCertificate.issuer) && Intrinsics.areEqual(this.validity, tbsCertificate.validity) && Intrinsics.areEqual(this.subject, tbsCertificate.subject) && Intrinsics.areEqual(this.subjectPublicKeyInfo, tbsCertificate.subjectPublicKeyInfo) && Intrinsics.areEqual(this.issuerUniqueID, tbsCertificate.issuerUniqueID) && Intrinsics.areEqual(this.subjectUniqueID, tbsCertificate.subjectUniqueID) && Intrinsics.areEqual(this.extensions, tbsCertificate.extensions);
    }

    public String toString() {
        return "TbsCertificate(version=" + this.version + ", serialNumber=" + this.serialNumber + ", signature=" + this.signature + ", issuer=" + this.issuer + ", validity=" + this.validity + ", subject=" + this.subject + ", subjectPublicKeyInfo=" + this.subjectPublicKeyInfo + ", issuerUniqueID=" + this.issuerUniqueID + ", subjectUniqueID=" + this.subjectUniqueID + ", extensions=" + this.extensions + ')';
    }

    public TbsCertificate(long j, BigInteger bigInteger, AlgorithmIdentifier algorithmIdentifier, List<? extends List<AttributeTypeAndValue>> list, Validity validity2, List<? extends List<AttributeTypeAndValue>> list2, SubjectPublicKeyInfo subjectPublicKeyInfo2, BitString bitString, BitString bitString2, List<Extension> list3) {
        Intrinsics.checkNotNullParameter(bigInteger, "serialNumber");
        Intrinsics.checkNotNullParameter(algorithmIdentifier, "signature");
        Intrinsics.checkNotNullParameter(list, "issuer");
        Intrinsics.checkNotNullParameter(validity2, "validity");
        Intrinsics.checkNotNullParameter(list2, "subject");
        Intrinsics.checkNotNullParameter(subjectPublicKeyInfo2, "subjectPublicKeyInfo");
        Intrinsics.checkNotNullParameter(list3, "extensions");
        this.version = j;
        this.serialNumber = bigInteger;
        this.signature = algorithmIdentifier;
        this.issuer = list;
        this.validity = validity2;
        this.subject = list2;
        this.subjectPublicKeyInfo = subjectPublicKeyInfo2;
        this.issuerUniqueID = bitString;
        this.subjectUniqueID = bitString2;
        this.extensions = list3;
    }

    public final long getVersion() {
        return this.version;
    }

    public final BigInteger getSerialNumber() {
        return this.serialNumber;
    }

    public final AlgorithmIdentifier getSignature() {
        return this.signature;
    }

    public final List<List<AttributeTypeAndValue>> getIssuer() {
        return this.issuer;
    }

    public final Validity getValidity() {
        return this.validity;
    }

    public final List<List<AttributeTypeAndValue>> getSubject() {
        return this.subject;
    }

    public final SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
        return this.subjectPublicKeyInfo;
    }

    public final BitString getIssuerUniqueID() {
        return this.issuerUniqueID;
    }

    public final BitString getSubjectUniqueID() {
        return this.subjectUniqueID;
    }

    public final List<Extension> getExtensions() {
        return this.extensions;
    }

    public final String getSignatureAlgorithmName() {
        String algorithm = this.signature.getAlgorithm();
        if (Intrinsics.areEqual(algorithm, ObjectIdentifiers.sha256WithRSAEncryption)) {
            return "SHA256WithRSA";
        }
        if (Intrinsics.areEqual(algorithm, ObjectIdentifiers.sha256withEcdsa)) {
            return "SHA256withECDSA";
        }
        throw new IllegalStateException(Intrinsics.stringPlus("unexpected signature algorithm: ", this.signature.getAlgorithm()).toString());
    }

    public int hashCode() {
        int i = 0;
        int hashCode = (((((((((((((((int) this.version) + 0) * 31) + this.serialNumber.hashCode()) * 31) + this.signature.hashCode()) * 31) + this.issuer.hashCode()) * 31) + this.validity.hashCode()) * 31) + this.subject.hashCode()) * 31) + this.subjectPublicKeyInfo.hashCode()) * 31;
        BitString bitString = this.issuerUniqueID;
        int hashCode2 = (hashCode + (bitString == null ? 0 : bitString.hashCode())) * 31;
        BitString bitString2 = this.subjectUniqueID;
        if (bitString2 != null) {
            i = bitString2.hashCode();
        }
        return ((hashCode2 + i) * 31) + this.extensions.hashCode();
    }
}
