package okhttp3.tls.internal.der;

/* compiled from: certificates.kt */
public final class Validity {
    private final long notAfter;
    private final long notBefore;

    public static /* synthetic */ Validity copy$default(Validity validity, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = validity.notBefore;
        }
        if ((i & 2) != 0) {
            j2 = validity.notAfter;
        }
        return validity.copy(j, j2);
    }

    public final long component1() {
        return this.notBefore;
    }

    public final long component2() {
        return this.notAfter;
    }

    public final Validity copy(long j, long j2) {
        return new Validity(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Validity)) {
            return false;
        }
        Validity validity = (Validity) obj;
        return this.notBefore == validity.notBefore && this.notAfter == validity.notAfter;
    }

    public String toString() {
        return "Validity(notBefore=" + this.notBefore + ", notAfter=" + this.notAfter + ')';
    }

    public Validity(long j, long j2) {
        this.notBefore = j;
        this.notAfter = j2;
    }

    public final long getNotBefore() {
        return this.notBefore;
    }

    public final long getNotAfter() {
        return this.notAfter;
    }

    public int hashCode() {
        return ((0 + ((int) this.notBefore)) * 31) + ((int) this.notAfter);
    }
}
