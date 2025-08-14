package okhttp3.tls.internal.der;

import java.net.ProtocolException;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okhttp3.tls.internal.der.DerAdapter;
import okio.ByteString;

/* compiled from: Adapters.kt */
public final class Adapters$any$1 implements DerAdapter<Object> {
    final /* synthetic */ Pair[] $choices;
    final /* synthetic */ boolean $isOptional;
    final /* synthetic */ Object $optionalValue;

    public boolean matches(DerHeader derHeader) {
        Intrinsics.checkNotNullParameter(derHeader, "header");
        return true;
    }

    Adapters$any$1(boolean z, Object obj, Pair[] pairArr) {
        this.$isOptional = z;
        this.$optionalValue = obj;
        this.$choices = pairArr;
    }

    public BasicDerAdapter<List<Object>> asSequenceOf(String str, int i, long j) {
        return DerAdapter.DefaultImpls.asSequenceOf(this, str, i, j);
    }

    public BasicDerAdapter<List<Object>> asSetOf() {
        return DerAdapter.DefaultImpls.asSetOf(this);
    }

    public Object fromDer(ByteString byteString) {
        return DerAdapter.DefaultImpls.fromDer(this, byteString);
    }

    public ByteString toDer(Object obj) {
        return DerAdapter.DefaultImpls.toDer(this, obj);
    }

    public BasicDerAdapter<Object> withExplicitBox(int i, long j, Boolean bool) {
        return DerAdapter.DefaultImpls.withExplicitBox(this, i, j, bool);
    }

    public void toDer(DerWriter derWriter, Object obj) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        if (!this.$isOptional || !Intrinsics.areEqual(obj, this.$optionalValue)) {
            Pair[] pairArr = this.$choices;
            int length = pairArr.length;
            int i = 0;
            while (i < length) {
                Pair pair = pairArr[i];
                i++;
                KClass kClass = (KClass) pair.component1();
                DerAdapter derAdapter = (DerAdapter) pair.component2();
                if (kClass.isInstance(obj) || (obj == null && Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Unit.class)))) {
                    derAdapter.toDer(derWriter, obj);
                    return;
                }
            }
        }
    }

    public Object fromDer(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        if (this.$isOptional && !derReader.hasNext()) {
            return this.$optionalValue;
        }
        DerHeader peekHeader = derReader.peekHeader();
        if (peekHeader != null) {
            Pair[] pairArr = this.$choices;
            int length = pairArr.length;
            int i = 0;
            while (i < length) {
                Pair pair = pairArr[i];
                i++;
                DerAdapter derAdapter = (DerAdapter) pair.component2();
                if (derAdapter.matches(peekHeader)) {
                    return derAdapter.fromDer(derReader);
                }
            }
            throw new ProtocolException("expected any but was " + peekHeader + " at " + derReader);
        }
        throw new ProtocolException(Intrinsics.stringPlus("expected a value at ", derReader));
    }
}
