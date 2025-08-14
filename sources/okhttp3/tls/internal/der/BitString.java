package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* compiled from: BitString.kt */
public final class BitString {
    private final ByteString byteString;
    private final int unusedBitsCount;

    public static /* synthetic */ BitString copy$default(BitString bitString, ByteString byteString2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            byteString2 = bitString.byteString;
        }
        if ((i2 & 2) != 0) {
            i = bitString.unusedBitsCount;
        }
        return bitString.copy(byteString2, i);
    }

    public final ByteString component1() {
        return this.byteString;
    }

    public final int component2() {
        return this.unusedBitsCount;
    }

    public final BitString copy(ByteString byteString2, int i) {
        Intrinsics.checkNotNullParameter(byteString2, "byteString");
        return new BitString(byteString2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitString)) {
            return false;
        }
        BitString bitString = (BitString) obj;
        return Intrinsics.areEqual(this.byteString, bitString.byteString) && this.unusedBitsCount == bitString.unusedBitsCount;
    }

    public String toString() {
        return "BitString(byteString=" + this.byteString + ", unusedBitsCount=" + this.unusedBitsCount + ')';
    }

    public BitString(ByteString byteString2, int i) {
        Intrinsics.checkNotNullParameter(byteString2, "byteString");
        this.byteString = byteString2;
        this.unusedBitsCount = i;
    }

    public final ByteString getByteString() {
        return this.byteString;
    }

    public final int getUnusedBitsCount() {
        return this.unusedBitsCount;
    }

    public int hashCode() {
        return ((0 + this.byteString.hashCode()) * 31) + this.unusedBitsCount;
    }
}
