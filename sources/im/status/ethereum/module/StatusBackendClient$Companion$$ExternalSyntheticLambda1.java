package im.status.ethereum.module;

import im.status.ethereum.module.StatusBackendClient;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class StatusBackendClient$Companion$$ExternalSyntheticLambda1 implements Supplier {
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ StatusBackendClient$Companion$$ExternalSyntheticLambda1(Function0 function0) {
        this.f$0 = function0;
    }

    public final Object get() {
        return StatusBackendClient.Companion.executeStatusGoRequestWithCallback$lambda$5(this.f$0);
    }
}
