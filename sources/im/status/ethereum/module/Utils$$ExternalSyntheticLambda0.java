package im.status.ethereum.module;

import com.facebook.react.bridge.Callback;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class Utils$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ Supplier f$0;
    public final /* synthetic */ Callback f$1;

    public /* synthetic */ Utils$$ExternalSyntheticLambda0(Supplier supplier, Callback callback) {
        this.f$0 = supplier;
        this.f$1 = callback;
    }

    public final void run() {
        Utils.executeRunnableStatusGoMethod$lambda$2(this.f$0, this.f$1);
    }
}
