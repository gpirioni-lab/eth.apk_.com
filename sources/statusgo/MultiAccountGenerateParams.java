package statusgo;

import go.Seq;
import java.util.Arrays;

public final class MultiAccountGenerateParams implements Seq.Proxy {
    private final int refnum;

    private static native int __New();

    public final native String getBip39Passphrase();

    public final native long getMnemonicPhraseLength();

    public final native long getN();

    public final native void setBip39Passphrase(String str);

    public final native void setMnemonicPhraseLength(long j);

    public final native void setN(long j);

    static {
        Statusgo.touch();
    }

    public final int incRefnum() {
        Seq.incGoRef(this.refnum, this);
        return this.refnum;
    }

    MultiAccountGenerateParams(int i) {
        this.refnum = i;
        Seq.trackGoRef(i, this);
    }

    public MultiAccountGenerateParams() {
        int __New = __New();
        this.refnum = __New;
        Seq.trackGoRef(__New, this);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MultiAccountGenerateParams)) {
            return false;
        }
        MultiAccountGenerateParams multiAccountGenerateParams = (MultiAccountGenerateParams) obj;
        if (getN() != multiAccountGenerateParams.getN() || getMnemonicPhraseLength() != multiAccountGenerateParams.getMnemonicPhraseLength()) {
            return false;
        }
        String bip39Passphrase = getBip39Passphrase();
        String bip39Passphrase2 = multiAccountGenerateParams.getBip39Passphrase();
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
        return Arrays.hashCode(new Object[]{Long.valueOf(getN()), Long.valueOf(getMnemonicPhraseLength()), getBip39Passphrase()});
    }

    public String toString() {
        return "MultiAccountGenerateParams" + "{" + "N:" + getN() + "," + "MnemonicPhraseLength:" + getMnemonicPhraseLength() + "," + "Bip39Passphrase:" + getBip39Passphrase() + "," + "}";
    }
}
