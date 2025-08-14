package statusgo;

import go.Seq;
import java.util.Arrays;

public final class MultiAccountImportMnemonicParams implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getBip39Passphrase();

    public final native String getMnemonicPhrase();

    public final native void setBip39Passphrase(String str);

    public final native void setMnemonicPhrase(String str);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    MultiAccountImportMnemonicParams(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public MultiAccountImportMnemonicParams() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiAccountImportMnemonicParams)) {
            return false;
        }
        MultiAccountImportMnemonicParams multiAccountImportMnemonicParams = (MultiAccountImportMnemonicParams) obj;
        String mnemonicPhrase = getMnemonicPhrase();
        String mnemonicPhrase2 = multiAccountImportMnemonicParams.getMnemonicPhrase();
        if (mnemonicPhrase == null) {
            if (mnemonicPhrase2 != null) {
                return false;
            }
        } else if (!mnemonicPhrase.equals(mnemonicPhrase2)) {
            return false;
        }
        String bip39Passphrase = getBip39Passphrase();
        String bip39Passphrase2 = multiAccountImportMnemonicParams.getBip39Passphrase();
        if (bip39Passphrase == null) {
            if (bip39Passphrase2 != null) {
                return false;
            }
            return true;
        } else if (!bip39Passphrase.equals(bip39Passphrase2)) {
            return false;
        } else {
            return true;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getMnemonicPhrase(), getBip39Passphrase()});
    }

    public String toString() {
        return "MultiAccountImportMnemonicParams" + "{" + "MnemonicPhrase:" + getMnemonicPhrase() + "," + "Bip39Passphrase:" + getBip39Passphrase() + "," + "}";
    }
}
