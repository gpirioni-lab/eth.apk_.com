package statusgo;

import go.Seq;
import java.util.Arrays;

public final class APIResponse implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getError();

    public final native void setError(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    APIResponse(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public APIResponse() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof APIResponse)) {
            return false;
        }
        String error = getError();
        String error2 = ((APIResponse) obj).getError();
        if (error == null) {
            if (error2 != null) {
                return false;
            }
            return true;
        } else if (!error.equals(error2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getError()});
    }

    public String toString() {
        return "APIResponse" + "{" + "Error:" + getError() + "," + "}";
    }
}
