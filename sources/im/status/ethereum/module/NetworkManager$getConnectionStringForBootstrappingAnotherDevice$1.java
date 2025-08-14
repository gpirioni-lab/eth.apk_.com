package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$getConnectionStringForBootstrappingAnotherDevice$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$getConnectionStringForBootstrappingAnotherDevice$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String connectionStringForBootstrappingAnotherDevice = Statusgo.getConnectionStringForBootstrappingAnotherDevice(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(connectionStringForBootstrappingAnotherDevice, "getConnectionStringForBo…rappingAnotherDevice(...)");
        return connectionStringForBootstrappingAnotherDevice;
    }
}
