package okhttp3.tls.internal.der;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;

/* compiled from: DerAdapter.kt */
public final class DerAdapter$asSequenceOf$codec$1 implements BasicDerAdapter.Codec<List<? extends T>> {
    final /* synthetic */ DerAdapter<T> this$0;

    DerAdapter$asSequenceOf$codec$1(DerAdapter<T> derAdapter) {
        this.this$0 = derAdapter;
    }

    public void encode(DerWriter derWriter, List<? extends T> list) {
        Intrinsics.checkNotNullParameter(derWriter, "writer");
        Intrinsics.checkNotNullParameter(list, "value");
        for (Object der : list) {
            this.this$0.toDer(derWriter, der);
        }
    }

    public List<T> decode(DerReader derReader) {
        Intrinsics.checkNotNullParameter(derReader, "reader");
        ArrayList arrayList = new ArrayList();
        while (derReader.hasNext()) {
            arrayList.add(this.this$0.fromDer(derReader));
        }
        return arrayList;
    }
}
