package statusgo;

import go.Seq;
import java.util.Arrays;

public final class APIError implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public native String error();

    public final native String getMessage();

    public final native void setMessage(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    APIError(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public APIError() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof APIError)) {
            return false;
        }
        String message = getMessage();
        String message2 = ((APIError) obj).getMessage();
        if (message == null) {
            if (message2 != null) {
                return false;
            }
            return true;
        } else if (!message.equals(message2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getMessage()});
    }

    public String toString() {
        return "APIError" + "{" + "Message:" + getMessage() + "," + "}";
    }
}
