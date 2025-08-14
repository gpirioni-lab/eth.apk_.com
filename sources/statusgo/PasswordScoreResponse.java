package statusgo;

import go.Seq;
import java.util.Arrays;

public final class PasswordScoreResponse implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native long getScore();

    public final native void setScore(long j);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    PasswordScoreResponse(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public PasswordScoreResponse() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof PasswordScoreResponse) || getScore() != ((PasswordScoreResponse) obj).getScore()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(getScore())});
    }

    public String toString() {
        return "PasswordScoreResponse" + "{" + "Score:" + getScore() + "," + "}";
    }
}
