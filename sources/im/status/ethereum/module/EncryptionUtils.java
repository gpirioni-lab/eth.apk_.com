package im.status.ethereum.module;

import android.app.Activity;
import android.preference.PreferenceManager;
import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import im.status.ethereum.module.StatusBackendClient;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;
import org.json.JSONObject;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
public final class EncryptionUtils extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG = "EncryptionUtils";
    private final ReactApplicationContext reactContext;
    private final Utils utils;

    /* compiled from: EncryptionUtils.kt */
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
    public EncryptionUtils(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.utils = new Utils(reactApplicationContext);
    }

    @ReactMethod
    private final void initKeystore(String str, Callback callback) {
        Log.d(TAG, "initKeystore");
        Utils utils2 = this.utils;
        String pathCombine = this.utils.pathCombine(utils2.pathCombine(utils2.getNoBackupDirectory(), "/keystore"), str);
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("InitKeystore", pathCombine, new EncryptionUtils$initKeystore$1(pathCombine), callback);
    }

    @ReactMethod
    public final void reEncryptDbAndKeystore(String str, String str2, String str3, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "keyUID");
        Intrinsics.checkNotNullParameter(str2, "password");
        Intrinsics.checkNotNullParameter(str3, "newPassword");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("keyUID", str);
        jSONObject.put("oldPassword", str2);
        jSONObject.put("newPassword", str3);
        StatusBackendClient.Companion companion = StatusBackendClient.Companion;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        companion.executeStatusGoRequestWithCallback("ChangeDatabasePasswordV2", jSONObject2, new EncryptionUtils$reEncryptDbAndKeystore$1(jSONObject), callback);
    }

    @ReactMethod
    public final void convertToKeycardAccount(String str, String str2, String str3, String str4, String str5, String str6, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "keyUID");
        Intrinsics.checkNotNullParameter(str2, "accountData");
        Intrinsics.checkNotNullParameter(str3, "options");
        Intrinsics.checkNotNullParameter(str4, "keycardUID");
        Intrinsics.checkNotNullParameter(str5, "password");
        Intrinsics.checkNotNullParameter(str6, "newPassword");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String keyStorePath = this.utils.getKeyStorePath(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("keyUID", str);
        jSONObject.put("account", new JSONObject(str2));
        jSONObject.put("settings", new JSONObject(str3));
        jSONObject.put("keycardUID", str4);
        jSONObject.put("oldPassword", str5);
        jSONObject.put("newPassword", str6);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        StatusBackendClient.Companion companion = StatusBackendClient.Companion;
        companion.executeStatusGoRequest("InitKeystore", keyStorePath, new EncryptionUtils$convertToKeycardAccount$1(keyStorePath));
        companion.executeStatusGoRequestWithCallback("ConvertToKeycardAccountV2", jSONObject2, new EncryptionUtils$convertToKeycardAccount$2(jSONObject2), callback);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String decodeParameters(String str) {
        Intrinsics.checkNotNullParameter(str, "decodeParamJSON");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("DecodeParameters", str, new EncryptionUtils$decodeParameters$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String hexToNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "hex");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("HexToNumber", str, new EncryptionUtils$hexToNumber$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String numberToHex(String str) {
        Intrinsics.checkNotNullParameter(str, "numString");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("NumberToHex", str, new EncryptionUtils$numberToHex$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String sha3(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("Sha3", str, new EncryptionUtils$sha3$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String utf8ToHex(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("Utf8ToHex", str, new EncryptionUtils$utf8ToHex$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String hexToUtf8(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("HexToUtf8", str, new EncryptionUtils$hexToUtf8$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String serializeLegacyKey(String str) {
        Intrinsics.checkNotNullParameter(str, "publicKey");
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("SerializeLegacyKey", str, new EncryptionUtils$serializeLegacyKey$1(str));
    }

    @ReactMethod
    public final void setBlankPreviewFlag(boolean z) {
        PreferenceManager.getDefaultSharedPreferences(this.reactContext).edit().putBoolean("BLANK_PREVIEW", z).commit();
        setSecureFlag();
    }

    private final void setSecureFlag() {
        boolean z = PreferenceManager.getDefaultSharedPreferences(this.reactContext).getBoolean("BLANK_PREVIEW", true);
        Activity currentActivity = this.reactContext.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new EncryptionUtils$$ExternalSyntheticLambda0(z, currentActivity));
        }
    }

    /* access modifiers changed from: private */
    public static final void setSecureFlag$lambda$3$lambda$2(boolean z, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "$this_run");
        if (z) {
            activity.getWindow().addFlags(PKIFailureInfo.certRevoked);
        } else {
            activity.getWindow().clearFlags(PKIFailureInfo.certRevoked);
        }
    }

    @ReactMethod
    public final void hashTransaction(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "txArgsJSON");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("HashTransaction", str, new EncryptionUtils$hashTransaction$1(str), callback);
    }

    @ReactMethod
    public final void hashMessage(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("HashMessage", str, new EncryptionUtils$hashMessage$1(str), callback);
    }

    @ReactMethod
    public final void multiformatDeserializePublicKey(String str, String str2, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "multiCodecKey");
        Intrinsics.checkNotNullParameter(str2, "base58btc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", str);
        jSONObject.put("outBase", str2);
        StatusBackendClient.Companion companion = StatusBackendClient.Companion;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        companion.executeStatusGoRequestWithCallback("MultiformatDeserializePublicKeyV2", jSONObject2, new EncryptionUtils$multiformatDeserializePublicKey$1(jSONObject), callback);
    }

    @ReactMethod
    public final void deserializeAndCompressKey(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "desktopKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("DeserializeAndCompressKey", str, new EncryptionUtils$deserializeAndCompressKey$1(str), callback);
    }

    /* access modifiers changed from: private */
    public static final String hashTypedData$lambda$5(String str) {
        Intrinsics.checkNotNullParameter(str, "$data");
        return Statusgo.hashTypedData(str);
    }

    @ReactMethod
    public final void hashTypedData(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.utils.executeRunnableStatusGoMethod(new EncryptionUtils$$ExternalSyntheticLambda4(str), callback);
    }

    /* access modifiers changed from: private */
    public static final String hashTypedDataV4$lambda$6(String str) {
        Intrinsics.checkNotNullParameter(str, "$data");
        return Statusgo.hashTypedDataV4(str);
    }

    @ReactMethod
    public final void hashTypedDataV4(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.utils.executeRunnableStatusGoMethod(new EncryptionUtils$$ExternalSyntheticLambda5(str), callback);
    }

    @ReactMethod
    public final void signMessage(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "rpcParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("SignMessage", str, new EncryptionUtils$signMessage$1(str), callback);
    }

    /* access modifiers changed from: private */
    public static final String signTypedData$lambda$7(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "$data");
        Intrinsics.checkNotNullParameter(str2, "$account");
        Intrinsics.checkNotNullParameter(str3, "$password");
        return Statusgo.signTypedData(str, str2, str3);
    }

    @ReactMethod
    public final void signTypedData(String str, String str2, String str3, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(str2, "account");
        Intrinsics.checkNotNullParameter(str3, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.utils.executeRunnableStatusGoMethod(new EncryptionUtils$$ExternalSyntheticLambda2(str, str2, str3), callback);
    }

    /* access modifiers changed from: private */
    public static final String signTypedDataV4$lambda$8(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "$data");
        Intrinsics.checkNotNullParameter(str2, "$account");
        Intrinsics.checkNotNullParameter(str3, "$password");
        return Statusgo.signTypedDataV4(str, str2, str3);
    }

    @ReactMethod
    public final void signTypedDataV4(String str, String str2, String str3, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(str2, "account");
        Intrinsics.checkNotNullParameter(str3, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.utils.executeRunnableStatusGoMethod(new EncryptionUtils$$ExternalSyntheticLambda3(str, str2, str3), callback);
    }

    /* access modifiers changed from: private */
    public static final String signGroupMembership$lambda$9(String str) {
        Intrinsics.checkNotNullParameter(str, "$content");
        return Statusgo.signGroupMembership(str);
    }

    @ReactMethod
    public final void signGroupMembership(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.utils.executeRunnableStatusGoMethod(new EncryptionUtils$$ExternalSyntheticLambda1(str), callback);
    }
}
