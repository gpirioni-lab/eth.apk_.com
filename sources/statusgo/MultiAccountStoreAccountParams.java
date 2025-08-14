package statusgo;

import go.Seq;
import java.util.Arrays;

public final class MultiAccountStoreAccountParams implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getAccountID();

    public final native String getPassword();

    public final native void setAccountID(String str);

    public final native void setPassword(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    MultiAccountStoreAccountParams(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public MultiAccountStoreAccountParams() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiAccountStoreAccountParams)) {
            return false;
        }
        MultiAccountStoreAccountParams multiAccountStoreAccountParams = (MultiAccountStoreAccountParams) obj;
        String accountID = getAccountID();
        String accountID2 = multiAccountStoreAccountParams.getAccountID();
        if (accountID == null) {
            if (accountID2 != null) {
                return false;
            }
        } else if (!accountID.equals(accountID2)) {
            return false;
        }
        String password = getPassword();
        String password2 = multiAccountStoreAccountParams.getPassword();
        if (password == null) {
            if (password2 != null) {
                return false;
            }
            return true;
        } else if (!password.equals(password2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getAccountID(), getPassword()});
    }

    public String toString() {
        return "MultiAccountStoreAccountParams" + "{" + "AccountID:" + getAccountID() + "," + "Password:" + getPassword() + "," + "}";
    }
}
