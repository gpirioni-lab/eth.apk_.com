package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* compiled from: certificates.kt */
public final class PrivateKeyInfo {
    private final AlgorithmIdentifier algorithmIdentifier;
    private final ByteString privateKey;
    private final long version;

    public static /* synthetic */ PrivateKeyInfo copy$default(PrivateKeyInfo privateKeyInfo, long j, AlgorithmIdentifier algorithmIdentifier2, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            j = privateKeyInfo.version;
        }
        if ((i & 2) != 0) {
            algorithmIdentifier2 = privateKeyInfo.algorithmIdentifier;
        }
        if ((i & 4) != 0) {
            byteString = privateKeyInfo.privateKey;
        }
        return privateKeyInfo.copy(j, algorithmIdentifier2, byteString);
    }

    public final long component1() {
        return this.version;
    }

    public final AlgorithmIdentifier component2() {
        return this.algorithmIdentifier;
    }

    public final ByteString component3() {
        return this.privateKey;
    }

    public final PrivateKeyInfo copy(long j, AlgorithmIdentifier algorithmIdentifier2, ByteString byteString) {
        Intrinsics.checkNotNullParameter(algorithmIdentifier2, "algorithmIdentifier");
        Intrinsics.checkNotNullParameter(byteString, "privateKey");
        return new PrivateKeyInfo(j, algorithmIdentifier2, byteString);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivateKeyInfo)) {
            return false;
        }
        PrivateKeyInfo privateKeyInfo = (PrivateKeyInfo) obj;
        return this.version == privateKeyInfo.version && Intrinsics.areEqual(this.algorithmIdentifier, privateKeyInfo.algorithmIdentifier) && Intrinsics.areEqual(this.privateKey, privateKeyInfo.privateKey);
    }

    public String toString() {
        return "PrivateKeyInfo(version=" + this.version + ", algorithmIdentifier=" + this.algorithmIdentifier + ", privateKey=" + this.privateKey + ')';
    }

    public PrivateKeyInfo(long j, AlgorithmIdentifier algorithmIdentifier2, ByteString byteString) {
        Intrinsics.checkNotNullParameter(algorithmIdentifier2, "algorithmIdentifier");
        Intrinsics.checkNotNullParameter(byteString, "privateKey");
        this.version = j;
        this.algorithmIdentifier = algorithmIdentifier2;
        this.privateKey = byteString;
    }

    public final long getVersion() {
        return this.version;
    }

    public final AlgorithmIdentifier getAlgorithmIdentifier() {
        return this.algorithmIdentifier;
    }

    public final ByteString getPrivateKey() {
        return this.privateKey;
    }

    public int hashCode() {
        return ((((0 + ((int) this.version)) * 31) + this.algorithmIdentifier.hashCode()) * 31) + this.privateKey.hashCode();
    }
}
