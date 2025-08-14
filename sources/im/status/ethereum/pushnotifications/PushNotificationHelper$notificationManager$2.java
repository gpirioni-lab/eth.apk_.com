package im.status.ethereum.pushnotifications;

import android.app.NotificationManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PushNotificationHelper.kt */
final class PushNotificationHelper$notificationManager$2 extends Lambda implements Function0 {
    final /* synthetic */ PushNotificationHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PushNotificationHelper$notificationManager$2(PushNotificationHelper pushNotificationHelper) {
        super(0);
        this.this$0 = pushNotificationHelper;
    }

    public final NotificationManager invoke() {
        return (NotificationManager) this.this$0.context.getSystemService(NotificationManager.class);
    }
}
