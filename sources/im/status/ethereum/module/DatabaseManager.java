package im.status.ethereum.module;

import android.os.Environment;
import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DatabaseManager.kt */
public final class DatabaseManager extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG = "DatabaseManager";
    private static final String exportDBFileName = "export.db";
    private final ReactApplicationContext reactContext;
    private final Utils utils;

    /* compiled from: DatabaseManager.kt */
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
    public DatabaseManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.utils = new Utils(reactApplicationContext);
    }

    private final File getExportDBFile() {
        StatusBackendClient instance = StatusBackendClient.Companion.getInstance();
        if (instance == null || !instance.getServerEnabled()) {
            return new File(this.reactContext.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), exportDBFileName);
        }
        return new File(instance.getRootDataDir(), exportDBFileName);
    }

    @ReactMethod
    public final void exportUnencryptedDatabase(String str, String str2, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "accountData");
        Intrinsics.checkNotNullParameter(str2, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Log.d(TAG, "exportUnencryptedDatabase");
        File exportDBFile = getExportDBFile();
        this.utils.migrateKeyStoreDir(str, str2);
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("account", jSONObject);
            jSONObject2.put("password", str2);
            jSONObject2.put("databasePath", exportDBFile.getAbsolutePath());
            String jSONObject3 = jSONObject2.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
            StatusBackendClient.Companion.executeStatusGoRequestWithCallback("ExportUnencryptedDatabaseV2", jSONObject3, new DatabaseManager$exportUnencryptedDatabase$1(jSONObject3), (Callback) null);
            callback.invoke(exportDBFile.getAbsolutePath());
        } catch (JSONException e) {
            String message = e.getMessage();
            Log.e(TAG, "Error parsing account data: " + message);
        }
    }

    @ReactMethod
    public final void importUnencryptedDatabase(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "accountData");
        Intrinsics.checkNotNullParameter(str2, "password");
        Log.d(TAG, "importUnencryptedDatabase");
        File exportDBFile = getExportDBFile();
        this.utils.migrateKeyStoreDir(str, str2);
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("account", jSONObject);
            jSONObject2.put("password", str2);
            jSONObject2.put("databasePath", exportDBFile.getAbsolutePath());
            String jSONObject3 = jSONObject2.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
            StatusBackendClient.Companion.executeStatusGoRequest("ImportUnencryptedDatabaseV2", jSONObject3, new DatabaseManager$importUnencryptedDatabase$1(jSONObject3));
        } catch (JSONException e) {
            String message = e.getMessage();
            Log.e(TAG, "Error parsing account data: " + message);
        }
    }
}
