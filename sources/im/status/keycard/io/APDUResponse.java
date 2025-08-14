package im.status.keycard.io;

public class APDUResponse {
    private byte[] apdu;
    private byte[] data;
    private int sw;
    private int sw1;
    private int sw2;

    public APDUResponse(byte[] bArr) {
        if (bArr.length >= 2) {
            this.apdu = bArr;
            parse();
            return;
        }
        throw new IllegalArgumentException("APDU response must be at least 2 bytes");
    }

    private void parse() {
        byte[] bArr = this.apdu;
        int length = bArr.length;
        int i = length - 2;
        byte b = bArr[i] & 255;
        this.sw1 = b;
        byte b2 = bArr[length - 1] & 255;
        this.sw2 = b2;
        this.sw = b2 | (b << 8);
        byte[] bArr2 = new byte[i];
        this.data = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i);
    }

    public boolean isOK() {
        return this.sw == 36864;
    }

    public APDUResponse checkOK() {
        return checkSW(36864);
    }

    public APDUResponse checkSW(int... iArr) {
        for (int i : iArr) {
            if (this.sw == i) {
                return this;
            }
        }
        int i2 = this.sw;
        if (i2 == 27010) {
            throw new APDUException(this.sw, "security condition not satisfied");
        } else if (i2 != 27011) {
            throw new APDUException(this.sw, "Unexpected error SW");
        } else {
            throw new APDUException(this.sw, "authentication method blocked");
        }
    }

    public APDUResponse checkOK(String str) {
        return checkSW(str, 36864);
    }

    public APDUResponse checkSW(String str, int... iArr) {
        for (int i : iArr) {
            if (this.sw == i) {
                return this;
            }
        }
        throw new APDUException(this.sw, str);
    }

    public byte[] getData() {
        return this.data;
    }

    public int getSw() {
        return this.sw;
    }
}
