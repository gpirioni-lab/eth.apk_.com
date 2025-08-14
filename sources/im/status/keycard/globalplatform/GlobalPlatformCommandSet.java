package im.status.keycard.globalplatform;

import im.status.keycard.applet.Identifiers;
import im.status.keycard.io.APDUCommand;
import im.status.keycard.io.APDUException;
import im.status.keycard.io.APDUResponse;
import im.status.keycard.io.CardChannel;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import org.bouncycastle.crypto.tls.CipherSuite;
import org.bouncycastle.util.encoders.Hex;

public class GlobalPlatformCommandSet {
    private final CardChannel apduChannel;
    private SCP02Keys cardKeys;
    private final byte[] developmentKey;
    private final byte[] gpDefaultKey;
    private final SCP02Keys gpDefaultKeys;
    private SecureChannel secureChannel;
    private Session session;

    public GlobalPlatformCommandSet(CardChannel cardChannel) {
        byte[] decode = Hex.decode("404142434445464748494a4b4c4d4e4f");
        this.gpDefaultKey = decode;
        this.gpDefaultKeys = new SCP02Keys(decode, decode, decode);
        byte[] decode2 = Hex.decode("c212e073ff8b4bbfaff4de8ab655221f");
        this.developmentKey = decode2;
        this.apduChannel = cardChannel;
        setCardKeys(decode2);
    }

    public void setCardKeys(byte[] bArr) {
        setCardKeys(bArr, bArr, bArr);
    }

    public void setCardKeys(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.cardKeys = new SCP02Keys(bArr, bArr2, bArr3);
    }

    public APDUResponse select() {
        return this.apduChannel.send(new APDUCommand(0, -92, 4, 0, new byte[0]));
    }

    public APDUResponse initializeUpdate(byte[] bArr) {
        APDUResponse send = this.apduChannel.send(new APDUCommand(128, 80, 0, 0, bArr, true));
        if (send.isOK()) {
            try {
                this.session = SecureChannel.verifyChallenge(bArr, this.cardKeys, send);
            } catch (APDUException unused) {
                Session verifyChallenge = SecureChannel.verifyChallenge(bArr, this.gpDefaultKeys, send);
                this.session = verifyChallenge;
                verifyChallenge.markAsUsingFallbackKeys();
            }
            this.secureChannel = new SecureChannel(this.apduChannel, this.session.getKeys());
        }
        return send;
    }

    public APDUResponse externalAuthenticate(byte[] bArr) {
        byte[] cardChallenge = this.session.getCardChallenge();
        byte[] bArr2 = new byte[(cardChallenge.length + bArr.length)];
        System.arraycopy(cardChallenge, 0, bArr2, 0, cardChallenge.length);
        System.arraycopy(bArr, 0, bArr2, cardChallenge.length, bArr.length);
        return this.secureChannel.send(new APDUCommand(CipherSuite.TLS_RSA_WITH_CAMELLIA_256_CBC_SHA, -126, 1, 0, Crypto.mac3des(this.session.getKeys().encKeyData, Crypto.appendDESPadding(bArr2), Crypto.NullBytes8)));
    }

    public void openSecureChannel() {
        openSecureChannel(true);
    }

    public void openSecureChannel(boolean z) {
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        initializeUpdate(bArr).checkOK();
        externalAuthenticate(bArr).checkOK();
        if (this.session.usesFallbackKeys() && z) {
            putSCP02Keys(this.cardKeys.getEncKeyData(), this.cardKeys.getMacKeyData(), this.cardKeys.getDekKeyData(), 0, 1).checkOK();
        }
    }

    public APDUResponse putSCP02Keys(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2) {
        if (bArr.length == 16 && bArr2.length == 16 && bArr3.length == 16) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i2);
            writeSCP02Key(byteArrayOutputStream, bArr);
            writeSCP02Key(byteArrayOutputStream, bArr2);
            writeSCP02Key(byteArrayOutputStream, bArr3);
            return this.secureChannel.send(new APDUCommand(CipherSuite.TLS_RSA_WITH_CAMELLIA_256_CBC_SHA, -40, i, 129, byteArrayOutputStream.toByteArray()));
        }
        throw new IllegalArgumentException("All keys must be 16-byte 3DES keys");
    }

    private void writeSCP02Key(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr) {
        byte[] ecb3des = Crypto.ecb3des(this.session.getKeys().getDekKeyData(), bArr);
        byte[] kcv3des = Crypto.kcv3des(bArr);
        byteArrayOutputStream.write(128);
        byteArrayOutputStream.write(ecb3des.length);
        byteArrayOutputStream.write(ecb3des);
        byteArrayOutputStream.write(kcv3des.length);
        byteArrayOutputStream.write(kcv3des);
    }

    public APDUResponse deleteKeycardInstance() {
        return delete(Identifiers.getKeycardInstanceAID());
    }

    public APDUResponse delete(byte[] bArr) {
        return delete(bArr, (byte) 0);
    }

    public APDUResponse delete(byte[] bArr, byte b) {
        byte[] bArr2 = new byte[(bArr.length + 2)];
        bArr2[0] = 79;
        bArr2[1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        return this.secureChannel.send(new APDUCommand(128, -28, 0, b, bArr2));
    }

    public APDUResponse installForInstall(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr.length);
        byteArrayOutputStream.write(bArr);
        byteArrayOutputStream.write(bArr2.length);
        byteArrayOutputStream.write(bArr2);
        byteArrayOutputStream.write(bArr3.length);
        byteArrayOutputStream.write(bArr3);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(new byte[]{0});
        int length = bArr4.length + 2;
        byte[] bArr5 = new byte[length];
        bArr5[0] = -55;
        bArr5[1] = (byte) bArr4.length;
        System.arraycopy(bArr4, 0, bArr5, 2, bArr4.length);
        byteArrayOutputStream.write(length);
        byteArrayOutputStream.write(bArr5);
        byteArrayOutputStream.write(0);
        return this.secureChannel.send(new APDUCommand(128, -26, 12, 0, byteArrayOutputStream.toByteArray()));
    }

    public APDUResponse installKeycardApplet() {
        return installForInstall(Identifiers.PACKAGE_AID, Identifiers.KEYCARD_AID, Identifiers.getKeycardInstanceAID(), new byte[0]);
    }
}
