package im.status.ethereum;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.util.Log;
import androidx.core.splashscreen.SplashScreen;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.PermissionListener;
import com.reactnativenavigation.NavigationActivity;
import im.status.ethereum.module.StatusThreadPoolExecutor;
import java.lang.Thread;
import java.util.Properties;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* compiled from: MainActivity.kt */
public final class MainActivity extends NavigationActivity {
    private final int FREQUENCY_OF_REMINDER_IN_PERCENT = 5;
    private final String REJECTED_ROOTED_NOTIFICATION = "rejectedRootedNotification";
    private final int SPLASH_DELAY = 3200;
    private boolean keepSplash = true;
    private PermissionListener mPermissionListener;

    private final void registerUncaughtExceptionHandler(Context context) {
        Thread.setDefaultUncaughtExceptionHandler(new MainActivity$$ExternalSyntheticLambda6(context, Thread.getDefaultUncaughtExceptionHandler()));
    }

    /* access modifiers changed from: private */
    public static final void registerUncaughtExceptionHandler$lambda$2(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        Intrinsics.checkNotNullParameter(context, "$context");
        new Thread(new MainActivity$$ExternalSyntheticLambda7(context, th, uncaughtExceptionHandler, thread)).start();
    }

    /* access modifiers changed from: private */
    public static final void registerUncaughtExceptionHandler$lambda$2$lambda$1(Context context, Throwable th, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Looper.prepare();
        new AlertDialog.Builder(context).setTitle("Error").setMessage(th.toString()).setNegativeButton("Exit", new MainActivity$$ExternalSyntheticLambda8(uncaughtExceptionHandler, thread, th)).show();
        Looper.loop();
    }

    /* access modifiers changed from: private */
    public static final void registerUncaughtExceptionHandler$lambda$2$lambda$1$lambda$0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    private final ActivityManager getActivityManager() {
        Object systemService = getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        return (ActivityManager) systemService;
    }

    private final ActivityManager.MemoryInfo getAvailableMemory(ActivityManager activityManager) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* access modifiers changed from: protected */
    public final void configureStatus() {
        Properties properties = System.getProperties();
        properties.setProperty("http.nonProxyHosts", "localhost|127.0.0.1");
        properties.setProperty("https.nonProxyHosts", "localhost|127.0.0.1");
    }

    private final Intent createNotificationSettingsIntent() {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        } else {
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addCategory("android.intent.category.DEFAULT");
            String packageName = getPackageName();
            intent.setData(Uri.parse("package:" + packageName));
        }
        return intent;
    }

    private final void tryToEmit(String str, WritableMap writableMap) {
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter;
        try {
            Application application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type im.status.ethereum.MainApplication");
            ReactContext currentReactContext = ((MainApplication) application).getReactNativeHost().getReactInstanceManager().getCurrentReactContext();
            if (currentReactContext != null && (rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) currentReactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)) != null) {
                rCTDeviceEventEmitter.emit("url", writableMap);
            }
        } catch (Exception unused) {
        }
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (intent.getDataString() != null) {
            Uri data = intent.getData();
            Intrinsics.checkNotNull(data);
            String scheme = data.getScheme();
            Intrinsics.checkNotNull(scheme);
            if (StringsKt__StringsJVMKt.startsWith$default(scheme, "app-settings", false, 2, (Object) null)) {
                startActivity(createNotificationSettingsIntent());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        SplashScreen installSplashScreen = SplashScreen.Companion.installSplashScreen(this);
        setTheme(C0001R$style.DarkTheme);
        registerUncaughtExceptionHandler(this);
        ActivityManager activityManager = getActivityManager();
        long j = getAvailableMemory(activityManager).availMem;
        int largeMemoryClass = activityManager.getLargeMemoryClass();
        Log.v("RNBootstrap", "Available system memory " + j + ", maximum usable application memory " + largeMemoryClass + "M");
        setSecureFlag();
        super.onCreate((Bundle) null);
        if (!shouldShowRootedNotification()) {
            configureStatus();
        } else {
            new AlertDialog.Builder(this).setMessage(getResources().getString(C0000R$string.root_warning)).setPositiveButton(getResources().getString(C0000R$string.root_okay), new MainActivity$$ExternalSyntheticLambda0(this)).setNegativeButton(getResources().getString(C0000R$string.root_cancel), new MainActivity$$ExternalSyntheticLambda1(this)).setOnCancelListener(new MainActivity$$ExternalSyntheticLambda2(this)).create().show();
        }
        MainActivity$$ExternalSyntheticLambda3 mainActivity$$ExternalSyntheticLambda3 = new MainActivity$$ExternalSyntheticLambda3(this);
        installSplashScreen.setKeepOnScreenCondition(new MainActivity$$ExternalSyntheticLambda4(this));
        new Handler().postDelayed(new MainActivity$$ExternalSyntheticLambda5(this), (long) this.SPLASH_DELAY);
        StatusThreadPoolExecutor.Companion.getInstance().execute(mainActivity$$ExternalSyntheticLambda3);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$3(MainActivity mainActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        mainActivity.rejectRootedNotification();
        dialogInterface.dismiss();
        mainActivity.configureStatus();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$4(MainActivity mainActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        dialogInterface.dismiss();
        mainActivity.finishAffinity();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$5(MainActivity mainActivity, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        dialogInterface.dismiss();
        mainActivity.finishAffinity();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$6(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        System.loadLibrary("status-logs");
        if (mainActivity.getIntent().getData() != null) {
            WritableMap createMap = Arguments.createMap();
            createMap.putString("url", mainActivity.getIntent().getDataString());
            Intrinsics.checkNotNull(createMap);
            mainActivity.tryToEmit("url", createMap);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean onCreate$lambda$7(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        return mainActivity.keepSplash;
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$8(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "this$0");
        mainActivity.keepSplash = false;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Intent intent = new Intent("onConfigurationChanged");
        intent.putExtra("newConfig", configuration);
        sendBroadcast(intent);
    }

    private final boolean shouldShowRootedNotification() {
        if (!RootUtil.INSTANCE.isDeviceRooted()) {
            return false;
        }
        if (!userRejectedRootedNotification() || Math.random() * ((double) 100) < ((double) this.FREQUENCY_OF_REMINDER_IN_PERCENT)) {
            return true;
        }
        return false;
    }

    private final boolean userRejectedRootedNotification() {
        return getPreferences(0).getBoolean(this.REJECTED_ROOTED_NOTIFICATION, false);
    }

    private final void rejectRootedNotification() {
        SharedPreferences.Editor edit = getPreferences(0).edit();
        edit.putBoolean(this.REJECTED_ROOTED_NOTIFICATION, true);
        edit.commit();
    }

    private final void setSecureFlag() {
        if (PreferenceManager.getDefaultSharedPreferences(this).getBoolean("BLANK_PREVIEW", false)) {
            getWindow().addFlags(PKIFailureInfo.certRevoked);
        } else {
            getWindow().clearFlags(PKIFailureInfo.certRevoked);
        }
    }

    public void requestPermissions(String[] strArr, int i, PermissionListener permissionListener) {
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(permissionListener, "listener");
        this.mPermissionListener = permissionListener;
        super.requestPermissions(strArr, i);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        PermissionListener permissionListener = this.mPermissionListener;
        if (permissionListener != null) {
            Intrinsics.checkNotNull(permissionListener);
            if (permissionListener.onRequestPermissionsResult(i, strArr, iArr)) {
                this.mPermissionListener = null;
            }
        }
    }
}
