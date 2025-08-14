package statusgo;

import go.Seq;
import java.util.Arrays;

public final class MultiAccountLoadAccountParams implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getAddress();

    public final native String getPassword();

    public final native void setAddress(String str);

    public final native void setPassword(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    MultiAccountLoadAccountParams(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public MultiAccountLoadAccountParams() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiAccountLoadAccountParams)) {
            return false;
        }
        MultiAccountLoadAccountParams multiAccountLoadAccountParams = (MultiAccountLoadAccountParams) obj;
        String address = getAddress();
        String address2 = multiAccountLoadAccountParams.getAddress();
        if (address == null) {
            if (address2 != null) {
                return false;
            }
        } else if (!address.equals(address2)) {
            return false;
        }
        String password = getPassword();
        String password2 = multiAccountLoadAccountParams.getPassword();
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
        return Arrays.hashCode(new Object[]{getAddress(), getPassword()});
    }

    public String toString() {
        return "MultiAccountLoadAccountParams" + "{" + "Address:" + getAddress() + "," + "Password:" + getPassword() + "," + "}";
    }
}
