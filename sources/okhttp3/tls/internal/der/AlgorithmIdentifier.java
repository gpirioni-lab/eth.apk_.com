package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: certificates.kt */
public final class AlgorithmIdentifier {
    private final String algorithm;
    private final Object parameters;

    public static /* synthetic */ AlgorithmIdentifier copy$default(AlgorithmIdentifier algorithmIdentifier, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = algorithmIdentifier.algorithm;
        }
        if ((i & 2) != 0) {
            obj = algorithmIdentifier.parameters;
        }
        return algorithmIdentifier.copy(str, obj);
    }

    public final String component1() {
        return this.algorithm;
    }

    public final Object component2() {
        return this.parameters;
    }

    public final AlgorithmIdentifier copy(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "algorithm");
        return new AlgorithmIdentifier(str, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlgorithmIdentifier)) {
            return false;
        }
        AlgorithmIdentifier algorithmIdentifier = (AlgorithmIdentifier) obj;
        return Intrinsics.areEqual(this.algorithm, algorithmIdentifier.algorithm) && Intrinsics.areEqual(this.parameters, algorithmIdentifier.parameters);
    }

    public int hashCode() {
        int hashCode = this.algorithm.hashCode() * 31;
        Object obj = this.parameters;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "AlgorithmIdentifier(algorithm=" + this.algorithm + ", parameters=" + this.parameters + ')';
    }

    public AlgorithmIdentifier(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "algorithm");
        this.algorithm = str;
        this.parameters = obj;
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final Object getParameters() {
        return this.parameters;
    }
}
