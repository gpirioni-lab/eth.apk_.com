package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* compiled from: DerWriter.kt */
public final class DerWriter {
    private boolean constructed;
    private final List<String> path = new ArrayList();
    private final List<BufferedSink> stack;
    private final List<Object> typeHintStack = new ArrayList();

    public DerWriter(BufferedSink bufferedSink) {
        Intrinsics.checkNotNullParameter(bufferedSink, "sink");
        this.stack = CollectionsKt__CollectionsKt.mutableListOf(bufferedSink);
    }

    public final Object getTypeHint() {
        return CollectionsKt___CollectionsKt.lastOrNull(this.typeHintStack);
    }

    public final void setTypeHint(Object obj) {
        List<Object> list = this.typeHintStack;
        list.set(list.size() - 1, obj);
    }

    public final boolean getConstructed() {
        return this.constructed;
    }

    public final void setConstructed(boolean z) {
        this.constructed = z;
    }

    /* JADX INFO: finally extract failed */
    public final void write(String str, int i, long j, Function1 function1) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function1, "block");
        Buffer buffer = new Buffer();
        this.stack.add(buffer);
        this.constructed = false;
        this.path.add(str);
        try {
            function1.invoke(buffer);
            int i2 = this.constructed ? 32 : 0;
            this.constructed = true;
            List<BufferedSink> list = this.stack;
            list.remove(list.size() - 1);
            List<String> list2 = this.path;
            list2.remove(list2.size() - 1);
            BufferedSink sink = sink();
            if (j < 31) {
                sink.writeByte(i | i2 | ((int) j));
            } else {
                sink.writeByte(i | i2 | 31);
                writeVariableLengthLong(j);
            }
            long size = buffer.size();
            if (size < 128) {
                sink.writeByte((int) size);
            } else {
                int numberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(size)) + 7) / 8;
                sink.writeByte(numberOfLeadingZeros | 128);
                int i3 = (numberOfLeadingZeros - 1) * 8;
                int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i3, 0, -8);
                if (progressionLastElement <= i3) {
                    while (true) {
                        int i4 = i3 - 8;
                        sink.writeByte((int) (size >> i3));
                        if (i3 == progressionLastElement) {
                            break;
                        }
                        i3 = i4;
                    }
                }
            }
            sink.writeAll(buffer);
        } catch (Throwable th) {
            List<BufferedSink> list3 = this.stack;
            list3.remove(list3.size() - 1);
            List<String> list4 = this.path;
            list4.remove(list4.size() - 1);
            throw th;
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

    private final BufferedSink sink() {
        List<BufferedSink> list = this.stack;
        return list.get(list.size() - 1);
    }

    public final void writeBoolean(boolean z) {
        sink().writeByte(z ? -1 : 0);
    }

    public final void writeBigInteger(BigInteger bigInteger) {
        Intrinsics.checkNotNullParameter(bigInteger, "value");
        BufferedSink sink = sink();
        byte[] byteArray = bigInteger.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "value.toByteArray()");
        sink.write(byteArray);
    }

    public final void writeLong(long j) {
        int i;
        BufferedSink sink = sink();
        if (j < 0) {
            i = Long.numberOfLeadingZeros(~j);
        } else {
            i = Long.numberOfLeadingZeros(j);
        }
        int i2 = ((((65 - i) + 7) / 8) - 1) * 8;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i2, 0, -8);
        if (progressionLastElement <= i2) {
            while (true) {
                int i3 = i2 - 8;
                sink.writeByte((int) (j >> i2));
                if (i2 != progressionLastElement) {
                    i2 = i3;
                } else {
                    return;
                }
            }
        }
    }

    public final void writeBitString(BitString bitString) {
        Intrinsics.checkNotNullParameter(bitString, "bitString");
        BufferedSink sink = sink();
        sink.writeByte(bitString.getUnusedBitsCount());
        sink.write(bitString.getByteString());
    }

    public final void writeOctetString(ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        sink().write(byteString);
    }

    public final void writeUtf8(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        sink().writeUtf8(str);
    }

    public final void writeObjectIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "s");
        Buffer writeUtf8 = new Buffer().writeUtf8(str);
        long readDecimalLong = writeUtf8.readDecimalLong();
        if (writeUtf8.readByte() == 46) {
            writeVariableLengthLong((readDecimalLong * ((long) 40)) + writeUtf8.readDecimalLong());
            while (!writeUtf8.exhausted()) {
                if (writeUtf8.readByte() == 46) {
                    writeVariableLengthLong(writeUtf8.readDecimalLong());
                } else {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final void writeRelativeObjectIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "s");
        Buffer writeUtf8 = new Buffer().writeByte(46).writeUtf8(str);
        while (!writeUtf8.exhausted()) {
            if (writeUtf8.readByte() == 46) {
                writeVariableLengthLong(writeUtf8.readDecimalLong());
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
    }

    private final void writeVariableLengthLong(long j) {
        BufferedSink sink = sink();
        int numberOfLeadingZeros = ((((64 - Long.numberOfLeadingZeros(j)) + 6) / 7) - 1) * 7;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(numberOfLeadingZeros, 0, -7);
        if (progressionLastElement <= numberOfLeadingZeros) {
            while (true) {
                int i = numberOfLeadingZeros - 7;
                sink.writeByte((numberOfLeadingZeros == 0 ? 0 : 128) | ((int) ((j >> numberOfLeadingZeros) & 127)));
                if (numberOfLeadingZeros != progressionLastElement) {
                    numberOfLeadingZeros = i;
                } else {
                    return;
                }
            }
        }
    }

    public String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.path, " / ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
