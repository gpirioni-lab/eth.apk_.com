package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Adapters.kt */
final class Adapters$sequence$codec$1$encode$1 extends Lambda implements Function0 {
    final /* synthetic */ List<?> $list;
    final /* synthetic */ DerAdapter<?>[] $members;
    final /* synthetic */ DerWriter $writer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Adapters$sequence$codec$1$encode$1(List<?> list, DerAdapter<?>[] derAdapterArr, DerWriter derWriter) {
        super(0);
        this.$list = list;
        this.$members = derAdapterArr;
        this.$writer = derWriter;
    }

    public final void invoke() {
        int size = this.$list.size();
        for (int i = 0; i < size; i++) {
            this.$members[i].toDer(this.$writer, this.$list.get(i));
        }
    }
}
