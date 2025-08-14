package im.status.keycard.applet;

import java.util.Arrays;
import org.bouncycastle.util.encoders.Base64;

public class Pairing {
    private byte pairingIndex;
    private byte[] pairingKey;

    public Pairing(byte[] bArr, byte b) {
        this.pairingKey = bArr;
        this.pairingIndex = b;
    }

    public Pairing(byte[] bArr) {
        this.pairingIndex = bArr[0];
        this.pairingKey = Arrays.copyOfRange(bArr, 1, bArr.length);
    }

    public Pairing(String str) {
        this(Base64.decode(str));
    }

    public byte[] getPairingKey() {
        return this.pairingKey;
    }

    public byte getPairingIndex() {
        return this.pairingIndex;
    }

    public byte[] toByteArray() {
        byte[] bArr = this.pairingKey;
        byte[] bArr2 = new byte[(bArr.length + 1)];
        bArr2[0] = this.pairingIndex;
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        return bArr2;
    }

    public String toBase64() {
        return Base64.toBase64String(toByteArray());
    }
}
