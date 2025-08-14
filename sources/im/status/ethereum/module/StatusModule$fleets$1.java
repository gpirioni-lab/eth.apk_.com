package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$fleets$1 extends Lambda implements Function0 {
    public static final StatusModule$fleets$1 INSTANCE = new StatusModule$fleets$1();

    StatusModule$fleets$1() {
        super(0);
    }

    public final String invoke() {
        String fleets = Statusgo.fleets();
        Intrinsics.checkNotNullExpressionValue(fleets, "fleets(...)");
        return fleets;
    }
}
