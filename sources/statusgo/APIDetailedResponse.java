package statusgo;

import go.Seq;
import java.util.Arrays;

public final class APIDetailedResponse implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public native String error();

    public final native String getMessage();

    public final native boolean getStatus();

    public final native void setMessage(String str);

    public final native void setStatus(boolean z);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    APIDetailedResponse(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public APIDetailedResponse() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof APIDetailedResponse)) {
            return false;
        }
        APIDetailedResponse aPIDetailedResponse = (APIDetailedResponse) obj;
        if (getStatus() != aPIDetailedResponse.getStatus()) {
            return false;
        }
        String message = getMessage();
        String message2 = aPIDetailedResponse.getMessage();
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
        return Arrays.hashCode(new Object[]{Boolean.valueOf(getStatus()), getMessage()});
    }

    public String toString() {
        return "APIDetailedResponse" + "{" + "Status:" + getStatus() + "," + "Message:" + getMessage() + "," + "}";
    }
}
