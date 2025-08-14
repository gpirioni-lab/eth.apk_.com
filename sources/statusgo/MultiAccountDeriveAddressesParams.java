package statusgo;

import go.Seq;
import java.util.Arrays;

public final class MultiAccountDeriveAddressesParams implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getAccountID();

    public final native void setAccountID(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    MultiAccountDeriveAddressesParams(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public MultiAccountDeriveAddressesParams() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiAccountDeriveAddressesParams)) {
            return false;
        }
        String accountID = getAccountID();
        String accountID2 = ((MultiAccountDeriveAddressesParams) obj).getAccountID();
        if (accountID == null) {
            if (accountID2 != null) {
                return false;
            }
            return true;
        } else if (!accountID.equals(accountID2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getAccountID()});
    }

    public String toString() {
        return "MultiAccountDeriveAddressesParams" + "{" + "AccountID:" + getAccountID() + "," + "}";
    }
}
