package im.status.ethereum.module;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.Html;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import im.status.ethereum.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* compiled from: MailManager.kt */
public final class MailManager extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG = "MailManager";
    private final ReactApplicationContext reactContext;
    private final Utils utils;

    /* compiled from: MailManager.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public String getName() {
        return TAG;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MailManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.utils = new Utils(reactApplicationContext);
    }

    @ReactMethod
    public final void mail(ReadableMap readableMap, Callback callback) {
        String str;
        Uri uri;
        ReadableMap readableMap2 = readableMap;
        Callback callback2 = callback;
        Intrinsics.checkNotNullParameter(readableMap2, "options");
        Intrinsics.checkNotNullParameter(callback2, "callback");
        Log.d(TAG, "attempting to send email");
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setSelector(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:")));
        if (readableMap2.hasKey("subject") && !readableMap2.isNull("subject")) {
            intent.putExtra("android.intent.extra.SUBJECT", readableMap2.getString("subject"));
        }
        if (readableMap2.hasKey("body") && !readableMap2.isNull("body")) {
            String string = readableMap2.getString("body");
            if (!readableMap2.hasKey("isHTML") || !readableMap2.getBoolean("isHTML")) {
                intent.putExtra("android.intent.extra.TEXT", string);
            } else {
                intent.putExtra("android.intent.extra.TEXT", Html.fromHtml(string));
            }
        }
        if (readableMap2.hasKey("recipients") && !readableMap2.isNull("recipients")) {
            ReadableArray array = readableMap2.getArray("recipients");
            Utils utils2 = this.utils;
            Intrinsics.checkNotNull(array);
            intent.putExtra("android.intent.extra.EMAIL", utils2.readableArrayToStringArray(array));
        }
        if (readableMap2.hasKey("ccRecipients") && !readableMap2.isNull("ccRecipients")) {
            ReadableArray array2 = readableMap2.getArray("ccRecipients");
            Utils utils3 = this.utils;
            Intrinsics.checkNotNull(array2);
            intent.putExtra("android.intent.extra.CC", utils3.readableArrayToStringArray(array2));
        }
        if (readableMap2.hasKey("bccRecipients") && !readableMap2.isNull("bccRecipients")) {
            ReadableArray array3 = readableMap2.getArray("bccRecipients");
            Utils utils4 = this.utils;
            Intrinsics.checkNotNull(array3);
            intent.putExtra("android.intent.extra.BCC", utils4.readableArrayToStringArray(array3));
        }
        boolean z = true;
        if (readableMap2.hasKey("attachments") && !readableMap2.isNull("attachments")) {
            ReadableArray array4 = readableMap2.getArray("attachments");
            int size = array4 != null ? array4.size() : 0;
            String str2 = this.reactContext.getApplicationContext().getPackageName() + ".rnmail.provider";
            List<ResolveInfo> queryIntentActivities = this.reactContext.getPackageManager().queryIntentActivities(intent, PKIFailureInfo.notAuthorized);
            Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < size) {
                ReadableMap map = array4 != null ? array4.getMap(i) : null;
                if (!((map == null || map.hasKey("path") != z) ? false : z) || map.isNull("path")) {
                    if (!((map == null || map.hasKey("uri") != z) ? false : z) || map.isNull("uri")) {
                        callback2.invoke("not_found");
                        return;
                    } else {
                        uri = Uri.parse(map.getString("uri"));
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    }
                } else {
                    uri = FileProvider.getUriForFile(this.reactContext, str2, new File(map.getString("path")));
                    Intrinsics.checkNotNullExpressionValue(uri, "getUriForFile(...)");
                }
                arrayList.add(uri);
                for (ResolveInfo resolveInfo : queryIntentActivities) {
                    this.reactContext.grantUriPermission(resolveInfo.activityInfo.packageName, uri, 3);
                    array4 = array4;
                }
                ReadableArray readableArray = array4;
                i++;
                z = true;
            }
            intent.addFlags(z ? 1 : 0);
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        }
        List<ResolveInfo> queryIntentActivities2 = this.reactContext.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(queryIntentActivities2, "queryIntentActivities(...)");
        if (queryIntentActivities2.isEmpty()) {
            Log.d(TAG, "not_available");
            callback2.invoke("not_available");
        } else if (queryIntentActivities2.size() == 1) {
            intent.addFlags(268435456);
            try {
                this.reactContext.startActivity(intent);
            } catch (Exception e) {
                String message = e.getMessage();
                Intrinsics.checkNotNull(message);
                Log.e(TAG, message);
                callback2.invoke(BuildConfig.LOG_LEVEL);
            }
        } else {
            if (!readableMap2.hasKey("customChooserTitle") || readableMap2.isNull("customChooserTitle")) {
                str = "Send Mail";
            } else {
                str = readableMap2.getString("customChooserTitle");
                if (str == null) {
                    str = "";
                }
            }
            Intent createChooser = Intent.createChooser(intent, str);
            createChooser.setFlags(268435456);
            try {
                this.reactContext.startActivity(createChooser);
            } catch (Exception e2) {
                String message2 = e2.getMessage();
                Intrinsics.checkNotNull(message2);
                Log.e(TAG, message2);
                callback2.invoke(BuildConfig.LOG_LEVEL);
            }
        }
    }
}
