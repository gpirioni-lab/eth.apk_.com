package statusgo;

import go.Seq;
import java.util.Arrays;

public final class APIKeyUIDResponse implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getKeyUID();

    public final native void setKeyUID(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    APIKeyUIDResponse(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public APIKeyUIDResponse() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof APIKeyUIDResponse)) {
            return false;
        }
        String keyUID = getKeyUID();
        String keyUID2 = ((APIKeyUIDResponse) obj).getKeyUID();
        if (keyUID == null) {
            if (keyUID2 != null) {
                return false;
            }
            return true;
        } else if (!keyUID.equals(keyUID2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getKeyUID()});
    }

    public String toString() {
        return "APIKeyUIDResponse" + "{" + "KeyUID:" + getKeyUID() + "," + "}";
    }
}
