package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* compiled from: DerReader.kt */
public final class DerReader {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final DerHeader END_OF_DATA = new DerHeader(0, 0, false, -1);
    /* access modifiers changed from: private */
    public boolean constructed;
    private final CountingSource countingSource;
    /* access modifiers changed from: private */
    public long limit = -1;
    /* access modifiers changed from: private */
    public final List<String> path = new ArrayList();
    /* access modifiers changed from: private */
    public DerHeader peekedHeader;
    private final BufferedSource source;
    private final List<Object> typeHintStack = new ArrayList();

    /* compiled from: DerReader.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DerReader(Source source2) {
        Intrinsics.checkNotNullParameter(source2, "source");
        CountingSource countingSource2 = new CountingSource(source2);
        this.countingSource = countingSource2;
        this.source = Okio.buffer((Source) countingSource2);
    }

    /* access modifiers changed from: private */
    public final long getByteCount() {
        return this.countingSource.getBytesRead() - this.source.getBuffer().size();
    }

    public final Object getTypeHint() {
        return CollectionsKt___CollectionsKt.lastOrNull(this.typeHintStack);
    }

    public final void setTypeHint(Object obj) {
        List<Object> list = this.typeHintStack;
        list.set(list.size() - 1, obj);
    }

    private final long getBytesLeft() {
        long j = this.limit;
        if (j == -1) {
            return -1;
        }
        return j - getByteCount();
    }

    public final boolean hasNext() {
        return peekHeader() != null;
    }

    public final DerHeader peekHeader() {
        DerHeader derHeader = this.peekedHeader;
        if (derHeader == null) {
            derHeader = readHeader$okhttp_tls();
            this.peekedHeader = derHeader;
        }
        if (derHeader.isEndOfData()) {
            return null;
        }
        return derHeader;
    }

