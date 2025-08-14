package im.status.keycard.applet;

import im.status.keycard.io.APDUCommand;
import im.status.keycard.io.APDUResponse;
import im.status.keycard.io.CardChannel;
import org.bouncycastle.crypto.tls.CipherSuite;

public class CashCommandSet {
    private final CardChannel apduChannel;

    public CashCommandSet(CardChannel cardChannel) {
        this.apduChannel = cardChannel;
    }

    public APDUResponse select() {
        return this.apduChannel.send(new APDUCommand(0, CipherSuite.TLS_DH_DSS_WITH_AES_128_GCM_SHA256, 4, 0, Identifiers.CASH_INSTANCE_AID));
    }

    public APDUResponse sign(byte[] bArr, byte b) {
        return this.apduChannel.send(new APDUCommand(128, -64, 0, b, bArr));
    }

    public APDUResponse sign(byte[] bArr) {
        return sign(bArr, (byte) 0);
    }
}
