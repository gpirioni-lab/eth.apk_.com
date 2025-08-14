package okhttp3.tls.internal.der;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* compiled from: AnyValue.kt */
public final class AnyValue {
    private final ByteString bytes;
    private boolean constructed;
    private long length;
    private long tag;
    private int tagClass;

    public static /* synthetic */ AnyValue copy$default(AnyValue anyValue, int i, long j, boolean z, long j2, ByteString byteString, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = anyValue.tagClass;
        }
        if ((i2 & 2) != 0) {
            j = anyValue.tag;
        }
        long j3 = j;
        if ((i2 & 4) != 0) {
            z = anyValue.constructed;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            j2 = anyValue.length;
        }
        long j4 = j2;
        if ((i2 & 16) != 0) {
            byteString = anyValue.bytes;
        }
        return anyValue.copy(i, j3, z2, j4, byteString);
    }

    public final int component1() {
        return this.tagClass;
    }

    public final long component2() {
        return this.tag;
    }

    public final boolean component3() {
        return this.constructed;
    }

    public final long component4() {
        return this.length;
    }

    public final ByteString component5() {
        return this.bytes;
    }

    public final AnyValue copy(int i, long j, boolean z, long j2, ByteString byteString) {
        ByteString byteString2 = byteString;
        Intrinsics.checkNotNullParameter(byteString2, "bytes");
        return new AnyValue(i, j, z, j2, byteString2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnyValue)) {
            return false;
        }
        AnyValue anyValue = (AnyValue) obj;
        return this.tagClass == anyValue.tagClass && this.tag == anyValue.tag && this.constructed == anyValue.constructed && this.length == anyValue.length && Intrinsics.areEqual(this.bytes, anyValue.bytes);
    }

    public String toString() {
        return "AnyValue(tagClass=" + this.tagClass + ", tag=" + this.tag + ", constructed=" + this.constructed + ", length=" + this.length + ", bytes=" + this.bytes + ')';
    }

    public AnyValue(int i, long j, boolean z, long j2, ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "bytes");
        this.tagClass = i;
        this.tag = j;
        this.constructed = z;
        this.length = j2;
        this.bytes = byteString;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AnyValue(int i, long j, boolean z, long j2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? -1 : j2, byteString);
    }

    public final int getTagClass() {
        return this.tagClass;
    }

    public final void setTagClass(int i) {
        this.tagClass = i;
    }

    public final long getTag() {
        return this.tag;
    }

    public final void setTag(long j) {
        this.tag = j;
    }

    public final boolean getConstructed() {
        return this.constructed;
    }

    public final void setConstructed(boolean z) {
        this.constructed = z;
    }

    public final long getLength() {
        return this.length;
    }

    public final void setLength(long j) {
        this.length = j;
    }

    public final ByteString getBytes() {
        return this.bytes;
    }

    public int hashCode() {
        return ((((((((0 + this.tagClass) * 31) + ((int) this.tag)) * 31) + (this.constructed ^ true ? 1 : 0)) * 31) + ((int) this.length)) * 31) + this.bytes.hashCode();
    }
}
