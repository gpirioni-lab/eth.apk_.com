package im.status.ethereum.pushnotifications;

import im.status.ethereum.pushnotifications.PushNotificationHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PushNotificationHelper.kt */
final class PushNotificationHelper$StatusMessageGroup$removeMessage$1 extends Lambda implements Function1 {
    final /* synthetic */ String $id;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PushNotificationHelper$StatusMessageGroup$removeMessage$1(String str) {
        super(1);
        this.$id = str;
    }

    public final Boolean invoke(PushNotificationHelper.StatusMessage statusMessage) {
        Intrinsics.checkNotNullParameter(statusMessage, "it");
        return Boolean.valueOf(Intrinsics.areEqual(statusMessage.getId(), this.$id));
    }
}
