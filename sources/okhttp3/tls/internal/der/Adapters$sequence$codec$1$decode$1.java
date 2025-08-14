package okhttp3.tls.internal.der;

import java.net.ProtocolException;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: Adapters.kt */
final class Adapters$sequence$codec$1$decode$1 extends Lambda implements Function0 {
    final /* synthetic */ Function1 $construct;
    final /* synthetic */ DerAdapter<?>[] $members;
    final /* synthetic */ DerReader $reader;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Adapters$sequence$codec$1$decode$1(DerAdapter<?>[] derAdapterArr, DerReader derReader, Function1 function1) {
        super(0);
        this.$members = derAdapterArr;
        this.$reader = derReader;
        this.$construct = function1;
    }

    public final T invoke() {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int size = arrayList.size();
            DerAdapter<?>[] derAdapterArr = this.$members;
            if (size >= derAdapterArr.length) {
                break;
            }
            arrayList.add(derAdapterArr[arrayList.size()].fromDer(this.$reader));
        }
        if (!this.$reader.hasNext()) {
            return this.$construct.invoke(arrayList);
        }
        throw new ProtocolException("unexpected " + this.$reader.peekHeader() + " at " + this.$reader);
    }
}
