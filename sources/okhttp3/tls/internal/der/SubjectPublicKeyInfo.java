package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: certificates.kt */
public final class SubjectPublicKeyInfo {
    private final AlgorithmIdentifier algorithm;
    private final BitString subjectPublicKey;

    public static /* synthetic */ SubjectPublicKeyInfo copy$default(SubjectPublicKeyInfo subjectPublicKeyInfo, AlgorithmIdentifier algorithmIdentifier, BitString bitString, int i, Object obj) {
        if ((i & 1) != 0) {
            algorithmIdentifier = subjectPublicKeyInfo.algorithm;
        }
        if ((i & 2) != 0) {
            bitString = subjectPublicKeyInfo.subjectPublicKey;
        }
        return subjectPublicKeyInfo.copy(algorithmIdentifier, bitString);
    }

    public final AlgorithmIdentifier component1() {
        return this.algorithm;
    }

    public final BitString component2() {
        return this.subjectPublicKey;
    }

    public final SubjectPublicKeyInfo copy(AlgorithmIdentifier algorithmIdentifier, BitString bitString) {
        Intrinsics.checkNotNullParameter(algorithmIdentifier, "algorithm");
        Intrinsics.checkNotNullParameter(bitString, "subjectPublicKey");
        return new SubjectPublicKeyInfo(algorithmIdentifier, bitString);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubjectPublicKeyInfo)) {
            return false;
        }
        SubjectPublicKeyInfo subjectPublicKeyInfo = (SubjectPublicKeyInfo) obj;
        return Intrinsics.areEqual(this.algorithm, subjectPublicKeyInfo.algorithm) && Intrinsics.areEqual(this.subjectPublicKey, subjectPublicKeyInfo.subjectPublicKey);
    }

    public int hashCode() {
        return (this.algorithm.hashCode() * 31) + this.subjectPublicKey.hashCode();
    }

    public String toString() {
        return "SubjectPublicKeyInfo(algorithm=" + this.algorithm + ", subjectPublicKey=" + this.subjectPublicKey + ')';
    }

    public SubjectPublicKeyInfo(AlgorithmIdentifier algorithmIdentifier, BitString bitString) {
        Intrinsics.checkNotNullParameter(algorithmIdentifier, "algorithm");
        Intrinsics.checkNotNullParameter(bitString, "subjectPublicKey");
        this.algorithm = algorithmIdentifier;
        this.subjectPublicKey = bitString;
    }

    public final AlgorithmIdentifier getAlgorithm() {
        return this.algorithm;
    }

    public final BitString getSubjectPublicKey() {
        return this.subjectPublicKey;
    }
}
