package im.status.ethereum.module;

import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
public final class AccountManager extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG = "AccountManager";
    private final LogManager logManager;
    private final ReactApplicationContext reactContext;
    private final Utils utils;

    /* compiled from: AccountManager.kt */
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
    public AccountManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.utils = new Utils(reactApplicationContext);
        this.logManager = new LogManager(reactApplicationContext);
    }

    private final String getTestnetDataDir(String str) {
        return this.utils.pathCombine(str, "ethereum/testnet");
    }

    @ReactMethod
    public final void createAccountAndLogin(String str) {
        Intrinsics.checkNotNullParameter(str, "createAccountRequest");
        Log.d(TAG, "createAccountAndLogin");
        StatusBackendClient.Companion.executeStatusGoRequest("CreateAccountAndLogin", str, new AccountManager$createAccountAndLogin$1(str));
    }

    @ReactMethod
    public final void restoreAccountAndLogin(String str) {
        Intrinsics.checkNotNullParameter(str, "restoreAccountRequest");
        Log.d(TAG, "restoreAccountAndLogin");
        StatusBackendClient.Companion.executeStatusGoRequest("RestoreAccountAndLogin", str, new AccountManager$restoreAccountAndLogin$1(str));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008e, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        kotlin.io.CloseableKt.closeFinally(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0092, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0095, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0096, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0099, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void copyDirectory(java.io.File r7, java.io.File r8) {
        /*
            r6 = this;
            boolean r0 = r7.isDirectory()
            java.lang.String r1 = "Cannot create dir "
            r2 = 0
            if (r0 == 0) goto L_0x004a
            boolean r0 = r8.exists()
            if (r0 != 0) goto L_0x002f
            boolean r0 = r8.mkdirs()
            if (r0 == 0) goto L_0x0016
            goto L_0x002f
        L_0x0016:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = r8.getAbsolutePath()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L_0x002f:
            java.lang.String[] r0 = r7.list()
            if (r0 == 0) goto L_0x008b
            int r1 = r0.length
        L_0x0036:
            if (r2 >= r1) goto L_0x008b
            r3 = r0[r2]
            java.io.File r4 = new java.io.File
            r4.<init>(r7, r3)
            java.io.File r5 = new java.io.File
            r5.<init>(r8, r3)
            r6.copyDirectory(r4, r5)
            int r2 = r2 + 1
            goto L_0x0036
        L_0x004a:
            java.io.File r0 = r8.getParentFile()
            if (r0 == 0) goto L_0x0076
            boolean r3 = r0.exists()
            if (r3 != 0) goto L_0x0076
            boolean r3 = r0.mkdirs()
            if (r3 == 0) goto L_0x005d
            goto L_0x0076
        L_0x005d:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = r0.getAbsolutePath()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L_0x0076:
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r7)
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ all -> 0x0093 }
            r7.<init>(r8)     // Catch:{ all -> 0x0093 }
            r8 = 2
            r1 = 0
            kotlin.io.ByteStreamsKt.copyTo$default(r0, r7, r2, r8, r1)     // Catch:{ all -> 0x008c }
            kotlin.io.CloseableKt.closeFinally(r7, r1)     // Catch:{ all -> 0x0093 }
            kotlin.io.CloseableKt.closeFinally(r0, r1)
        L_0x008b:
            return
        L_0x008c:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x008e }
        L_0x008e:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r7, r8)     // Catch:{ all -> 0x0093 }
            throw r1     // Catch:{ all -> 0x0093 }
        L_0x0093:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0095 }
        L_0x0095:
            r8 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: im.status.ethereum.module.AccountManager.copyDirectory(java.io.File, java.io.File):void");
    }

    @ReactMethod
    public final void loginWithKeycard(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "accountData");
        Intrinsics.checkNotNullParameter(str2, "password");
        Intrinsics.checkNotNullParameter(str3, "chatKey");
        Intrinsics.checkNotNullParameter(str4, "nodeConfigJSON");
        Log.d(TAG, "loginWithKeycard");
        this.utils.migrateKeyStoreDir(str, str2);
        String loginWithKeycard = Statusgo.loginWithKeycard(str, str2, str3, str4);
        Utils utils2 = this.utils;
        Intrinsics.checkNotNull(loginWithKeycard);
        utils2.handleStatusGoResponse(loginWithKeycard, "loginWithKeycard");
    }

    @ReactMethod
    public final void loginWithConfig(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "accountData");
        Intrinsics.checkNotNullParameter(str2, "password");
        Intrinsics.checkNotNullParameter(str3, "configJSON");
        Log.d(TAG, "loginWithConfig");
        this.utils.migrateKeyStoreDir(str, str2);
        String loginWithConfig = Statusgo.loginWithConfig(str, str2, str3);
        Utils utils2 = this.utils;
        Intrinsics.checkNotNull(loginWithConfig);
        utils2.handleStatusGoResponse(loginWithConfig, "loginWithConfig");
    }

    @ReactMethod
    public final void loginAccount(String str) {
        Intrinsics.checkNotNullParameter(str, "request");
        Log.d(TAG, "loginAccount");
        StatusBackendClient.Companion.executeStatusGoRequest("LoginAccount", str, new AccountManager$loginAccount$1(str));
    }

    @ReactMethod
    public final void verifyDatabasePassword(String str, String str2, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "keyUID");
        Intrinsics.checkNotNullParameter(str2, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("keyUID", str);
        jSONObject.put("password", str2);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("VerifyDatabasePasswordV2", jSONObject2, new AccountManager$verifyDatabasePassword$1(jSONObject2), callback);
    }

    @ReactMethod
    private final void openAccounts(Callback callback) {
        Log.d(TAG, "openAccounts");
        String noBackupDirectory = this.utils.getNoBackupDirectory();
        Log.d(TAG, "[Opening accounts " + noBackupDirectory);
        this.utils.executeRunnableStatusGoMethod(new AccountManager$$ExternalSyntheticLambda0(noBackupDirectory), callback);
    }

    /* access modifiers changed from: private */
    public static final String openAccounts$lambda$3(String str) {
        Intrinsics.checkNotNullParameter(str, "$rootDir");
        return Statusgo.openAccounts(str);
    }

    @ReactMethod
    private final void initializeApplication(String str, Callback callback) {
        Log.d(TAG, "initializeApplication");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("InitializeApplication", str, new AccountManager$initializeApplication$1(str), callback);
    }

    @ReactMethod
    private final void acceptTerms(Callback callback) {
        Log.d(TAG, "acceptTerms");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("AcceptTerms", "", AccountManager$acceptTerms$1.INSTANCE, callback);
    }

    @ReactMethod
    public final void logout() {
        Log.d(TAG, "logout");
        StatusBackendClient.Companion.executeStatusGoRequest("Logout", "", AccountManager$logout$1.INSTANCE);
    }

    @ReactMethod
    public final void multiAccountStoreAccount(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("MultiAccountStoreAccount", str, new AccountManager$multiAccountStoreAccount$1(str), callback);
    }

    @ReactMethod
    public final void multiAccountLoadAccount(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("MultiAccountLoadAccount", str, new AccountManager$multiAccountLoadAccount$1(str), callback);
    }

    @ReactMethod
    public final void multiAccountDeriveAddresses(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("MultiAccountDeriveAddresses", str, new AccountManager$multiAccountDeriveAddresses$1(str), callback);
    }

    @ReactMethod
    public final void multiAccountGenerateAndDeriveAddresses(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("MultiAccountGenerateAndDeriveAddresses", str, new AccountManager$multiAccountGenerateAndDeriveAddresses$1(str), callback);
    }

    @ReactMethod
    public final void multiAccountStoreDerived(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("MultiAccountStoreDerivedAccounts", str, new AccountManager$multiAccountStoreDerived$1(str), callback);
    }

    @ReactMethod
    public final void multiAccountImportMnemonic(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("MultiAccountImportMnemonic", str, new AccountManager$multiAccountImportMnemonic$1(str), callback);
    }

    @ReactMethod
    public final void multiAccountImportPrivateKey(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("MultiAccountImportPrivateKey", str, new AccountManager$multiAccountImportPrivateKey$1(str), callback);
    }

    @ReactMethod
    public final void deleteMultiaccount(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "keyUID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String keyStorePath = this.utils.getKeyStorePath(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("keyUID", str);
        jSONObject.put("keyStoreDir", keyStorePath);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("DeleteMultiaccountV2", jSONObject2, new AccountManager$deleteMultiaccount$1(jSONObject2), callback);
    }

    @ReactMethod
    public final void getRandomMnemonic(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("GetRandomMnemonic", "", AccountManager$getRandomMnemonic$1.INSTANCE, callback);
    }

    @ReactMethod
    public final void createAccountFromMnemonicAndDeriveAccountsForPaths(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "mnemonic");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("CreateAccountFromMnemonicAndDeriveAccountsForPaths", str, new AccountManager$createAccountFromMnemonicAndDeriveAccountsForPaths$1(str), callback);
    }

    @ReactMethod
    public final void createAccountFromPrivateKey(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback("CreateAccountFromPrivateKey", str, new AccountManager$createAccountFromPrivateKey$1(str), callback);
    }
}
