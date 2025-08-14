package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$inputConnectionStringForBootstrapping$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$inputConnectionStringForBootstrapping$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String inputConnectionStringForBootstrappingV2 = Statusgo.inputConnectionStringForBootstrappingV2(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(inputConnectionStringForBootstrappingV2, "inputConnectionStringForBootstrappingV2(...)");
        return inputConnectionStringForBootstrappingV2;
    }
}
