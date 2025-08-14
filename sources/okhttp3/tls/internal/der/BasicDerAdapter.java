package okhttp3.tls.internal.der;

import java.net.ProtocolException;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.DerAdapter;
import okio.ByteString;

/* compiled from: BasicDerAdapter.kt */
public final class BasicDerAdapter<T> implements DerAdapter<T> {
    /* access modifiers changed from: private */
    public final Codec<T> codec;
    private final T defaultValue;
    private final boolean isOptional;
    private final String name;
    private final long tag;
    private final int tagClass;
    private final boolean typeHint;

    /* compiled from: BasicDerAdapter.kt */
    public interface Codec<T> {
        T decode(DerReader derReader);

        void encode(DerWriter derWriter, T t);
    }

    private final String component1() {
        return this.name;
    }

    private final Codec<T> component4() {
        return this.codec;
    }

    private final boolean component7() {
        return this.typeHint;
    }

    public static /* synthetic */ BasicDerAdapter copy$default(BasicDerAdapter basicDerAdapter, String str, int i, long j, Codec codec2, boolean z, Object obj, boolean z2, int i2, Object obj2) {
        BasicDerAdapter basicDerAdapter2 = basicDerAdapter;
        return basicDerAdapter.copy((i2 & 1) != 0 ? basicDerAdapter2.name : str, (i2 & 2) != 0 ? basicDerAdapter2.tagClass : i, (i2 & 4) != 0 ? basicDerAdapter2.tag : j, (i2 & 8) != 0 ? basicDerAdapter2.codec : codec2, (i2 & 16) != 0 ? basicDerAdapter2.isOptional : z, (i2 & 32) != 0 ? basicDerAdapter2.defaultValue : obj, (i2 & 64) != 0 ? basicDerAdapter2.typeHint : z2);
    }

    public final int component2() {
        return this.tagClass;
    }

    public final long component3() {
        return this.tag;
    }

    public final boolean component5() {
        return this.isOptional;
    }

    public final T component6() {
        return this.defaultValue;
    }

