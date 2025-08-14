package im.status.ethereum.module;

import android.os.Environment;
import android.text.format.DateFormat;
import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import im.status.ethereum.module.StatusBackendClient;
import java.io.File;
import java.util.function.Supplier;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Utils.kt */
public final class Utils extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final String LOGS_DIRECTORY_NAME = "logs";
    private static final String TAG = "Utils";
    private final ReactApplicationContext reactContext;

    /* compiled from: Utils.kt */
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
    public Utils(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    public final String getNoBackupDirectory() {
        StatusBackendClient instance = StatusBackendClient.Companion.getInstance();
        if (instance == null || !instance.getServerEnabled() || instance.getRootDataDir() == null) {
            String absolutePath = this.reactContext.getNoBackupFilesDir().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        String rootDataDir = instance.getRootDataDir();
        Intrinsics.checkNotNull(rootDataDir);
        return rootDataDir;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String backupDisabledDataDir() {
        return getNoBackupDirectory();
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String getMMKVStoragePath() {
        String absolutePath = this.reactContext.getNoBackupFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return pathCombine(absolutePath, "/mmkv");
    }

    public final File getLogDirectory(boolean z) {
        if (!z) {
            return new File(getNoBackupDirectory(), LOGS_DIRECTORY_NAME);
        }
        StatusBackendClient instance = StatusBackendClient.Companion.getInstance();
        if (instance == null || !instance.getServerEnabled() || instance.getRootDataDir() == null) {
            return this.reactContext.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        }
        String rootDataDir = instance.getRootDataDir();
        Intrinsics.checkNotNull(rootDataDir);
        return new File(rootDataDir, LOGS_DIRECTORY_NAME);
    }

    public final String getKeyUID(String str) {
        Intrinsics.checkNotNullParameter(str, "json");
        String string = new JSONObject(str).getString("key-uid");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String pathCombine(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "path1");
        Intrinsics.checkNotNullParameter(str2, "path2");
        String absolutePath = new File(str, str2).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final String getKeyStorePath(String str) {
        Intrinsics.checkNotNullParameter(str, "keyUID");
        return pathCombine(pathCombine(getNoBackupDirectory(), "/keystore"), str);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String keystoreDir() {
        return pathCombine(getNoBackupDirectory(), "keystore");
    }

    public final void migrateKeyStoreDir(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "accountData");
        Intrinsics.checkNotNullParameter(str2, "password");
        try {
            String pathCombine = pathCombine(getNoBackupDirectory(), "/keystore");
            String keyStorePath = getKeyStorePath(getKeyUID(str));
            Log.d(TAG, "before migrateKeyStoreDir " + keyStorePath);
            File file = new File(keyStorePath);
            if (file.exists()) {
                String[] list = file.list();
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                if (!(list.length == 0)) {
                    return;
                }
            }
            Log.d(TAG, "migrateKeyStoreDir");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("account", new JSONObject(str));
            jSONObject.put("password", str2);
            jSONObject.put("oldDir", pathCombine);
            jSONObject.put("newDir", keyStorePath);
            StatusBackendClient.Companion companion = StatusBackendClient.Companion;
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            companion.executeStatusGoRequest("MigrateKeyStoreDirV2", jSONObject2, new Utils$migrateKeyStoreDir$1(jSONObject));
            companion.executeStatusGoRequest("InitKeystore", keyStorePath, new Utils$migrateKeyStoreDir$2(keyStorePath));
        } catch (JSONException e) {
            String message = e.getMessage();
            Log.e(TAG, "JSON conversion failed: " + message);
        }
    }

    public final boolean checkAvailability() {
        int i = 0;
        while (i < 100) {
            if (getCurrentActivity() != null) {
                return true;
            }
            try {
                Thread.sleep(100);
                i++;
            } catch (InterruptedException unused) {
                if (getCurrentActivity() != null) {
                    return true;
                }
                Log.d(TAG, "Activity doesn't exist");
                return false;
            }
        }
        Log.d(TAG, "Activity doesn't exist");
        return false;
    }

    public final void executeRunnableStatusGoMethod(Supplier<String> supplier, Callback callback) {
        Intrinsics.checkNotNullParameter(supplier, "method");
        if (checkAvailability()) {
            StatusThreadPoolExecutor.Companion.getInstance().execute(new Utils$$ExternalSyntheticLambda0(supplier, callback));
        } else if (callback != null) {
            callback.invoke(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public static final void executeRunnableStatusGoMethod$lambda$2(Supplier supplier, Callback callback) {
        Intrinsics.checkNotNullParameter(supplier, "$method");
        Object obj = supplier.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        String str = (String) obj;
        if (callback != null) {
            callback.invoke(str);
        }
    }

    @ReactMethod
    public final void validateMnemonic(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "seed");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mnemonic", str);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("ValidateMnemonicV2", jSONObject2, new Utils$validateMnemonic$1(jSONObject2), callback);
    }

    public final boolean is24Hour() {
        return DateFormat.is24HourFormat(this.reactContext.getApplicationContext());
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String checkAddressChecksum(String str) {
        Intrinsics.checkNotNullParameter(str, "address");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("CheckAddressChecksum", str, new Utils$checkAddressChecksum$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String isAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "address");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("IsAddress", str, new Utils$isAddress$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String toChecksumAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "address");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("ToChecksumAddress", str, new Utils$toChecksumAddress$1(str));
    }

    public final String[] readableArrayToStringArray(ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(readableArray, "r");
        int size = readableArray.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = "";
        }
        for (int i2 = 0; i2 < size; i2++) {
            String string = readableArray.getString(i2);
            if (string == null) {
                string = "";
            }
            strArr[i2] = string;
        }
        return strArr;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String validateConnectionString(String str) {
        Intrinsics.checkNotNullParameter(str, "connectionString");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("ValidateConnectionString", str, new Utils$validateConnectionString$1(str));
    }

    public final void handleStatusGoResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "response");
        Intrinsics.checkNotNullParameter(str2, "source");
        if (StringsKt__StringsJVMKt.startsWith$default(str, "{\"error\":\"\"", false, 2, (Object) null)) {
            Log.d(TAG, str2 + " success: " + str);
            return;
        }
        Log.e(TAG, str2 + " failed: " + str);
    }
}