    public final DerHeader readHeader$okhttp_tls() {
        long j;
        int i = 1;
        if (this.peekedHeader == null) {
            long byteCount = getByteCount();
            long j2 = this.limit;
            if (byteCount == j2) {
                return END_OF_DATA;
            }
            if (j2 == -1 && this.source.exhausted()) {
                return END_OF_DATA;
            }
            byte readByte = this.source.readByte() & 255;
            byte b = readByte & 192;
            boolean z = (readByte & 32) == 32;
            byte b2 = readByte & 31;
            long readVariableLengthLong = b2 == 31 ? readVariableLengthLong() : (long) b2;
            byte readByte2 = this.source.readByte() & 255;
            if (readByte2 != 128) {
                if ((readByte2 & 128) == 128) {
                    byte b3 = readByte2 & Byte.MAX_VALUE;
                    if (b3 <= 8) {
                        j = ((long) this.source.readByte()) & 255;
                        if (j == 0 || (b3 == 1 && (128 & j) == 0)) {
                            throw new ProtocolException("invalid encoding for length");
                        }
                        while (i < b3) {
                            i++;
                            j = (j << 8) + ((long) (this.source.readByte() & 255));
                        }
                        if (j < 0) {
                            throw new ProtocolException("length > Long.MAX_VALUE");
                        }
                    } else {
                        throw new ProtocolException("length encoded with more than 8 bytes is not supported");
                    }
                } else {
                    j = (long) (readByte2 & Byte.MAX_VALUE);
                }
                return new DerHeader(b, readVariableLengthLong, z, j);
            }
            throw new ProtocolException("indefinite length not permitted for DER");
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final <T> T read$okhttp_tls(String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        if (hasNext()) {
            DerHeader access$getPeekedHeader$p = this.peekedHeader;
            Intrinsics.checkNotNull(access$getPeekedHeader$p);
            this.peekedHeader = null;
            long access$getLimit$p = this.limit;
            boolean access$getConstructed$p = this.constructed;
            long access$getByteCount = access$getPeekedHeader$p.getLength() != -1 ? getByteCount() + access$getPeekedHeader$p.getLength() : -1;
            if (access$getLimit$p == -1 || access$getByteCount <= access$getLimit$p) {
                this.limit = access$getByteCount;
                this.constructed = access$getPeekedHeader$p.getConstructed();
                if (str != null) {
                    this.path.add(str);
                }
                try {
                    T invoke = function1.invoke(access$getPeekedHeader$p);
                    if (access$getByteCount != -1) {
                        if (getByteCount() > access$getByteCount) {
                            throw new ProtocolException(Intrinsics.stringPlus("unexpected byte count at ", this));
                        }
                    }
                    return invoke;
                } finally {
                    InlineMarker.finallyStart(1);
                    this.peekedHeader = null;
                    this.limit = access$getLimit$p;
                    this.constructed = access$getConstructed$p;
                    if (str != null) {
                        this.path.remove(this.path.size() - 1);
                    }
                    InlineMarker.finallyEnd(1);
                }
            } else {
                throw new ProtocolException("enclosed object too large");
            }
        } else {
            throw new ProtocolException("expected a value");
        }
    }

    public final <T> T withTypeHint(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        this.typeHintStack.add((Object) null);
        try {
            T invoke = function0.invoke();
            List<Object> list = this.typeHintStack;
            list.remove(list.size() - 1);
            return invoke;
        } catch (Throwable th) {
            this.typeHintStack.remove(this.typeHintStack.size() - 1);
            throw th;
        }
    }

    public final boolean readBoolean() {
        if (getBytesLeft() == 1) {
            return this.source.readByte() != 0;
        }
        throw new ProtocolException("unexpected length: " + getBytesLeft() + " at " + this);
    }

    public final BigInteger readBigInteger() {
        if (getBytesLeft() != 0) {
            return new BigInteger(this.source.readByteArray(getBytesLeft()));
        }
        throw new ProtocolException("unexpected length: " + getBytesLeft() + " at " + this);
    }

    public final long readLong() {
        long bytesLeft = getBytesLeft();
        boolean z = false;
        if (1 <= bytesLeft && bytesLeft < 9) {
            z = true;
        }
        if (z) {
            long readByte = (long) this.source.readByte();
            while (getByteCount() < this.limit) {
                readByte = (readByte << 8) + ((long) (this.source.readByte() & 255));
            }
            return readByte;
        }
        throw new ProtocolException("unexpected length: " + getBytesLeft() + " at " + this);
    }

    public final BitString readBitString() {
        if (getBytesLeft() == -1 || this.constructed) {
            throw new ProtocolException("constructed bit strings not supported for DER");
        } else if (getBytesLeft() >= 1) {
            return new BitString(this.source.readByteString(getBytesLeft()), this.source.readByte() & 255);
        } else {
            throw new ProtocolException("malformed bit string");
        }
    }

    public final ByteString readOctetString() {
        if (getBytesLeft() != -1 && !this.constructed) {
            return this.source.readByteString(getBytesLeft());
        }
        throw new ProtocolException("constructed octet strings not supported for DER");
    }

    public final String readUtf8String() {
        if (getBytesLeft() != -1 && !this.constructed) {
            return this.source.readUtf8(getBytesLeft());
        }
        throw new ProtocolException("constructed strings not supported for DER");
    }

    public final String readObjectIdentifier() {
        Buffer buffer = new Buffer();
        long readVariableLengthLong = readVariableLengthLong();
        boolean z = true;
        if (0 <= readVariableLengthLong && readVariableLengthLong < 40) {
            buffer.writeDecimalLong(0);
            buffer.writeByte(46);
            buffer.writeDecimalLong(readVariableLengthLong);
        } else {
            if (40 > readVariableLengthLong || readVariableLengthLong >= 80) {
                z = false;
            }
            if (z) {
                buffer.writeDecimalLong(1);
                buffer.writeByte(46);
                buffer.writeDecimalLong(readVariableLengthLong - 40);
            } else {
                buffer.writeDecimalLong(2);
                buffer.writeByte(46);
                buffer.writeDecimalLong(readVariableLengthLong - 80);
            }
        }
        while (getByteCount() < this.limit) {
            buffer.writeByte(46);
            buffer.writeDecimalLong(readVariableLengthLong());
        }
        return buffer.readUtf8();
    }

    public final String readRelativeObjectIdentifier() {
        Buffer buffer = new Buffer();
        while (getByteCount() < this.limit) {
            if (buffer.size() > 0) {
                buffer.writeByte(46);
            }
            buffer.writeDecimalLong(readVariableLengthLong());
        }
        return buffer.readUtf8();
    }

    private final long readVariableLengthLong() {
        long j = 0;
        while (true) {
            long readByte = ((long) this.source.readByte()) & 255;
            if ((readByte & 128) != 128) {
                return j + readByte;
            }
            j = (j + (readByte & 127)) << 7;
        }
    }

    public final ByteString readUnknown() {
        return this.source.readByteString(getBytesLeft());
    }

    public String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.path, " / ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* compiled from: DerReader.kt */
    private static final class CountingSource extends ForwardingSource {
        private long bytesRead;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public CountingSource(Source source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
        }

        public final long getBytesRead() {
            return this.bytesRead;
        }

        public final void setBytesRead(long j) {
            this.bytesRead = j;
        }

        public long read(Buffer buffer, long j) {
            Intrinsics.checkNotNullParameter(buffer, "sink");
            long read = delegate().read(buffer, j);
            if (read == -1) {
                return -1;
            }
            this.bytesRead += read;
            return read;
        }
    }
}
