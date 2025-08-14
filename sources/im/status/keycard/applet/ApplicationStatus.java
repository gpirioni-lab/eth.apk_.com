package im.status.keycard.applet;

public class ApplicationStatus {
    private boolean hasMasterKey;
    private byte pinRetryCount;
    private byte pukRetryCount;

    public ApplicationStatus(byte[] bArr) {
        TinyBERTLV tinyBERTLV = new TinyBERTLV(bArr);
        tinyBERTLV.enterConstructed(-93);
        this.pinRetryCount = (byte) tinyBERTLV.readInt();
        this.pukRetryCount = (byte) tinyBERTLV.readInt();
        this.hasMasterKey = tinyBERTLV.readBoolean();
    }

    public byte getPINRetryCount() {
        return this.pinRetryCount;
    }

    public byte getPUKRetryCount() {
        return this.pukRetryCount;
    }
}
