package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$getNodeConfig$1 extends Lambda implements Function0 {
    public static final StatusModule$getNodeConfig$1 INSTANCE = new StatusModule$getNodeConfig$1();

    StatusModule$getNodeConfig$1() {
        super(0);
    }

    public final String invoke() {
        String nodeConfig = Statusgo.getNodeConfig();
        Intrinsics.checkNotNullExpressionValue(nodeConfig, "getNodeConfig(...)");
        return nodeConfig;
    }
}
