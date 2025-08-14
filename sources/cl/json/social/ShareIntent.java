package cl.json.social;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import cl.json.ShareFile;
import cl.json.ShareFiles;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.i18n.MessageBundle;

public abstract class ShareIntent {
    protected String chooserTitle = "Share";
    protected ShareFile fileShare;
    protected Intent intent;
    protected ReadableMap options;
    protected final ReactApplicationContext reactContext;

    /* access modifiers changed from: protected */
    public String getComponentClass() {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract String getDefaultWebLink();

    /* access modifiers changed from: protected */
    public abstract String getPackage();

    /* access modifiers changed from: protected */
    public abstract String getPlayStoreLink();

    public ShareIntent(ReactApplicationContext reactApplicationContext) {
        this.reactContext = reactApplicationContext;
        setIntent(new Intent("android.intent.action.SEND"));
        getIntent().setType("text/plain");
    }

    public void open(ReadableMap readableMap) {
        this.options = readableMap;
        if (hasValidKey("isNewTask", readableMap) && readableMap.getBoolean("isNewTask")) {
            getIntent().addFlags(268468224);
        }
        if (hasValidKey("subject", readableMap)) {
            getIntent().putExtra("android.intent.extra.SUBJECT", readableMap.getString("subject"));
        }
        if (hasValidKey("email", readableMap)) {
            getIntent().putExtra("android.intent.extra.EMAIL", new String[]{readableMap.getString("email")});
        }
        if (hasValidKey(MessageBundle.TITLE_ENTRY, readableMap)) {
            this.chooserTitle = readableMap.getString(MessageBundle.TITLE_ENTRY);
        }
        String str = "";
        String string = hasValidKey("message", readableMap) ? readableMap.getString("message") : str;
        if (hasValidKey("social", readableMap)) {
            str = readableMap.getString("social");
        }
        if (str.equals("sms")) {
            String string2 = readableMap.getString("recipient");
            if (!string2.isEmpty()) {
                getIntent().putExtra("address", string2);
            }
        }
        if (str.equals("whatsapp") && readableMap.hasKey("whatsAppNumber")) {
            String string3 = readableMap.getString("whatsAppNumber");
            getIntent().putExtra("jid", string3 + "@s.whatsapp.net");
        }
        if (str.equals("whatsappbusiness") && readableMap.hasKey("whatsAppNumber")) {
            String string4 = readableMap.getString("whatsAppNumber");
            getIntent().putExtra("jid", string4 + "@s.whatsapp.net");
        }
        if (hasValidKey("urls", readableMap)) {
            ShareFiles fileShares = getFileShares(readableMap);
            if (fileShares.isFile()) {
                ArrayList uri = fileShares.getURI();
                getIntent().setAction("android.intent.action.SEND_MULTIPLE");
                getIntent().setType(fileShares.getType());
                getIntent().putParcelableArrayListExtra("android.intent.extra.STREAM", uri);
                getIntent().addFlags(1);
                if (!TextUtils.isEmpty(string)) {
                    getIntent().putExtra("android.intent.extra.TEXT", string);
                }
            } else if (!TextUtils.isEmpty(string)) {
                Intent intent2 = getIntent();
                intent2.putExtra("android.intent.extra.TEXT", string + " " + readableMap.getArray("urls").getString(0));
            } else {
                getIntent().putExtra("android.intent.extra.TEXT", readableMap.getArray("urls").getString(0));
            }
        } else if (hasValidKey("url", readableMap)) {
            ShareFile fileShare2 = getFileShare(readableMap);
            this.fileShare = fileShare2;
            if (fileShare2.isFile()) {
                Uri uri2 = this.fileShare.getURI();
                getIntent().setType(this.fileShare.getType());
                getIntent().putExtra("android.intent.extra.STREAM", uri2);
                getIntent().addFlags(1);
                if (!TextUtils.isEmpty(string)) {
                    getIntent().putExtra("android.intent.extra.TEXT", string);
                }
            } else if (!TextUtils.isEmpty(string)) {
                Intent intent3 = getIntent();
                intent3.putExtra("android.intent.extra.TEXT", string + " " + readableMap.getString("url"));
            } else {
                getIntent().putExtra("android.intent.extra.TEXT", readableMap.getString("url"));
            }
        } else if (!TextUtils.isEmpty(string)) {
            getIntent().putExtra("android.intent.extra.TEXT", string);
        }
    }

    /* access modifiers changed from: protected */
    public ShareFile getFileShare(ReadableMap readableMap) {
        String string = hasValidKey("filename", readableMap) ? readableMap.getString("filename") : null;
        Boolean bool = Boolean.FALSE;
        if (hasValidKey("useInternalStorage", readableMap)) {
            bool = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean bool2 = bool;
        if (hasValidKey("type", readableMap)) {
            return new ShareFile(readableMap.getString("url"), readableMap.getString("type"), string, bool2, this.reactContext);
        }
        return new ShareFile(readableMap.getString("url"), string, bool2, this.reactContext);
    }

    /* access modifiers changed from: protected */
    public ShareFiles getFileShares(ReadableMap readableMap) {
        ArrayList arrayList = new ArrayList();
        if (hasValidKey("filenames", readableMap)) {
            ReadableArray array = readableMap.getArray("filenames");
            for (int i = 0; i < array.size(); i++) {
                arrayList.add(array.getString(i));
            }
        }
        Boolean bool = Boolean.FALSE;
        if (hasValidKey("useInternalStorage", readableMap)) {
            bool = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean bool2 = bool;
        if (hasValidKey("type", readableMap)) {
            return new ShareFiles(readableMap.getArray("urls"), arrayList, readableMap.getString("type"), bool2, this.reactContext);
        }
        return new ShareFiles(readableMap.getArray("urls"), arrayList, bool2, this.reactContext);
    }

    protected static String urlEncode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("URLEncoder.encode() failed for " + str);
        }
    }

    /* access modifiers changed from: protected */
    public Intent[] getIntentsToViewFile(Intent intent2, Uri uri) {
        List<ResolveInfo> queryIntentActivities = this.reactContext.getPackageManager().queryIntentActivities(intent2, 0);
        Intent[] intentArr = new Intent[queryIntentActivities.size()];
        for (int i = 0; i < queryIntentActivities.size(); i++) {
            ResolveInfo resolveInfo = queryIntentActivities.get(i);
            String str = resolveInfo.activityInfo.packageName;
            Intent intent3 = new Intent();
            intent3.setComponent(new ComponentName(str, resolveInfo.activityInfo.name));
            intent3.setAction("android.intent.action.VIEW");
            intent3.setDataAndType(uri, intent2.getType());
            intent3.addFlags(1);
            intentArr[i] = new Intent(intent3);
        }
        return intentArr;
    }

    /* access modifiers changed from: protected */
    public void openIntentChooser() {
        Intent intent2;
        IntentSender intentSender;
        Activity currentActivity = this.reactContext.getCurrentActivity();
        if (currentActivity == null) {
            TargetChosenReceiver.callbackReject("Something went wrong");
            return;
        }
        if (TargetChosenReceiver.isSupported()) {
            intentSender = TargetChosenReceiver.getSharingSenderIntent(this.reactContext);
            intent2 = Intent.createChooser(getIntent(), this.chooserTitle, intentSender);
        } else {
            intent2 = Intent.createChooser(getIntent(), this.chooserTitle);
            intentSender = null;
        }
        intent2.addFlags(1073741824);
        if (hasValidKey("showAppsToView", this.options) && hasValidKey("url", this.options)) {
            Intent intent3 = new Intent("android.intent.action.VIEW");
            intent3.setType(this.fileShare.getType());
            intent2.putExtra("android.intent.extra.INITIAL_INTENTS", getIntentsToViewFile(intent3, this.fileShare.getURI()));
        }
        if (hasValidKey("excludedActivityTypes", this.options)) {
            intent2.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", getExcludedComponentArray(this.options.getArray("excludedActivityTypes")));
            currentActivity.startActivityForResult(intent2, 16845);
        } else {
            currentActivity.startActivityForResult(intent2, 16845);
        }
        if (intentSender == null) {
            WritableMap createMap = Arguments.createMap();
            createMap.putBoolean("success", true);
            createMap.putString("message", "OK");
            TargetChosenReceiver.callbackResolve(createMap);
        }
    }

    public static boolean isPackageInstalled(String str, Context context) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public Intent getIntent() {
        return this.intent;
    }

    /* access modifiers changed from: protected */
    public void setIntent(Intent intent2) {
        this.intent = intent2;
    }

    public static boolean hasValidKey(String str, ReadableMap readableMap) {
        return readableMap != null && readableMap.hasKey(str) && !readableMap.isNull(str);
    }

    private ComponentName[] getExcludedComponentArray(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        Intent intent2 = new Intent(getIntent().getAction());
        intent2.setType(getIntent().getType());
        ArrayList arrayList = new ArrayList();
        List<ResolveInfo> queryIntentActivities = this.reactContext.getPackageManager().queryIntentActivities(intent2, 0);
        for (int i = 0; i < readableArray.size(); i++) {
            String string = readableArray.getString(i);
            for (ResolveInfo next : queryIntentActivities) {
                if (next.activityInfo.packageName.equals(string)) {
                    ActivityInfo activityInfo = next.activityInfo;
                    arrayList.add(new ComponentName(activityInfo.packageName, activityInfo.name));
                }
            }
        }
        return (ComponentName[]) arrayList.toArray(new ComponentName[0]);
    }
}
