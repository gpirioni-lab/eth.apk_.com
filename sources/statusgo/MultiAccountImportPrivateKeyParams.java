package statusgo;

import go.Seq;
import java.util.Arrays;

public final class MultiAccountImportPrivateKeyParams implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getPrivateKey();

    public final native void setPrivateKey(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    MultiAccountImportPrivateKeyParams(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public MultiAccountImportPrivateKeyParams() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiAccountImportPrivateKeyParams)) {
            return false;
        }
        String privateKey = getPrivateKey();
        String privateKey2 = ((MultiAccountImportPrivateKeyParams) obj).getPrivateKey();
        if (privateKey == null) {
            if (privateKey2 != null) {
                return false;
            }
            return true;
        } else if (!privateKey.equals(privateKey2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getPrivateKey()});
    }

    public String toString() {
        return "MultiAccountImportPrivateKeyParams" + "{" + "PrivateKey:" + getPrivateKey() + "," + "}";
    }
}
