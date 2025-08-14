package statusgo;

import go.Seq;
import java.util.Arrays;

public final class GetPasswordStrengthRequest implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getPassword();

    public final native void setPassword(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    GetPasswordStrengthRequest(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public GetPasswordStrengthRequest() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GetPasswordStrengthRequest)) {
            return false;
        }
        String password = getPassword();
        String password2 = ((GetPasswordStrengthRequest) obj).getPassword();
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
        return Arrays.hashCode(new Object[]{getPassword()});
    }

    public String toString() {
        return "GetPasswordStrengthRequest" + "{" + "Password:" + getPassword() + "," + "}";
    }
}
