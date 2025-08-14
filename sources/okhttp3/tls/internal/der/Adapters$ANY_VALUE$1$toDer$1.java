package okhttp3.tls.internal.der;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okio.BufferedSink;

/* compiled from: Adapters.kt */
final class Adapters$ANY_VALUE$1$toDer$1 extends Lambda implements Function1 {
    final /* synthetic */ AnyValue $value;
    final /* synthetic */ DerWriter $writer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Adapters$ANY_VALUE$1$toDer$1(DerWriter derWriter, AnyValue anyValue) {
        super(1);
        this.$writer = derWriter;
        this.$value = anyValue;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((BufferedSink) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(BufferedSink bufferedSink) {
        Intrinsics.checkNotNullParameter(bufferedSink, "it");
        this.$writer.writeOctetString(this.$value.getBytes());
        this.$writer.setConstructed(this.$value.getConstructed());
    }
}
