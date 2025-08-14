package statusgo;

import go.Seq;
import java.util.Arrays;

public final class MultiAccountGenerateAndDeriveAddressesParams implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    MultiAccountGenerateAndDeriveAddressesParams(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public MultiAccountGenerateAndDeriveAddressesParams() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiAccountGenerateAndDeriveAddressesParams)) {
            return false;
        }
        MultiAccountGenerateAndDeriveAddressesParams multiAccountGenerateAndDeriveAddressesParams = (MultiAccountGenerateAndDeriveAddressesParams) obj;
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[0]);
    }

    public String toString() {
        return "MultiAccountGenerateAndDeriveAddressesParams" + "{" + "}";
    }
}
