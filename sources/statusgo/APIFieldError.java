package statusgo;

import go.Seq;
import java.util.Arrays;

public final class APIFieldError implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public native String error();

    public final native String getParameter();

    public final native void setParameter(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    APIFieldError(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public APIFieldError() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof APIFieldError)) {
            return false;
        }
        String parameter = getParameter();
        String parameter2 = ((APIFieldError) obj).getParameter();
        if (parameter == null) {
            if (parameter2 != null) {
                return false;
            }
            return true;
        } else if (!parameter.equals(parameter2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getParameter()});
    }

    public String toString() {
        return "APIFieldError" + "{" + "Parameter:" + getParameter() + "," + "}";
    }
}
