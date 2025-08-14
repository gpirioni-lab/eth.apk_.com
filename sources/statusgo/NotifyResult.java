package statusgo;

import go.Seq;
import java.util.Arrays;

public final class NotifyResult implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getError();

    public final native boolean getStatus();

    public final native void setError(String str);

    public final native void setStatus(boolean z);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    NotifyResult(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public NotifyResult() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof NotifyResult)) {
            return false;
        }
        NotifyResult notifyResult = (NotifyResult) obj;
        if (getStatus() != notifyResult.getStatus()) {
            return false;
        }
        String error = getError();
        String error2 = notifyResult.getError();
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
        return Arrays.hashCode(new Object[]{Boolean.valueOf(getStatus()), getError()});
    }

    public String toString() {
        return "NotifyResult" + "{" + "Status:" + getStatus() + "," + "Error:" + getError() + "," + "}";
    }
}