    public final BasicDerAdapter<T> copy(String str, int i, long j, Codec<T> codec2, boolean z, T t, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(codec2, "codec");
        return new BasicDerAdapter(str, i, j, codec2, z, t, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicDerAdapter)) {
            return false;
        }
        BasicDerAdapter basicDerAdapter = (BasicDerAdapter) obj;
        return Intrinsics.areEqual(this.name, basicDerAdapter.name) && this.tagClass == basicDerAdapter.tagClass && this.tag == basicDerAdapter.tag && Intrinsics.areEqual(this.codec, basicDerAdapter.codec) && this.isOptional == basicDerAdapter.isOptional && Intrinsics.areEqual(this.defaultValue, basicDerAdapter.defaultValue) && this.typeHint == basicDerAdapter.typeHint;
    }

    public BasicDerAdapter(String str, int i, long j, Codec<T> codec2, boolean z, T t, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(codec2, "codec");
        this.name = str;
        this.tagClass = i;
        this.tag = j;
        this.codec = codec2;
        this.isOptional = z;
        this.defaultValue = t;
        this.typeHint = z2;
        boolean z3 = true;
        if (i >= 0) {
            if (!(j < 0 ? false : z3)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BasicDerAdapter(String str, int i, long j, Codec codec2, boolean z, Object obj, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, j, codec2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : obj, (i2 & 64) != 0 ? false : z2);
    }

    public BasicDerAdapter<List<T>> asSequenceOf(String str, int i, long j) {
        return DerAdapter.DefaultImpls.asSequenceOf(this, str, i, j);
    }

    public BasicDerAdapter<List<T>> asSetOf() {
        return DerAdapter.DefaultImpls.asSetOf(this);
    }

    public T fromDer(ByteString byteString) {
        return DerAdapter.DefaultImpls.fromDer(this, byteString);
    }

    public ByteString toDer(T t) {
        return DerAdapter.DefaultImpls.toDer(this, t);
    }

    public BasicDerAdapter<T> withExplicitBox(int i, long j, Boolean bool) {
        return DerAdapter.DefaultImpls.withExplicitBox(this, i, j, bool);
    }

    public final int getTagClass() {
        return this.tagClass;
    }

    public final long getTag() {
        return this.tag;
    }

    public final boolean isOptional() {
        return this.isOptional;
    }

    public final T getDefaultValue() {
        return this.defaultValue;
    }

    public boolean matches(DerHeader derHeader) {
        Intrinsics.checkNotNullParameter(derHeader, "header");
        return derHeader.getTagClass() == this.tagClass && derHeader.getTag() == this.tag;
    }

    public T fromDer(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        DerHeader peekHeader = derReader.peekHeader();
        if (peekHeader != null && peekHeader.getTagClass() == this.tagClass && peekHeader.getTag() == this.tag) {
            String str = this.name;
            if (derReader.hasNext()) {
                DerHeader access$getPeekedHeader$p = derReader.peekedHeader;
                Intrinsics.checkNotNull(access$getPeekedHeader$p);
                derReader.peekedHeader = null;
                long access$getLimit$p = derReader.limit;
                boolean access$getConstructed$p = derReader.constructed;
                long access$getByteCount = access$getPeekedHeader$p.getLength() != -1 ? derReader.getByteCount() + access$getPeekedHeader$p.getLength() : -1;
                if (access$getLimit$p == -1 || access$getByteCount <= access$getLimit$p) {
                    derReader.limit = access$getByteCount;
                    derReader.constructed = access$getPeekedHeader$p.getConstructed();
                    if (str != null) {
                        derReader.path.add(str);
                    }
                    try {
                        T decode = this.codec.decode(derReader);
                        if (access$getByteCount != -1) {
                            if (derReader.getByteCount() > access$getByteCount) {
                                throw new ProtocolException(Intrinsics.stringPlus("unexpected byte count at ", derReader));
                            }
                        }
                        if (this.typeHint) {
                            derReader.setTypeHint(decode);
                        }
                        return decode;
                    } finally {
                        derReader.peekedHeader = null;
                        derReader.limit = access$getLimit$p;
                        derReader.constructed = access$getConstructed$p;
                        if (str != null) {
                            derReader.path.remove(derReader.path.size() - 1);
                        }
                    }
                } else {
                    throw new ProtocolException("enclosed object too large");
                }
            } else {
                throw new ProtocolException("expected a value");
            }
        } else if (this.isOptional) {
            return this.defaultValue;
        } else {
            throw new ProtocolException("expected " + this + " but was " + peekHeader + " at " + derReader);
        }
    }

    public void toDer(DerWriter derWriter, T t) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        if (this.typeHint) {
            derWriter.setTypeHint(t);
        }
        if (!this.isOptional || !Intrinsics.areEqual(t, this.defaultValue)) {
            derWriter.write(this.name, this.tagClass, this.tag, new BasicDerAdapter$toDer$1(this, derWriter, t));
        }
    }

    public static /* synthetic */ BasicDerAdapter withTag$default(BasicDerAdapter basicDerAdapter, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 128;
        }
        return basicDerAdapter.withTag(i, j);
    }

    public final BasicDerAdapter<T> withTag(int i, long j) {
        return copy$default(this, (String) null, i, j, (Codec) null, false, (Object) null, false, 121, (Object) null);
    }

    public static /* synthetic */ BasicDerAdapter optional$default(BasicDerAdapter basicDerAdapter, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return basicDerAdapter.optional(obj);
    }

    public final BasicDerAdapter<T> optional(T t) {
        return copy$default(this, (String) null, 0, 0, (Codec) null, true, t, false, 79, (Object) null);
    }

    public final BasicDerAdapter<T> asTypeHint() {
        return copy$default(this, (String) null, 0, 0, (Codec) null, false, (Object) null, true, 63, (Object) null);
    }

    public int hashCode() {
        int i = 0;
        int hashCode = (((((((((this.name.hashCode() + 0) * 31) + this.tagClass) * 31) + ((int) this.tag)) * 31) + this.codec.hashCode()) * 31) + (this.isOptional ? 1 : 0)) * 31;
        T t = this.defaultValue;
        if (t != null) {
            i = t.hashCode();
        }
        return ((hashCode + i) * 31) + (this.typeHint ? 1 : 0);
    }

    public String toString() {
        return this.name + " [" + this.tagClass + '/' + this.tag + ']';
    }
}
