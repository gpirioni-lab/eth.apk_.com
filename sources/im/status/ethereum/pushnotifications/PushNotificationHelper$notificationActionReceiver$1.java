package im.status.ethereum.pushnotifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PushNotificationHelper.kt */
public final class PushNotificationHelper$notificationActionReceiver$1 extends BroadcastReceiver {
    final /* synthetic */ PushNotificationHelper this$0;

    PushNotificationHelper$notificationActionReceiver$1(PushNotificationHelper pushNotificationHelper) {
        this.this$0 = pushNotificationHelper;
    }

    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode != -739465669) {
                if (hashCode == 269281250 && action.equals("im.status.ethereum.module.DELETE_NOTIFICATION") && (extras = intent.getExtras()) != null && (string = extras.getString("im.status.ethereum.groupId")) != null) {
                    this.this$0.cleanGroup(string);
                }
            } else if (action.equals("im.status.ethereum.module.TAP_STOP")) {
                this.this$0.stop();
                System.exit(0);
            }
        }
        String action2 = intent.getAction();
        Log.e(PushNotification.LOG_TAG, "intent received: " + action2);
    }
}
