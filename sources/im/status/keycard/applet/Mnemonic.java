package im.status.keycard.applet;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class Mnemonic {
    private short[] indexes;
    private String[] wordlist;

    public Mnemonic(byte[] bArr) {
        this.indexes = new short[(bArr.length / 2)];
        int i = 0;
        while (true) {
            short[] sArr = this.indexes;
            if (i < sArr.length) {
                int i2 = i * 2;
                sArr[i] = (short) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
                i++;
            } else {
                return;
            }
        }
    }

    public void setWordlist(String[] strArr) {
        if (strArr.length == 2048) {
            this.wordlist = strArr;
            return;
        }
        throw new IllegalArgumentException("The list must contain exactly 2048 entries");
    }

    public String[] getWords() {
        if (this.wordlist != null) {
            String[] strArr = new String[this.indexes.length];
            int i = 0;
            while (true) {
                short[] sArr = this.indexes;
                if (i >= sArr.length) {
                    return strArr;
                }
                strArr[i] = this.wordlist[sArr[i]];
                i++;
            }
        } else {
            throw new IllegalStateException("The wordlist must be set first");
        }
    }

    public String toMnemonicPhrase() {
        return join(" ", getWords());
    }

    public static byte[] toBinarySeed(String str, String str2) {
        try {
            SecretKeyFactory instance = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512", BouncyCastleProvider.PROVIDER_NAME);
            char[] charArray = str.toCharArray();
            return instance.generateSecret(new PBEKeySpec(charArray, ("mnemonic" + str2).getBytes(), 2048, 512)).getEncoded();
        } catch (Exception e) {
            throw new RuntimeException("Is Bouncycastle correctly initialized?", e);
        }
    }

    private String join(String str, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str2 : strArr) {
            if (z) {
                z = false;
            } else {
                sb.append(str);
            }
            sb.append(str2);
        }
        return sb.toString();
    }
}
