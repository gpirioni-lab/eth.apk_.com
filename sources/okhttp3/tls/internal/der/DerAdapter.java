package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;

/* compiled from: DerAdapter.kt */
public interface DerAdapter<T> {
    BasicDerAdapter<List<T>> asSequenceOf(String str, int i, long j);

    BasicDerAdapter<List<T>> asSetOf();

    T fromDer(DerReader derReader);

    T fromDer(ByteString byteString);

    boolean matches(DerHeader derHeader);

    ByteString toDer(T t);

    void toDer(DerWriter derWriter, T t);

    BasicDerAdapter<T> withExplicitBox(int i, long j, Boolean bool);

    /* compiled from: DerAdapter.kt */
    public static final class DefaultImpls {
        public static <T> T fromDer(DerAdapter<T> derAdapter, ByteString byteString) {
            Intrinsics.checkNotNullParameter(derAdapter, "this");
            Intrinsics.checkNotNullParameter(byteString, "byteString");
            return derAdapter.fromDer(new DerReader(new Buffer().write(byteString)));
        }

        public static <T> ByteString toDer(DerAdapter<T> derAdapter, T t) {
            Intrinsics.checkNotNullParameter(derAdapter, "this");
            Buffer buffer = new Buffer();
            derAdapter.toDer(new DerWriter(buffer), t);
            return buffer.readByteString();
        }

        public static /* synthetic */ BasicDerAdapter withExplicitBox$default(DerAdapter derAdapter, int i, long j, Boolean bool, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 128;
                }
                if ((i2 & 4) != 0) {
                    bool = null;
                }
                return derAdapter.withExplicitBox(i, j, bool);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withExplicitBox");
        }

        public static <T> BasicDerAdapter<T> withExplicitBox(DerAdapter<T> derAdapter, int i, long j, Boolean bool) {
            DerAdapter<T> derAdapter2 = derAdapter;
            Intrinsics.checkNotNullParameter(derAdapter, "this");
            return new BasicDerAdapter("EXPLICIT", i, j, new DerAdapter$withExplicitBox$codec$1(derAdapter, bool), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ BasicDerAdapter asSequenceOf$default(DerAdapter derAdapter, String str, int i, long j, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    str = "SEQUENCE OF";
                }
                if ((i2 & 2) != 0) {
                    i = 0;
                }
                if ((i2 & 4) != 0) {
                    j = 16;
                }
                return derAdapter.asSequenceOf(str, i, j);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asSequenceOf");
        }

        public static <T> BasicDerAdapter<List<T>> asSequenceOf(DerAdapter<T> derAdapter, String str, int i, long j) {
            DerAdapter<T> derAdapter2 = derAdapter;
            Intrinsics.checkNotNullParameter(derAdapter, "this");
            Intrinsics.checkNotNullParameter(str, "name");
            return new BasicDerAdapter(str, i, j, new DerAdapter$asSequenceOf$codec$1(derAdapter), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        }

        public static <T> BasicDerAdapter<List<T>> asSetOf(DerAdapter<T> derAdapter) {
            Intrinsics.checkNotNullParameter(derAdapter, "this");
            return derAdapter.asSequenceOf("SET OF", 0, 17);
        }
    }
}
