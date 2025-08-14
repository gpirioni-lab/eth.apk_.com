package im.status.ethereum.module;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: NetworkManager.kt */
public final class NetworkManager extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;
    private final Utils utils;

    public String getName() {
        return "NetworkManager";
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NetworkManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.utils = new Utils(reactApplicationContext);
    }

    @ReactMethod
    public final void startSearchForLocalPairingPeers(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("StartSearchForLocalPairingPeers", "", NetworkManager$startSearchForLocalPairingPeers$1.INSTANCE, callback);
    }

    @ReactMethod
    public final void getConnectionStringForBootstrappingAnotherDevice(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "configJSON");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject("senderConfig");
        String string = jSONObject2.getString("keyUID");
        Utils utils2 = this.utils;
        Intrinsics.checkNotNull(string);
        jSONObject2.put("keystorePath", utils2.getKeyStorePath(string));
        String jSONObject3 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("GetConnectionStringForBootstrappingAnotherDevice", jSONObject3, new NetworkManager$getConnectionStringForBootstrappingAnotherDevice$1(jSONObject3), callback);
    }

    @ReactMethod
    public final void inputConnectionStringForBootstrapping(String str, String str2, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "connectionString");
        Intrinsics.checkNotNullParameter(str2, "configJSON");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject(str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("connectionString", str);
        jSONObject2.put("receiverClientConfig", jSONObject);
        String jSONObject3 = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("InputConnectionStringForBootstrappingV2", jSONObject3, new NetworkManager$inputConnectionStringForBootstrapping$1(jSONObject3), callback);
    }

    @ReactMethod
    public final void sendTransactionWithSignature(String str, String str2, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "txArgsJSON");
        Intrinsics.checkNotNullParameter(str2, "signature");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("SendTransactionWithSignature", str, new NetworkManager$sendTransactionWithSignature$1(str, str2), callback);
    }

    @ReactMethod
    public final void sendTransaction(String str, String str2, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "txArgsJSON");
        Intrinsics.checkNotNullParameter(str2, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("txArgs", new JSONObject(str));
        jSONObject.put("password", str2);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("SendTransactionV2", jSONObject2, new NetworkManager$sendTransaction$1(jSONObject2), callback);
    }

    @ReactMethod
    public final void callRPC(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("CallRPC", str, new NetworkManager$callRPC$1(str), callback);
    }

    @ReactMethod
    public final void callPrivateRPC(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("CallPrivateRPC", str, new NetworkManager$callPrivateRPC$1(str), callback);
    }

    @ReactMethod
    public final void recover(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "rpcParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("Recover", str, new NetworkManager$recover$1(str), callback);
    }

    @ReactMethod
    public final void getConnectionStringForExportingKeypairsKeystores(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "configJSON");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject("senderConfig");
        String string = jSONObject2.getString("loggedInKeyUid");
        Utils utils2 = this.utils;
        Intrinsics.checkNotNull(string);
        jSONObject2.put("keystorePath", utils2.getKeyStorePath(string));
        String jSONObject3 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("GetConnectionStringForExportingKeypairsKeystores", jSONObject3, new NetworkManager$getConnectionStringForExportingKeypairsKeystores$1(jSONObject3), callback);
    }

    @ReactMethod
    public final void inputConnectionStringForImportingKeypairsKeystores(String str, String str2, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "connectionString");
        Intrinsics.checkNotNullParameter(str2, "configJSON");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject(str2);
        JSONObject jSONObject2 = jSONObject.getJSONObject("receiverConfig");
        Utils utils2 = this.utils;
        jSONObject2.put("keystorePath", utils2.pathCombine(utils2.getNoBackupDirectory(), "/keystore"));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("connectionString", str);
        jSONObject3.put("keystoreFilesReceiverClientConfig", jSONObject);
        String jSONObject4 = jSONObject3.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject4, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("InputConnectionStringForImportingKeypairsKeystoresV2", jSONObject4, new NetworkManager$inputConnectionStringForImportingKeypairsKeystores$1(jSONObject4), callback);
    }
}
