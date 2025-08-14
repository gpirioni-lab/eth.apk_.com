package okhttp3.tls.internal.der;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okio.BufferedSink;

/* compiled from: BasicDerAdapter.kt */
final class BasicDerAdapter$toDer$1 extends Lambda implements Function1 {
    final /* synthetic */ T $value;
    final /* synthetic */ DerWriter $writer;
    final /* synthetic */ BasicDerAdapter<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BasicDerAdapter$toDer$1(BasicDerAdapter<T> basicDerAdapter, DerWriter derWriter, T t) {
        super(1);
        this.this$0 = basicDerAdapter;
        this.$writer = derWriter;
        this.$value = t;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((BufferedSink) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(BufferedSink bufferedSink) {
        Intrinsics.checkNotNullParameter(bufferedSink, "it");
        this.this$0.codec.encode(this.$writer, this.$value);
    }
}
