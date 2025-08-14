package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$startLocalNotifications$1 extends Lambda implements Function0 {
    public static final StatusModule$startLocalNotifications$1 INSTANCE = new StatusModule$startLocalNotifications$1();

    StatusModule$startLocalNotifications$1() {
        super(0);
    }

    public final String invoke() {
        String startLocalNotifications = Statusgo.startLocalNotifications();
        Intrinsics.checkNotNullExpressionValue(startLocalNotifications, "startLocalNotifications(...)");
        return startLocalNotifications;
    }
}
