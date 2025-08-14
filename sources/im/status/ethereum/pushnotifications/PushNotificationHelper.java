package im.status.ethereum.pushnotifications;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.Person;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.gms.common.GoogleApiAvailability$$ExternalSyntheticApiModelOutline4;
import im.status.ethereum.module.R$drawable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: PushNotificationHelper.kt */
public final class PushNotificationHelper {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public final Application context;
    private final int flag = 335544320;
    private final IntentFilter intentFilter;
    private final Map messageGroups = new LinkedHashMap();
    private final PushNotificationHelper$notificationActionReceiver$1 notificationActionReceiver;
    private final Lazy notificationManager$delegate = LazyKt__LazyJVMKt.lazy(new PushNotificationHelper$notificationManager$2(this));
    private final Map persons = new LinkedHashMap();

    /* compiled from: PushNotificationHelper.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String getNotificationDefaultChannelId() {
        return "status-im-notifications";
    }

    public PushNotificationHelper(Application application, IntentFilter intentFilter2) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(intentFilter2, "intentFilter");
        this.context = application;
        this.intentFilter = intentFilter2;
        registerBroadcastReceiver();
        this.notificationActionReceiver = new PushNotificationHelper$notificationActionReceiver$1(this);
    }

    private final NotificationManager getNotificationManager() {
        Object value = this.notificationManager$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (NotificationManager) value;
    }

    private final void registerBroadcastReceiver() {
        IntentFilter intentFilter2 = this.intentFilter;
        intentFilter2.addAction("im.status.ethereum.module.DELETE_NOTIFICATION");
        intentFilter2.addAction("im.status.ethereum.module.TAP_STOP");
        Intent unused = this.context.registerReceiver(this.notificationActionReceiver, this.intentFilter, 2);
        Log.e(PushNotification.LOG_TAG, "Broadcast Receiver registered");
    }

    public final Intent getOpenAppIntent(String str) {
        ComponentName component;
        String className;
        Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(this.context.getPackageName());
        if (launchIntentForPackage == null || (component = launchIntentForPackage.getComponent()) == null || (className = component.getClassName()) == null) {
            return null;
        }
        try {
            Intent intent = new Intent(this.context, Class.forName(className));
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(335544320);
            if (str != null) {
                intent.setData(Uri.parse(str));
            }
            return intent;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Class getMainActivityClass() {
        ComponentName component;
        String className;
        Intent launchIntentForPackage = this.context.getPackageManager().getLaunchIntentForPackage(this.context.getPackageName());
        if (launchIntentForPackage == null || (component = launchIntentForPackage.getComponent()) == null || (className = component.getClassName()) == null) {
            return null;
        }
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0058 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isApplicationInForeground() {
        /*
            r6 = this;
            android.app.Application r0 = r6.context
            java.lang.String r1 = "activity"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            java.util.List r0 = r0.getRunningAppProcesses()
            r1 = 0
            if (r0 != 0) goto L_0x0017
            return r1
        L_0x0017:
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x001e
            goto L_0x0059
        L_0x001e:
            java.util.Iterator r0 = r0.iterator()
        L_0x0022:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0059
            java.lang.Object r2 = r0.next()
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
            java.lang.String r3 = r2.processName
            android.app.Application r4 = r6.context
            java.lang.String r4 = r4.getPackageName()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            r4 = 1
            if (r3 == 0) goto L_0x0055
            int r3 = r2.importance
            r5 = 100
            if (r3 != r5) goto L_0x0055
            java.lang.String[] r2 = r2.pkgList
            java.lang.String r3 = "pkgList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            int r2 = r2.length
            if (r2 != 0) goto L_0x004f
            r2 = r4
            goto L_0x0050
        L_0x004f:
            r2 = r1
        L_0x0050:
            r2 = r2 ^ r4
            if (r2 == 0) goto L_0x0055
            r2 = r4
            goto L_0x0056
        L_0x0055:
            r2 = r1
        L_0x0056:
            if (r2 == 0) goto L_0x0022
            r1 = r4
        L_0x0059:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: im.status.ethereum.pushnotifications.PushNotificationHelper.isApplicationInForeground():boolean");
    }

    private final Bitmap getCircleBitmap(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-65536);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawOval(rectF, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        bitmap.recycle();
        return createBitmap;
    }

    /* compiled from: PushNotificationHelper.kt */
    public static final class StatusMessage {
        private final Person author;
        private final String id;
        private final String text;
        private final long timestamp;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StatusMessage)) {
                return false;
            }
            StatusMessage statusMessage = (StatusMessage) obj;
            return Intrinsics.areEqual(this.id, statusMessage.id) && Intrinsics.areEqual(this.author, statusMessage.author) && this.timestamp == statusMessage.timestamp && Intrinsics.areEqual(this.text, statusMessage.text);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.author.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.text.hashCode();
        }

        public String toString() {
            String str = this.id;
            Person person = this.author;
            long j = this.timestamp;
            String str2 = this.text;
            return "StatusMessage(id=" + str + ", author=" + person + ", timestamp=" + j + ", text=" + str2 + ")";
        }

        public StatusMessage(String str, Person person, long j, String str2) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(person, "author");
            Intrinsics.checkNotNullParameter(str2, TextBundle.TEXT_ENTRY);
            this.id = str;
            this.author = person;
            this.timestamp = j;
            this.text = str2;
        }

        public final String getId() {
            return this.id;
        }

        public final Person getAuthor() {
            return this.author;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* compiled from: PushNotificationHelper.kt */
    public final class StatusMessageGroup {
        private final List _messages = new ArrayList();
        private final String id;
        final /* synthetic */ PushNotificationHelper this$0;

        public StatusMessageGroup(PushNotificationHelper pushNotificationHelper, String str) {
            Intrinsics.checkNotNullParameter(str, "id");
            this.this$0 = pushNotificationHelper;
            this.id = str;
        }

        public final List getMessages() {
            return CollectionsKt___CollectionsKt.toList(this._messages);
        }

        public final void addMessage(StatusMessage statusMessage) {
            Intrinsics.checkNotNullParameter(statusMessage, "message");
            this._messages.add(statusMessage);
        }

        public final void removeMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "id");
            boolean unused = CollectionsKt__MutableCollectionsKt.removeAll(this._messages, new PushNotificationHelper$StatusMessageGroup$removeMessage$1(str));
        }
    }

    private final Person getPerson(Bundle bundle) {
        Person build = new Person.Builder().setName(bundle.getString("name")).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    private final StatusMessage createMessage(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("notificationAuthor");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        Person person = getPerson(bundle2);
        long j = (long) bundle.getDouble("timestamp");
        String string = bundle.getString("id");
        String str = string == null ? "" : string;
        String string2 = bundle.getString("message");
        if (string2 == null) {
            string2 = "";
        }
        return new StatusMessage(str, person, j, string2);
    }

    private final PendingIntent createGroupOnDismissedIntent(Context context2, int i, String str, String str2) {
        Intent intent = new Intent("im.status.ethereum.module.DELETE_NOTIFICATION");
        intent.putExtra("im.status.ethereum.deepLink", str2);
        intent.putExtra("im.status.ethereum.groupId", str);
        PendingIntent broadcast = PendingIntent.getBroadcast(context2.getApplicationContext(), i, intent, this.flag);
        Intrinsics.checkNotNullExpressionValue(broadcast, "let(...)");
        return broadcast;
    }

    private final PendingIntent createGroupOnTapIntent(Context context2, int i, String str, String str2) {
        Intent openAppIntent = getOpenAppIntent(str2);
        PendingIntent activity = openAppIntent != null ? PendingIntent.getActivity(context2.getApplicationContext(), i, openAppIntent, this.flag) : null;
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Could not create open app intent");
    }

    private final PendingIntent createOnTapIntent(Context context2, int i, String str) {
        Intent openAppIntent = getOpenAppIntent(str);
        PendingIntent activity = openAppIntent != null ? PendingIntent.getActivity(context2.getApplicationContext(), i, openAppIntent, this.flag) : null;
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Could not create open app intent");
    }

    private final PendingIntent createOnDismissedIntent(Context context2, int i, String str) {
        Intent intent = new Intent("im.status.ethereum.module.DELETE_NOTIFICATION");
        intent.putExtra("im.status.ethereum.deepLink", str);
        PendingIntent broadcast = PendingIntent.getBroadcast(context2.getApplicationContext(), i, intent, this.flag);
        Intrinsics.checkNotNullExpressionValue(broadcast, "let(...)");
        return broadcast;
    }

    public final void removeStatusMessage(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("conversationId");
        if (string != null) {
            Map map = this.messageGroups;
            Object obj = map.get(string);
            if (obj == null) {
                obj = new StatusMessageGroup(this, string);
                map.put(string, obj);
            }
            StatusMessageGroup statusMessageGroup = (StatusMessageGroup) obj;
            String string2 = bundle.getString("id");
            if (string2 != null) {
                statusMessageGroup.removeMessage(string2);
            }
            showMessages(bundle);
        }
    }

    public final void addStatusMessage(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("conversationId");
        if (string != null) {
            Map map = this.messageGroups;
            Object obj = map.get(string);
            if (obj == null) {
                obj = new StatusMessageGroup(this, string);
                map.put(string, obj);
            }
            ((StatusMessageGroup) obj).addMessage(createMessage(bundle));
            showMessages(bundle);
        }
    }

    public final void showMessages(Bundle bundle) {
        StatusMessageGroup statusMessageGroup;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("conversationId");
        if (string != null && (statusMessageGroup = (StatusMessageGroup) this.messageGroups.get(string)) != null) {
            NotificationCompat.MessagingStyle messagingStyle = new NotificationCompat.MessagingStyle("Me");
            if (statusMessageGroup.getMessages().isEmpty()) {
                getNotificationManager().cancel(string.hashCode());
                return;
            }
            for (StatusMessage statusMessage : statusMessageGroup.getMessages()) {
                messagingStyle.addMessage(statusMessage.getText(), statusMessage.getTimestamp(), statusMessage.getAuthor());
            }
            String string2 = bundle.getString(MessageBundle.TITLE_ENTRY);
            if (string2 != null) {
                messagingStyle.setConversationTitle(string2);
            }
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this.context, "status-im-notifications");
            builder.setSmallIcon(R$drawable.ic_stat_notify_status);
            builder.setPriority(1);
            builder.setCategory("msg");
            builder.setStyle(messagingStyle);
            builder.setGroup(string);
            builder.setOnlyAlertOnce(true);
            builder.setGroupSummary(true);
            builder.setContentIntent(createGroupOnTapIntent(this.context, string.hashCode(), string, bundle.getString("deepLink")));
            builder.setDeleteIntent(createGroupOnDismissedIntent(this.context, string.hashCode(), string, bundle.getString("deepLink")));
            builder.setNumber(statusMessageGroup.getMessages().size() + 1);
            builder.setAutoCancel(true);
            builder.setVibrate(new long[0]);
            getNotificationManager().notify(string.hashCode(), builder.build());
        }
    }

    public final boolean checkOrCreateChannel(NotificationManager notificationManager, String str, String str2, String str3, Uri uri, int i, long[] jArr, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "channelId");
        boolean z3 = false;
        if (Build.VERSION.SDK_INT >= 26 && notificationManager != null) {
            NotificationChannel m = notificationManager.getNotificationChannel(str);
            if ((m != null || str2 == null || str3 == null) && (m == null || ((str2 == null || Intrinsics.areEqual(m.getName(), str2)) && (str3 == null || Intrinsics.areEqual(m.getDescription(), str3))))) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                ForegroundService$$ExternalSyntheticApiModelOutline2.m();
                NotificationChannel m2 = GoogleApiAvailability$$ExternalSyntheticApiModelOutline4.m(str, str2, i);
                m2.setDescription(str3);
                m2.enableLights(true);
                if (jArr != null) {
                    z3 = true;
                }
                m2.enableVibration(z3);
                m2.setVibrationPattern(jArr);
                m2.setShowBadge(z);
                if (uri != null) {
                    m2.setSound(uri, new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
                } else {
                    m2.setSound((Uri) null, (AudioAttributes) null);
                }
                notificationManager.createNotificationChannel(m2);
                return true;
            }
        }
        return false;
    }

    public final boolean createChannel(ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(readableMap, "channelInfo");
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        NotificationManager notificationManager = getNotificationManager();
        String string = readableMap.getString("channelId");
        if (string == null) {
            return false;
        }
        return checkOrCreateChannel(notificationManager, string, readableMap.getString("channelName"), readableMap.hasKey("channelDescription") ? readableMap.getString("channelDescription") : "", getSoundUri(readableMap.hasKey("soundName") ? readableMap.getString("soundName") : "default"), readableMap.hasKey("importance") ? readableMap.getInt("importance") : 4, (!readableMap.hasKey("vibrate") || !readableMap.getBoolean("vibrate")) ? null : new long[]{300}, readableMap.hasKey("showBadge") && readableMap.getBoolean("showBadge"));
    }

    private final Uri getSoundUri(String str) {
        int i;
        if (str == null || StringsKt__StringsJVMKt.equals(str, "default", true)) {
            Uri defaultUri = RingtoneManager.getDefaultUri(2);
            Intrinsics.checkNotNull(defaultUri);
            return defaultUri;
        }
        Resources resources = this.context.getResources();
        String packageName = this.context.getPackageName();
        if (resources.getIdentifier(str, "raw", packageName) != 0) {
            i = resources.getIdentifier(str, "raw", packageName);
        } else {
            i = resources.getIdentifier(StringsKt__StringsKt.substringBeforeLast$default(str, '.', (String) null, 2, (Object) null), "raw", packageName);
        }
        Uri parse = Uri.parse("android.resource://" + packageName + "/" + i);
        Intrinsics.checkNotNull(parse);
        return parse;
    }

    private final void removeGroup(String str) {
        this.messageGroups.remove(str);
    }

    /* access modifiers changed from: private */
    public final void cleanGroup(String str) {
        removeGroup(str);
        if (this.messageGroups.isEmpty()) {
            getNotificationManager().cancelAll();
        }
    }

    public final void start() {
        Log.e(PushNotification.LOG_TAG, "Starting Foreground Service");
        Intent intent = new Intent(this.context, ForegroundService.class);
        if (Build.VERSION.SDK_INT >= 26) {
            ComponentName unused = this.context.startForegroundService(intent);
        } else {
            this.context.startService(intent);
        }
        registerBroadcastReceiver();
    }

    public final void stop() {
        Log.e(PushNotification.LOG_TAG, "Stopping Foreground Service");
        getNotificationManager().cancelAll();
        this.context.stopService(new Intent(this.context, ForegroundService.class));
        this.context.unregisterReceiver(this.notificationActionReceiver);
    }

    public final void sendToNotificationCentre(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        PushNotificationPicturesAggregator pushNotificationPicturesAggregator = new PushNotificationPicturesAggregator(new PushNotificationHelper$sendToNotificationCentre$aggregator$1(this, bundle));
        pushNotificationPicturesAggregator.setLargeIconUrl(this.context, bundle.getString("largeIconUrl"));
        pushNotificationPicturesAggregator.setBigPictureUrl(this.context, bundle.getString("bigPictureUrl"));
    }

    public final void handleConversation(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getBoolean("deleted")) {
            removeStatusMessage(bundle);
        } else {
            addStatusMessage(bundle);
        }
    }

    public final void clearMessageNotifications(String str) {
        Intrinsics.checkNotNullParameter(str, "conversationId");
        getNotificationManager().cancel(str.hashCode());
        cleanGroup(str);
    }

    public final void clearAllMessageNotifications() {
        getNotificationManager().cancelAll();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01da A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01e0 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01f7 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0240 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0255 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0121 A[Catch:{ Exception -> 0x027f }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0168 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0173 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0191 A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01bf A[Catch:{ Exception -> 0x027d }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01cf A[Catch:{ Exception -> 0x027d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void sendToNotificationCentreWithPicture(android.os.Bundle r19, android.graphics.Bitmap r20, android.graphics.Bitmap r21) {
        /*
            r18 = this;
            r7 = r18
            r0 = r19
            r8 = r21
            java.lang.String r9 = "tag"
            java.lang.String r10 = "deepLink"
            java.lang.String r11 = "message"
            java.lang.String r1 = "groupSummary"
            java.lang.String r12 = "PushNotification"
            java.lang.String r2 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.Class r2 = r18.getMainActivityClass()     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x0021
            java.lang.String r0 = "No activity class found for the notification"
            android.util.Log.e(r12, r0)     // Catch:{ Exception -> 0x027f }
            return
        L_0x0021:
            java.lang.String r2 = "isConversation"
            boolean r2 = r0.getBoolean(r2)     // Catch:{ Exception -> 0x027f }
            if (r2 == 0) goto L_0x002d
            r18.handleConversation(r19)     // Catch:{ Exception -> 0x027f }
            return
        L_0x002d:
            java.lang.String r2 = r0.getString(r11)     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x0048
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x027f }
            r1.<init>()     // Catch:{ Exception -> 0x027f }
            java.lang.String r2 = "Ignore this message if you sent data-only notification. Cannot send to notification centre because there is no 'message' field in: "
            r1.append(r2)     // Catch:{ Exception -> 0x027f }
            r1.append(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = r1.toString()     // Catch:{ Exception -> 0x027f }
            android.util.Log.d(r12, r0)     // Catch:{ Exception -> 0x027f }
            return
        L_0x0048:
            java.lang.String r2 = "id"
            java.lang.String r13 = r0.getString(r2)     // Catch:{ Exception -> 0x027f }
            if (r13 != 0) goto L_0x0056
            java.lang.String r0 = "No notification ID specified for the notification"
            android.util.Log.e(r12, r0)     // Catch:{ Exception -> 0x027f }
            return
        L_0x0056:
            android.app.Application r2 = r7.context     // Catch:{ Exception -> 0x027f }
            android.content.res.Resources r5 = r2.getResources()     // Catch:{ Exception -> 0x027f }
            android.app.Application r2 = r7.context     // Catch:{ Exception -> 0x027f }
            java.lang.String r6 = r2.getPackageName()     // Catch:{ Exception -> 0x027f }
            java.lang.String r2 = "title"
            java.lang.String r2 = r0.getString(r2)     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x007e
            android.app.Application r2 = r7.context     // Catch:{ Exception -> 0x027f }
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()     // Catch:{ Exception -> 0x027f }
            android.app.Application r3 = r7.context     // Catch:{ Exception -> 0x027f }
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch:{ Exception -> 0x027f }
            java.lang.CharSequence r2 = r3.getApplicationLabel(r2)     // Catch:{ Exception -> 0x027f }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x027f }
        L_0x007e:
            r14 = r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)     // Catch:{ Exception -> 0x027f }
            java.lang.String r2 = "priority"
            java.lang.String r2 = r0.getString(r2)     // Catch:{ Exception -> 0x027f }
            java.lang.String r3 = "this as java.lang.String).toLowerCase()"
            if (r2 == 0) goto L_0x0094
            java.lang.String r2 = r2.toLowerCase()     // Catch:{ Exception -> 0x027f }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch:{ Exception -> 0x027f }
            goto L_0x0095
        L_0x0094:
            r2 = 0
        L_0x0095:
            if (r2 == 0) goto L_0x00d2
            int r17 = r2.hashCode()     // Catch:{ Exception -> 0x027f }
            switch(r17) {
                case 107348: goto L_0x00c7;
                case 107876: goto L_0x00bc;
                case 108114: goto L_0x00b1;
                case 3202466: goto L_0x00aa;
                case 1544803905: goto L_0x009f;
                default: goto L_0x009e;
            }     // Catch:{ Exception -> 0x027f }
        L_0x009e:
            goto L_0x00d2
        L_0x009f:
            java.lang.String r15 = "default"
            boolean r2 = r2.equals(r15)     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x00a8
            goto L_0x00d2
        L_0x00a8:
            r2 = 0
            goto L_0x00d3
        L_0x00aa:
            java.lang.String r15 = "high"
            boolean r2 = r2.equals(r15)     // Catch:{ Exception -> 0x027f }
            goto L_0x00d2
        L_0x00b1:
            java.lang.String r15 = "min"
            boolean r2 = r2.equals(r15)     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x00ba
            goto L_0x00d2
        L_0x00ba:
            r2 = -2
            goto L_0x00d3
        L_0x00bc:
            java.lang.String r15 = "max"
            boolean r2 = r2.equals(r15)     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x00c5
            goto L_0x00d2
        L_0x00c5:
            r2 = 2
            goto L_0x00d3
        L_0x00c7:
            java.lang.String r15 = "low"
            boolean r2 = r2.equals(r15)     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x00d0
            goto L_0x00d2
        L_0x00d0:
            r2 = -1
            goto L_0x00d3
        L_0x00d2:
            r2 = 1
        L_0x00d3:
            java.lang.String r15 = "visibility"
            java.lang.String r15 = r0.getString(r15)     // Catch:{ Exception -> 0x027f }
            if (r15 == 0) goto L_0x00e4
            java.lang.String r15 = r15.toLowerCase()     // Catch:{ Exception -> 0x027f }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r15, r3)     // Catch:{ Exception -> 0x027f }
            goto L_0x00e5
        L_0x00e4:
            r15 = 0
        L_0x00e5:
            if (r15 == 0) goto L_0x0118
            int r3 = r15.hashCode()     // Catch:{ Exception -> 0x027f }
            r4 = -977423767(0xffffffffc5bdb269, float:-6070.3013)
            if (r3 == r4) goto L_0x010d
            r4 = -906277200(0xffffffffc9fb4eb0, float:-2058710.0)
            if (r3 == r4) goto L_0x0102
            r4 = -314497661(0xffffffffed412583, float:-3.7359972E27)
            if (r3 == r4) goto L_0x00fb
            goto L_0x0118
        L_0x00fb:
            java.lang.String r3 = "private"
            boolean r3 = r15.equals(r3)     // Catch:{ Exception -> 0x027f }
            goto L_0x0118
        L_0x0102:
            java.lang.String r3 = "secret"
            boolean r3 = r15.equals(r3)     // Catch:{ Exception -> 0x027f }
            if (r3 != 0) goto L_0x010b
            goto L_0x0118
        L_0x010b:
            r15 = -1
            goto L_0x0119
        L_0x010d:
            java.lang.String r3 = "public"
            boolean r3 = r15.equals(r3)     // Catch:{ Exception -> 0x027f }
            if (r3 != 0) goto L_0x0116
            goto L_0x0118
        L_0x0116:
            r15 = 1
            goto L_0x0119
        L_0x0118:
            r15 = 0
        L_0x0119:
            java.lang.String r3 = "channelId"
            java.lang.String r3 = r0.getString(r3)     // Catch:{ Exception -> 0x027f }
            if (r3 != 0) goto L_0x0125
            java.lang.String r3 = r18.getNotificationDefaultChannelId()     // Catch:{ Exception -> 0x027f }
        L_0x0125:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch:{ Exception -> 0x027f }
            androidx.core.app.NotificationCompat$Builder r4 = new androidx.core.app.NotificationCompat$Builder     // Catch:{ Exception -> 0x027f }
            r16 = r12
            android.app.Application r12 = r7.context     // Catch:{ Exception -> 0x027d }
            r4.<init>(r12, r3)     // Catch:{ Exception -> 0x027d }
            r4.setContentTitle(r14)     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = "ticker"
            java.lang.String r3 = r0.getString(r3)     // Catch:{ Exception -> 0x027d }
            r4.setTicker(r3)     // Catch:{ Exception -> 0x027d }
            r4.setVisibility(r15)     // Catch:{ Exception -> 0x027d }
            r4.setPriority(r2)     // Catch:{ Exception -> 0x027d }
            java.lang.String r2 = "autoCancel"
            r3 = 1
            boolean r2 = r0.getBoolean(r2, r3)     // Catch:{ Exception -> 0x027d }
            r4.setAutoCancel(r2)     // Catch:{ Exception -> 0x027d }
            java.lang.String r2 = "onlyAlertOnce"
            r3 = 0
            boolean r2 = r0.getBoolean(r2, r3)     // Catch:{ Exception -> 0x027d }
            r4.setOnlyAlertOnce(r2)     // Catch:{ Exception -> 0x027d }
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = "showWhen"
            r12 = 1
            boolean r3 = r0.getBoolean(r3, r12)     // Catch:{ Exception -> 0x027d }
            r4.setShowWhen(r3)     // Catch:{ Exception -> 0x027d }
            r3 = 26
            r12 = 4
            if (r2 < r3) goto L_0x016b
            r4.setDefaults(r12)     // Catch:{ Exception -> 0x027d }
        L_0x016b:
            java.lang.String r2 = "group"
            java.lang.String r2 = r0.getString(r2)     // Catch:{ Exception -> 0x027d }
            if (r2 == 0) goto L_0x0176
            r4.setGroup(r2)     // Catch:{ Exception -> 0x027d }
        L_0x0176:
            boolean r2 = r0.containsKey(r1)     // Catch:{ Exception -> 0x027d }
            if (r2 != 0) goto L_0x0182
            boolean r2 = r0.getBoolean(r1)     // Catch:{ Exception -> 0x027d }
            if (r2 == 0) goto L_0x0189
        L_0x0182:
            boolean r1 = r0.getBoolean(r1)     // Catch:{ Exception -> 0x027d }
            r4.setGroupSummary(r1)     // Catch:{ Exception -> 0x027d }
        L_0x0189:
            java.lang.String r1 = "number"
            java.lang.String r1 = r0.getString(r1)     // Catch:{ Exception -> 0x027d }
            if (r1 == 0) goto L_0x01a1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch:{ Exception -> 0x027d }
            java.lang.Integer r1 = kotlin.text.StringsKt__StringNumberConversionsKt.toIntOrNull(r1)     // Catch:{ Exception -> 0x027d }
            if (r1 == 0) goto L_0x01a1
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x027d }
            r4.setNumber(r1)     // Catch:{ Exception -> 0x027d }
        L_0x01a1:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch:{ Exception -> 0x027d }
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch:{ Exception -> 0x027d }
            int r1 = r7.findSmallIconResourceId(r5, r6, r0)     // Catch:{ Exception -> 0x027d }
            r4.setSmallIcon(r1)     // Catch:{ Exception -> 0x027d }
            r1 = r18
            r2 = r4
            r3 = r20
            r15 = r4
            r4 = r19
            r1.configureLargeIcon(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x027d }
            java.lang.String r1 = r0.getString(r11)     // Catch:{ Exception -> 0x027d }
            if (r1 != 0) goto L_0x01c1
            java.lang.String r1 = ""
        L_0x01c1:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch:{ Exception -> 0x027d }
            r15.setContentText(r1)     // Catch:{ Exception -> 0x027d }
            java.lang.String r2 = "subText"
            java.lang.String r2 = r0.getString(r2)     // Catch:{ Exception -> 0x027d }
            if (r2 == 0) goto L_0x01d2
            r15.setSubText(r2)     // Catch:{ Exception -> 0x027d }
        L_0x01d2:
            java.lang.String r2 = "bigText"
            java.lang.String r2 = r0.getString(r2)     // Catch:{ Exception -> 0x027d }
            if (r2 != 0) goto L_0x01db
            r2 = r1
        L_0x01db:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch:{ Exception -> 0x027d }
            if (r8 == 0) goto L_0x01f7
            androidx.core.app.NotificationCompat$BigPictureStyle r2 = new androidx.core.app.NotificationCompat$BigPictureStyle     // Catch:{ Exception -> 0x027d }
            r2.<init>()     // Catch:{ Exception -> 0x027d }
            androidx.core.app.NotificationCompat$BigPictureStyle r2 = r2.bigPicture(r8)     // Catch:{ Exception -> 0x027d }
            androidx.core.app.NotificationCompat$BigPictureStyle r2 = r2.setBigContentTitle(r14)     // Catch:{ Exception -> 0x027d }
            androidx.core.app.NotificationCompat$BigPictureStyle r1 = r2.setSummaryText(r1)     // Catch:{ Exception -> 0x027d }
            java.lang.String r2 = "setSummaryText(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch:{ Exception -> 0x027d }
            goto L_0x0205
        L_0x01f7:
            androidx.core.app.NotificationCompat$BigTextStyle r1 = new androidx.core.app.NotificationCompat$BigTextStyle     // Catch:{ Exception -> 0x027d }
            r1.<init>()     // Catch:{ Exception -> 0x027d }
            androidx.core.app.NotificationCompat$BigTextStyle r1 = r1.bigText(r2)     // Catch:{ Exception -> 0x027d }
            java.lang.String r2 = "bigText(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch:{ Exception -> 0x027d }
        L_0x0205:
            r15.setStyle(r1)     // Catch:{ Exception -> 0x027d }
            int r1 = r13.hashCode()     // Catch:{ Exception -> 0x027d }
            android.app.Application r2 = r7.context     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = r0.getString(r10)     // Catch:{ Exception -> 0x027d }
            android.app.PendingIntent r2 = r7.createOnTapIntent(r2, r1, r3)     // Catch:{ Exception -> 0x027d }
            r15.setContentIntent(r2)     // Catch:{ Exception -> 0x027d }
            android.app.Application r2 = r7.context     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = r0.getString(r10)     // Catch:{ Exception -> 0x027d }
            android.app.PendingIntent r2 = r7.createOnDismissedIntent(r2, r1, r3)     // Catch:{ Exception -> 0x027d }
            r15.setDeleteIntent(r2)     // Catch:{ Exception -> 0x027d }
            r7.configureSoundAndVibration(r15, r0)     // Catch:{ Exception -> 0x027d }
            java.lang.String r2 = "ongoing"
            r3 = 0
            boolean r2 = r0.getBoolean(r2, r3)     // Catch:{ Exception -> 0x027d }
            r15.setOngoing(r2)     // Catch:{ Exception -> 0x027d }
            java.lang.String r2 = "call"
            r15.setCategory(r2)     // Catch:{ Exception -> 0x027d }
            java.lang.String r2 = "color"
            java.lang.String r2 = r0.getString(r2)     // Catch:{ Exception -> 0x027d }
            if (r2 == 0) goto L_0x0247
            int r2 = android.graphics.Color.parseColor(r2)     // Catch:{ Exception -> 0x027d }
            r15.setColor(r2)     // Catch:{ Exception -> 0x027d }
        L_0x0247:
            boolean r2 = r18.isApplicationInForeground()     // Catch:{ Exception -> 0x027d }
            if (r2 == 0) goto L_0x0255
            java.lang.String r2 = "ignoreInForeground"
            boolean r2 = r0.getBoolean(r2)     // Catch:{ Exception -> 0x027d }
            if (r2 != 0) goto L_0x0289
        L_0x0255:
            android.app.Notification r2 = r15.build()     // Catch:{ Exception -> 0x027d }
            java.lang.String r3 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch:{ Exception -> 0x027d }
            int r3 = r2.defaults     // Catch:{ Exception -> 0x027d }
            r3 = r3 | r12
            r2.defaults = r3     // Catch:{ Exception -> 0x027d }
            boolean r3 = r0.containsKey(r9)     // Catch:{ Exception -> 0x027d }
            if (r3 == 0) goto L_0x0275
            android.app.NotificationManager r3 = r18.getNotificationManager()     // Catch:{ Exception -> 0x027d }
            java.lang.String r0 = r0.getString(r9)     // Catch:{ Exception -> 0x027d }
            r3.notify(r0, r1, r2)     // Catch:{ Exception -> 0x027d }
            goto L_0x0289
        L_0x0275:
            android.app.NotificationManager r0 = r18.getNotificationManager()     // Catch:{ Exception -> 0x027d }
            r0.notify(r1, r2)     // Catch:{ Exception -> 0x027d }
            goto L_0x0289
        L_0x027d:
            r0 = move-exception
            goto L_0x0282
        L_0x027f:
            r0 = move-exception
            r16 = r12
        L_0x0282:
            java.lang.String r1 = "Failed to send push notification"
            r2 = r16
            android.util.Log.e(r2, r1, r0)
        L_0x0289:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: im.status.ethereum.pushnotifications.PushNotificationHelper.sendToNotificationCentreWithPicture(android.os.Bundle, android.graphics.Bitmap, android.graphics.Bitmap):void");
    }

    private final int findSmallIconResourceId(Resources resources, String str, Bundle bundle) {
        String string = bundle.getString("smallIcon");
        boolean z = false;
        if (!(string == null || string.length() == 0)) {
            return resources.getIdentifier(string, "mipmap", str);
        }
        if (string == null) {
            return resources.getIdentifier("ic_stat_notify_status", "drawable", str);
        }
        Integer valueOf = Integer.valueOf(resources.getIdentifier("ic_launcher", "mipmap", str));
        if (valueOf.intValue() != 0) {
            z = true;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 17301659;
    }

    private final void configureLargeIcon(NotificationCompat.Builder builder, Bitmap bitmap, Bundle bundle, Resources resources, String str) {
        String string;
        int i;
        if (bitmap == null) {
            String string2 = bundle.getString("largeIcon");
            if (!(string2 == null || string2.length() == 0)) {
                i = resources.getIdentifier(string2, "mipmap", str);
            } else {
                i = string2 == null ? resources.getIdentifier("ic_launcher", "mipmap", str) : 0;
            }
            if (i != 0) {
                bitmap = BitmapFactory.decodeResource(resources, i);
            }
        }
        Bundle bundle2 = bundle.getBundle("notificationAuthor");
        if (!(bundle2 == null || (string = bundle2.getString("icon")) == null)) {
            byte[] decode = Base64.decode((String) StringsKt__StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null).get(1), 0);
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
            Intrinsics.checkNotNull(decodeByteArray);
            if (builder.setLargeIcon(getCircleBitmap(decodeByteArray)) != null) {
                return;
            }
        }
        if (bitmap != null) {
            builder.setLargeIcon(bitmap);
        }
    }

    private final void configureSoundAndVibration(NotificationCompat.Builder builder, Bundle bundle) {
        Uri uri;
        if (!bundle.containsKey("playSound") || bundle.getBoolean("playSound")) {
            String string = bundle.getString("soundName");
            if (string == null) {
                string = "default";
            }
            uri = getSoundUri(string);
            builder.setSound(uri);
        } else {
            uri = null;
        }
        if (uri == null || Build.VERSION.SDK_INT >= 26) {
            builder.setSound((Uri) null);
        }
        if (!bundle.containsKey("vibrate") || bundle.getBoolean("vibrate")) {
            long j = 300;
            long j2 = bundle.containsKey("vibration") ? (long) bundle.getDouble("vibration") : 300;
            if (j2 != 0) {
                j = j2;
            }
            builder.setVibrate(new long[]{0, j});
        }
    }
}
