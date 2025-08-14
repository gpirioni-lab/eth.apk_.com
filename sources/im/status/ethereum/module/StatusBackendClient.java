package im.status.ethereum.module;

import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;

/* compiled from: StatusBackendClient.kt */
public final class StatusBackendClient extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final MediaType JSON = MediaType.Companion.get("application/json; charset=utf-8");
    private static final String TAG = "StatusBackendClient";
    private static final long TIMEOUT_SECONDS = 30;
    /* access modifiers changed from: private */
    public static volatile StatusBackendClient instance;
    /* access modifiers changed from: private */
    public static Utils utils;
    private final OkHttpClient httpClient;
    private final ReactApplicationContext reactContext;
    private volatile String rootDataDir;
    private volatile boolean serverEnabled;
    private volatile String signalEndpoint;
    private volatile String statusGoEndpoint;
    private WebSocket webSocket;
    private final OkHttpClient wsClient = new OkHttpClient.Builder().retryOnConnectionFailure(true).build();

    public static final void executeStatusGoRequest(String str, String str2, Function0 function0) {
        Companion.executeStatusGoRequest(str, str2, function0);
    }

    public static final void executeStatusGoRequestWithCallback(String str, String str2, Function0 function0, Callback callback) {
        Companion.executeStatusGoRequestWithCallback(str, str2, function0, callback);
    }

    public static final String executeStatusGoRequestWithResult(String str, String str2, Function0 function0) {
        return Companion.executeStatusGoRequestWithResult(str, str2, function0);
    }

    public String getName() {
        return TAG;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StatusBackendClient(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        instance = this;
        utils = new Utils(reactApplicationContext);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.httpClient = builder.connectTimeout(TIMEOUT_SECONDS, timeUnit).writeTimeout(TIMEOUT_SECONDS, timeUnit).readTimeout(TIMEOUT_SECONDS, timeUnit).retryOnConnectionFailure(true).build();
    }

    /* compiled from: StatusBackendClient.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StatusBackendClient getInstance() {
            return StatusBackendClient.instance;
        }

        public final void executeStatusGoRequest(String str, String str2, Function0 function0) {
            Intrinsics.checkNotNullParameter(str, "endpoint");
            Intrinsics.checkNotNullParameter(str2, "requestBody");
            Intrinsics.checkNotNullParameter(function0, "statusgoFunction");
            StatusBackendClient instance = getInstance();
            boolean z = false;
            if (instance != null && instance.getServerEnabled()) {
                z = true;
            }
            Utils utils = null;
            if (z) {
                Object r6 = instance.m507requestgIAlus(str, str2);
                if (Result.m520isSuccessimpl(r6)) {
                    String str3 = (String) r6;
                    Utils access$getUtils$cp = StatusBackendClient.utils;
                    if (access$getUtils$cp == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("utils");
                    } else {
                        utils = access$getUtils$cp;
                    }
                    utils.handleStatusGoResponse(str3, str);
                }
                Throwable r62 = Result.m518exceptionOrNullimpl(r6);
                if (r62 != null) {
                    Log.e(StatusBackendClient.TAG, "request to " + str + " failed", r62);
                    return;
                }
                return;
            }
            String str4 = (String) function0.invoke();
            Utils access$getUtils$cp2 = StatusBackendClient.utils;
            if (access$getUtils$cp2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("utils");
            } else {
                utils = access$getUtils$cp2;
            }
            utils.handleStatusGoResponse(str4, str);
        }

        public final void executeStatusGoRequestWithCallback(String str, String str2, Function0 function0, Callback callback) {
            Intrinsics.checkNotNullParameter(str, "endpoint");
            Intrinsics.checkNotNullParameter(str2, "requestBody");
            Intrinsics.checkNotNullParameter(function0, "statusgoFunction");
            StatusBackendClient instance = getInstance();
            boolean z = false;
            if (instance != null && instance.getServerEnabled()) {
                z = true;
            }
            if (z) {
                StatusThreadPoolExecutor.Companion.getInstance().execute(new StatusBackendClient$Companion$$ExternalSyntheticLambda0(instance, str, str2, callback));
                return;
            }
            Utils access$getUtils$cp = StatusBackendClient.utils;
            if (access$getUtils$cp == null) {
                Intrinsics.throwUninitializedPropertyAccessException("utils");
                access$getUtils$cp = null;
            }
            access$getUtils$cp.executeRunnableStatusGoMethod(new StatusBackendClient$Companion$$ExternalSyntheticLambda1(function0), callback);
        }

        /* access modifiers changed from: private */
        public static final void executeStatusGoRequestWithCallback$lambda$4(StatusBackendClient statusBackendClient, String str, String str2, Callback callback) {
            Intrinsics.checkNotNullParameter(str, "$endpoint");
            Intrinsics.checkNotNullParameter(str2, "$requestBody");
            Object r1 = statusBackendClient.m507requestgIAlus(str, str2);
            if (Result.m520isSuccessimpl(r1)) {
                String str3 = (String) r1;
                if (callback != null) {
                    callback.invoke(str3);
                }
            }
            Throwable r12 = Result.m518exceptionOrNullimpl(r1);
            if (r12 != null) {
                Log.e(StatusBackendClient.TAG, "request to " + str + " failed", r12);
                if (callback != null) {
                    callback.invoke(Boolean.FALSE);
                }
            }
        }

        /* access modifiers changed from: private */
        public static final String executeStatusGoRequestWithCallback$lambda$5(Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "$tmp0");
            return (String) function0.invoke();
        }

        public final String executeStatusGoRequestWithResult(String str, String str2, Function0 function0) {
            Intrinsics.checkNotNullParameter(str, "endpoint");
            Intrinsics.checkNotNullParameter(str2, "requestBody");
            Intrinsics.checkNotNullParameter(function0, "statusgoFunction");
            StatusBackendClient instance = getInstance();
            boolean z = false;
            if (instance != null && instance.getServerEnabled()) {
                z = true;
            }
            if (!z) {
                return (String) function0.invoke();
            }
            Object r6 = instance.m507requestgIAlus(str, str2);
            Throwable r7 = Result.m518exceptionOrNullimpl(r6);
            if (r7 != null) {
                Log.e(StatusBackendClient.TAG, "request to " + str + " failed", r7);
                r6 = "";
            }
            return (String) r6;
        }
    }

    public final boolean getServerEnabled() {
        return this.serverEnabled;
    }

    public final void setServerEnabled(boolean z) {
        this.serverEnabled = z;
    }

    public final String getRootDataDir() {
        return this.rootDataDir;
    }

    public final void setRootDataDir(String str) {
        this.rootDataDir = str;
    }

    @ReactMethod
    public final void configStatusBackendServer(boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "statusGoEndpoint");
        Intrinsics.checkNotNullParameter(str2, "signalEndpoint");
        Intrinsics.checkNotNullParameter(str3, "rootDataDir");
        configure(z, str, str2, str3);
    }

    private final void configure(boolean z, String str, String str2, String str3) {
        Log.d(TAG, "configure: serverEnabled=" + z + ", statusGoEndpoint=" + str + ", signalEndpoint=" + str2 + ", rootDataDir=" + str3);
        this.serverEnabled = z;
        if (z) {
            this.statusGoEndpoint = str;
            this.signalEndpoint = str2;
            this.rootDataDir = str3;
            connectWebSocket();
            return;
        }
        disconnectWebSocket();
        this.statusGoEndpoint = null;
        this.signalEndpoint = null;
        this.rootDataDir = null;
    }

    private final void connectWebSocket() {
        if (this.serverEnabled && this.signalEndpoint != null) {
            this.webSocket = this.wsClient.newWebSocket(new Request.Builder().url(String.valueOf(this.signalEndpoint)).build(), new StatusBackendClient$connectWebSocket$1());
        }
    }

    private final void disconnectWebSocket() {
        WebSocket webSocket2 = this.webSocket;
        if (webSocket2 != null) {
            webSocket2.cancel();
        }
        this.webSocket = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00cc, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        kotlin.io.CloseableKt.closeFinally(r8, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00d0, code lost:
        throw r3;
     */
    /* renamed from: request-gIAlu-s  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m507requestgIAlus(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "Request to "
            java.lang.String r1 = "StatusBackendClient"
            java.lang.String r2 = "endpoint"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            java.lang.String r2 = "body"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            boolean r2 = r6.serverEnabled
            if (r2 == 0) goto L_0x0129
            java.lang.String r2 = r6.statusGoEndpoint
            if (r2 != 0) goto L_0x0018
            goto L_0x0129
        L_0x0018:
            java.lang.String r2 = r6.statusGoEndpoint
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r7)
            java.lang.String r2 = r3.toString()
            okhttp3.Request$Builder r3 = new okhttp3.Request$Builder     // Catch:{ Exception -> 0x00d1 }
            r3.<init>()     // Catch:{ Exception -> 0x00d1 }
            okhttp3.Request$Builder r2 = r3.url((java.lang.String) r2)     // Catch:{ Exception -> 0x00d1 }
            okhttp3.RequestBody$Companion r3 = okhttp3.RequestBody.Companion     // Catch:{ Exception -> 0x00d1 }
            okhttp3.MediaType r4 = JSON     // Catch:{ Exception -> 0x00d1 }
            okhttp3.RequestBody r8 = r3.create((java.lang.String) r8, (okhttp3.MediaType) r4)     // Catch:{ Exception -> 0x00d1 }
            okhttp3.Request$Builder r8 = r2.post(r8)     // Catch:{ Exception -> 0x00d1 }
            okhttp3.Request r8 = r8.build()     // Catch:{ Exception -> 0x00d1 }
            okhttp3.OkHttpClient r2 = r6.httpClient     // Catch:{ Exception -> 0x00d1 }
            okhttp3.Call r8 = r2.newCall(r8)     // Catch:{ Exception -> 0x00d1 }
            okhttp3.Response r8 = r8.execute()     // Catch:{ Exception -> 0x00d1 }
            okhttp3.ResponseBody r2 = r8.body()     // Catch:{ all -> 0x00ca }
            if (r2 == 0) goto L_0x0058
            java.lang.String r2 = r2.string()     // Catch:{ all -> 0x00ca }
            if (r2 != 0) goto L_0x005a
        L_0x0058:
            java.lang.String r2 = ""
        L_0x005a:
            boolean r3 = r8.isSuccessful()     // Catch:{ all -> 0x00ca }
            if (r3 == 0) goto L_0x007f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ca }
            r3.<init>()     // Catch:{ all -> 0x00ca }
            r3.append(r0)     // Catch:{ all -> 0x00ca }
            r3.append(r7)     // Catch:{ all -> 0x00ca }
            java.lang.String r4 = " succeeded: "
            r3.append(r4)     // Catch:{ all -> 0x00ca }
            r3.append(r2)     // Catch:{ all -> 0x00ca }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00ca }
            android.util.Log.d(r1, r3)     // Catch:{ all -> 0x00ca }
            java.lang.Object r2 = kotlin.Result.m517constructorimpl(r2)     // Catch:{ all -> 0x00ca }
            goto L_0x00c5
        L_0x007f:
            int r3 = r8.code()     // Catch:{ all -> 0x00ca }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ca }
            r4.<init>()     // Catch:{ all -> 0x00ca }
            java.lang.String r5 = "Request failed with code "
            r4.append(r5)     // Catch:{ all -> 0x00ca }
            r4.append(r3)     // Catch:{ all -> 0x00ca }
            java.lang.String r3 = ": "
            r4.append(r3)     // Catch:{ all -> 0x00ca }
            r4.append(r2)     // Catch:{ all -> 0x00ca }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x00ca }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ca }
            r3.<init>()     // Catch:{ all -> 0x00ca }
            r3.append(r0)     // Catch:{ all -> 0x00ca }
            r3.append(r7)     // Catch:{ all -> 0x00ca }
            java.lang.String r4 = " failed: "
            r3.append(r4)     // Catch:{ all -> 0x00ca }
            r3.append(r2)     // Catch:{ all -> 0x00ca }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00ca }
            android.util.Log.e(r1, r3)     // Catch:{ all -> 0x00ca }
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch:{ all -> 0x00ca }
            java.lang.Exception r3 = new java.lang.Exception     // Catch:{ all -> 0x00ca }
            r3.<init>(r2)     // Catch:{ all -> 0x00ca }
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r3)     // Catch:{ all -> 0x00ca }
            java.lang.Object r2 = kotlin.Result.m517constructorimpl(r2)     // Catch:{ all -> 0x00ca }
        L_0x00c5:
            r3 = 0
            kotlin.io.CloseableKt.closeFinally(r8, r3)     // Catch:{ Exception -> 0x00d1 }
            goto L_0x0128
        L_0x00ca:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x00cc }
        L_0x00cc:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r8, r2)     // Catch:{ Exception -> 0x00d1 }
            throw r3     // Catch:{ Exception -> 0x00d1 }
        L_0x00d1:
            r8 = move-exception
            boolean r2 = r8 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto L_0x00ee
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r7)
            java.lang.String r7 = " timed out"
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            android.util.Log.e(r1, r7, r8)
            goto L_0x011e
        L_0x00ee:
            boolean r2 = r8 instanceof java.net.SocketException
            if (r2 == 0) goto L_0x0107
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Socket error for "
            r0.append(r2)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            android.util.Log.e(r1, r7, r8)
            goto L_0x011e
        L_0x0107:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r7)
            java.lang.String r7 = " failed with exception"
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            android.util.Log.e(r1, r7, r8)
        L_0x011e:
            kotlin.Result$Companion r7 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r2 = kotlin.Result.m517constructorimpl(r7)
        L_0x0128:
            return r2
        L_0x0129:
            kotlin.Result$Companion r7 = kotlin.Result.Companion
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Status backend server is not enabled"
            r7.<init>(r8)
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m517constructorimpl(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: im.status.ethereum.module.StatusBackendClient.m507requestgIAlus(java.lang.String, java.lang.String):java.lang.Object");
    }
}
