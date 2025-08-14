package statusgo;

import go.Seq;
import java.util.Arrays;

public final class FleetDescription implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getDefaultFleet();

    public final native void setDefaultFleet(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    FleetDescription(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public FleetDescription() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof FleetDescription)) {
            return false;
        }
        String defaultFleet = getDefaultFleet();
        String defaultFleet2 = ((FleetDescription) obj).getDefaultFleet();
        if (defaultFleet == null) {
            if (defaultFleet2 != null) {
                return false;
            }
            return true;
        } else if (!defaultFleet.equals(defaultFleet2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getDefaultFleet()});
    }

    public String toString() {
        return "FleetDescription" + "{" + "DefaultFleet:" + getDefaultFleet() + "," + "}";
    }
}
