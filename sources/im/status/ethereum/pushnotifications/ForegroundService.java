package im.status.ethereum.pushnotifications;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.GoogleApiAvailability$$ExternalSyntheticApiModelOutline4;
import im.status.ethereum.module.R$drawable;
import im.status.ethereum.module.R$string;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ForegroundService.kt */
public final class ForegroundService extends Service {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* compiled from: ForegroundService.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public IBinder onBind(Intent intent) {
        return null;
    }

    public int onStartCommand(Intent intent, int i, int i2) {
        String str;
        Context applicationContext = getApplicationContext();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            ForegroundService$$ExternalSyntheticApiModelOutline2.m();
            NotificationChannel m = GoogleApiAvailability$$ExternalSyntheticApiModelOutline4.m("status-service", applicationContext.getResources().getString(R$string.status_service), 4);
            m.setShowBadge(false);
            ((NotificationManager) applicationContext.getSystemService(NotificationManager.class)).createNotificationChannel(m);
        }
        Intrinsics.checkNotNull(applicationContext);
        Intent createNotificationIntent = createNotificationIntent(applicationContext);
        if (i3 >= 26) {
            str = applicationContext.getResources().getString(R$string.tap_to_hide_notification);
        } else {
            str = applicationContext.getResources().getString(R$string.keep_status_running);
        }
        Intrinsics.checkNotNull(str);
        PendingIntent activity = PendingIntent.getActivity(this, 0, createNotificationIntent, 67108864);
        Notification build = new NotificationCompat.Builder(applicationContext, "status-service").setSmallIcon(R$drawable.ic_stat_notify_status).setContentTitle(applicationContext.getResources().getString(R$string.background_service_opened)).setContentText(str).setPriority(1).setCategory("msg").setContentIntent(activity).setNumber(0).addAction(R$drawable.ic_stat_notify_status, applicationContext.getResources().getString(R$string.stop), PendingIntent.getBroadcast(applicationContext, 0, new Intent("im.status.ethereum.module.TAP_STOP"), 335544320)).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        if (i3 >= 33) {
            startForeground(1, build, 1073741824);
        } else {
            startForeground(1, build);
        }
        return 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002c, code lost:
        r0 = r0.getComponent();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.content.Intent createNotificationIntent(android.content.Context r3) {
        /*
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L_0x001e
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "android.settings.CHANNEL_NOTIFICATION_SETTINGS"
            r3.<init>(r0)
            java.lang.String r0 = "android.provider.extra.APP_PACKAGE"
            java.lang.String r1 = r2.getPackageName()
            r3.putExtra(r0, r1)
            java.lang.String r0 = "android.provider.extra.CHANNEL_ID"
            java.lang.String r1 = "status-service"
            r3.putExtra(r0, r1)
            goto L_0x005e
        L_0x001e:
            java.lang.String r0 = r3.getPackageName()
            android.content.pm.PackageManager r1 = r3.getPackageManager()
            android.content.Intent r0 = r1.getLaunchIntentForPackage(r0)
            if (r0 == 0) goto L_0x0037
            android.content.ComponentName r0 = r0.getComponent()
            if (r0 == 0) goto L_0x0037
            java.lang.String r0 = r0.getClassName()
            goto L_0x0038
        L_0x0037:
            r0 = 0
        L_0x0038:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch:{ ClassNotFoundException -> 0x0055 }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException -> 0x0055 }
            android.content.Intent r1 = new android.content.Intent     // Catch:{ ClassNotFoundException -> 0x0055 }
            r1.<init>(r3, r0)     // Catch:{ ClassNotFoundException -> 0x0055 }
            java.lang.String r3 = "android.intent.category.BROWSABLE"
            r1.addCategory(r3)     // Catch:{ ClassNotFoundException -> 0x0055 }
            java.lang.String r3 = "android.intent.action.VIEW"
            r1.setAction(r3)     // Catch:{ ClassNotFoundException -> 0x0055 }
            r3 = 335544320(0x14000000, float:6.4623485E-27)
            r1.setFlags(r3)     // Catch:{ ClassNotFoundException -> 0x0055 }
            r3 = r1
            goto L_0x005e
        L_0x0055:
            r3 = move-exception
            r3.printStackTrace()
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
        L_0x005e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: im.status.ethereum.pushnotifications.ForegroundService.createNotificationIntent(android.content.Context):android.content.Intent");
    }
}
