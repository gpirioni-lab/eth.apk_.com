package com.ReactNativeBlobUtil;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import org.bouncycastle.i18n.TextBundle;

public class ReactNativeBlobUtilReq extends BroadcastReceiver implements Runnable {
    public static HashMap androidDownloadManagerTaskTable = new HashMap();
    static ConnectionPool pool = new ConnectionPool();
    static HashMap progressReport = new HashMap();
    public static HashMap taskTable = new HashMap();
    static HashMap uploadProgressReport = new HashMap();
    Callback callback;
    OkHttpClient client;
    long contentLength;
    String destPath;
    long downloadManagerId;
    ReadableMap headers;
    String method;
    ReactNativeBlobUtilConfig options;
    String rawRequestBody;
    ReadableArray rawRequestBodyArray;
    ArrayList redirects = new ArrayList();
    ReactNativeBlobUtilBody requestBody;
    RequestType requestType;
    WritableMap respInfo;
    ResponseFormat responseFormat = ResponseFormat.Auto;
    ResponseType responseType;
    String taskId;
    boolean timeout = false;
    String url;

    enum RequestType {
        Form,
        SingleFile,
        AsIs,
        WithoutBody,
        Others
    }

    enum ResponseFormat {
        Auto,
        UTF8,
        BASE64
    }

    enum ResponseType {
        KeepInMemory,
        FileStorage
    }

    public static OkHttpClient.Builder enableTls12OnPreLollipop(OkHttpClient.Builder builder) {
        return builder;
    }

    public ReactNativeBlobUtilReq(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, ReadableArray readableArray, OkHttpClient okHttpClient, Callback callback2) {
        this.method = str2.toUpperCase();
        ReactNativeBlobUtilConfig reactNativeBlobUtilConfig = new ReactNativeBlobUtilConfig(readableMap);
        this.options = reactNativeBlobUtilConfig;
        this.taskId = str;
        this.url = str3;
        this.headers = readableMap2;
        this.callback = callback2;
        this.rawRequestBody = str4;
        this.rawRequestBodyArray = readableArray;
        this.client = okHttpClient;
        if (reactNativeBlobUtilConfig.fileCache.booleanValue() || this.options.path != null) {
            this.responseType = ResponseType.FileStorage;
        } else {
            this.responseType = ResponseType.KeepInMemory;
        }
        if (str4 != null) {
            this.requestType = RequestType.SingleFile;
        } else if (readableArray != null) {
            this.requestType = RequestType.Form;
        } else {
            this.requestType = RequestType.WithoutBody;
        }
    }

    public static void cancelTask(String str) {
        if (taskTable.containsKey(str)) {
            ((Call) taskTable.get(str)).cancel();
            taskTable.remove(str);
        }
        if (androidDownloadManagerTaskTable.containsKey(str)) {
            ((DownloadManager) ReactNativeBlobUtil.RCTContext.getApplicationContext().getSystemService("download")).remove(new long[]{((Long) androidDownloadManagerTaskTable.get(str)).longValue()});
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:144:0x036d A[Catch:{ Exception -> 0x04af }] */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x041d A[Catch:{ Exception -> 0x04af }] */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0465 A[Catch:{ Exception -> 0x04af }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r2 = ";base64"
            java.lang.String r3 = "post"
            java.lang.String r4 = "Content-Type"
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r5 = "path"
            r6 = 2
            r7 = 1
            if (r0 == 0) goto L_0x014e
            java.lang.String r8 = "useDownloadManager"
            boolean r0 = r0.hasKey(r8)
            if (r0 == 0) goto L_0x014e
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            boolean r0 = r0.getBoolean(r8)
            if (r0 == 0) goto L_0x014e
            java.lang.String r0 = r1.url
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.app.DownloadManager$Request r2 = new android.app.DownloadManager$Request
            r2.<init>(r0)
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r3 = "notification"
            boolean r0 = r0.hasKey(r3)
            if (r0 == 0) goto L_0x004a
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            boolean r0 = r0.getBoolean(r3)
            if (r0 == 0) goto L_0x004a
            r2.setNotificationVisibility(r7)
            goto L_0x004d
        L_0x004a:
            r2.setNotificationVisibility(r6)
        L_0x004d:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r3 = "title"
            boolean r0 = r0.hasKey(r3)
            if (r0 == 0) goto L_0x0064
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r0 = r0.getString(r3)
            r2.setTitle(r0)
        L_0x0064:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r3 = "description"
            boolean r0 = r0.hasKey(r3)
            if (r0 == 0) goto L_0x007b
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r0 = r0.getString(r3)
            r2.setDescription(r0)
        L_0x007b:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            boolean r0 = r0.hasKey(r5)
            if (r0 == 0) goto L_0x00a5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "file://"
            r0.append(r3)
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r3 = r1.options
            com.facebook.react.bridge.ReadableMap r3 = r3.addAndroidDownloads
            java.lang.String r3 = r3.getString(r5)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r2.setDestinationUri(r0)
        L_0x00a5:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r3 = "mime"
            boolean r0 = r0.hasKey(r3)
            if (r0 == 0) goto L_0x00bc
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r0 = r0.getString(r3)
            r2.setMimeType(r0)
        L_0x00bc:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            java.lang.String r3 = "mediaScannable"
            boolean r0 = r0.hasKey(r3)
            if (r0 == 0) goto L_0x00d5
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options
            com.facebook.react.bridge.ReadableMap r0 = r0.addAndroidDownloads
            boolean r0 = r0.getBoolean(r3)
            if (r0 == 0) goto L_0x00d5
            r2.allowScanningByMediaScanner()
        L_0x00d5:
            com.facebook.react.bridge.ReadableMap r0 = r1.headers
            com.facebook.react.bridge.ReadableMapKeySetIterator r0 = r0.keySetIterator()
        L_0x00db:
            boolean r3 = r0.hasNextKey()
            if (r3 == 0) goto L_0x00ef
            java.lang.String r3 = r0.nextKey()
            com.facebook.react.bridge.ReadableMap r4 = r1.headers
            java.lang.String r4 = r4.getString(r3)
            r2.addRequestHeader(r3, r4)
            goto L_0x00db
        L_0x00ef:
            java.net.URL r0 = new java.net.URL     // Catch:{ MalformedURLException -> 0x0120 }
            java.lang.String r3 = r1.url     // Catch:{ MalformedURLException -> 0x0120 }
            r0.<init>(r3)     // Catch:{ MalformedURLException -> 0x0120 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x0120 }
            r3.<init>()     // Catch:{ MalformedURLException -> 0x0120 }
            java.lang.String r4 = r0.getProtocol()     // Catch:{ MalformedURLException -> 0x0120 }
            r3.append(r4)     // Catch:{ MalformedURLException -> 0x0120 }
            java.lang.String r4 = "://"
            r3.append(r4)     // Catch:{ MalformedURLException -> 0x0120 }
            java.lang.String r0 = r0.getHost()     // Catch:{ MalformedURLException -> 0x0120 }
            r3.append(r0)     // Catch:{ MalformedURLException -> 0x0120 }
            java.lang.String r0 = r3.toString()     // Catch:{ MalformedURLException -> 0x0120 }
            android.webkit.CookieManager r3 = android.webkit.CookieManager.getInstance()     // Catch:{ MalformedURLException -> 0x0120 }
            java.lang.String r0 = r3.getCookie(r0)     // Catch:{ MalformedURLException -> 0x0120 }
            java.lang.String r3 = "Cookie"
            r2.addRequestHeader(r3, r0)     // Catch:{ MalformedURLException -> 0x0120 }
            goto L_0x0124
        L_0x0120:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0124:
            com.facebook.react.bridge.ReactApplicationContext r0 = com.ReactNativeBlobUtil.ReactNativeBlobUtil.RCTContext
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r3 = "download"
            java.lang.Object r3 = r0.getSystemService(r3)
            android.app.DownloadManager r3 = (android.app.DownloadManager) r3
            long r2 = r3.enqueue(r2)
            r1.downloadManagerId = r2
            java.util.HashMap r4 = androidDownloadManagerTaskTable
            java.lang.String r5 = r1.taskId
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r4.put(r5, r2)
            android.content.IntentFilter r2 = new android.content.IntentFilter
            java.lang.String r3 = "android.intent.action.DOWNLOAD_COMPLETE"
            r2.<init>(r3)
            r0.registerReceiver(r1, r2)
            return
        L_0x014e:
            java.lang.String r0 = r1.taskId
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r8 = r1.options
            java.lang.String r8 = r8.appendExt
            boolean r8 = r8.isEmpty()
            java.lang.String r9 = ""
            if (r8 == 0) goto L_0x015e
            r8 = r9
            goto L_0x0173
        L_0x015e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r10 = "."
            r8.append(r10)
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r10 = r1.options
            java.lang.String r10 = r10.appendExt
            r8.append(r10)
            java.lang.String r8 = r8.toString()
        L_0x0173:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r10 = r1.options
            java.lang.String r10 = r10.key
            r11 = 0
            if (r10 == 0) goto L_0x01ae
            java.lang.String r0 = com.ReactNativeBlobUtil.ReactNativeBlobUtilUtils.getMD5(r10)
            if (r0 != 0) goto L_0x0182
            java.lang.String r0 = r1.taskId
        L_0x0182:
            java.io.File r10 = new java.io.File
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = com.ReactNativeBlobUtil.ReactNativeBlobUtilFS.getTmpPath(r0)
            r12.append(r13)
            r12.append(r8)
            java.lang.String r12 = r12.toString()
            r10.<init>(r12)
            boolean r12 = r10.exists()
            if (r12 == 0) goto L_0x01ae
            com.facebook.react.bridge.Callback r0 = r1.callback
            java.lang.String r2 = r10.getAbsolutePath()
            java.lang.Object[] r2 = new java.lang.Object[]{r11, r5, r2}
            r0.invoke(r2)
            return
        L_0x01ae:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r5 = r1.options
            java.lang.String r10 = r5.path
            if (r10 == 0) goto L_0x01b7
            r1.destPath = r10
            goto L_0x01d4
        L_0x01b7:
            java.lang.Boolean r5 = r5.fileCache
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x01d4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = com.ReactNativeBlobUtil.ReactNativeBlobUtilFS.getTmpPath(r0)
            r5.append(r0)
            r5.append(r8)
            java.lang.String r0 = r5.toString()
            r1.destPath = r0
        L_0x01d4:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options     // Catch:{ Exception -> 0x04af }
            java.lang.Boolean r0 = r0.trusty     // Catch:{ Exception -> 0x04af }
            boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x04af }
            if (r0 == 0) goto L_0x01e5
            okhttp3.OkHttpClient r0 = r1.client     // Catch:{ Exception -> 0x04af }
            okhttp3.OkHttpClient$Builder r0 = com.ReactNativeBlobUtil.ReactNativeBlobUtilUtils.getUnsafeOkHttpClient(r0)     // Catch:{ Exception -> 0x04af }
            goto L_0x01eb
        L_0x01e5:
            okhttp3.OkHttpClient r0 = r1.client     // Catch:{ Exception -> 0x04af }
            okhttp3.OkHttpClient$Builder r0 = r0.newBuilder()     // Catch:{ Exception -> 0x04af }
        L_0x01eb:
            r5 = r0
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r1.options     // Catch:{ Exception -> 0x04af }
            java.lang.Boolean r0 = r0.wifiOnly     // Catch:{ Exception -> 0x04af }
            boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x04af }
            r8 = 3
            r10 = 0
            if (r0 == 0) goto L_0x024f
            com.facebook.react.bridge.ReactApplicationContext r0 = com.ReactNativeBlobUtil.ReactNativeBlobUtil.RCTContext     // Catch:{ Exception -> 0x04af }
            java.lang.String r12 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r12)     // Catch:{ Exception -> 0x04af }
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch:{ Exception -> 0x04af }
            android.net.Network[] r12 = r0.getAllNetworks()     // Catch:{ Exception -> 0x04af }
            int r13 = r12.length     // Catch:{ Exception -> 0x04af }
            r14 = r10
        L_0x0208:
            if (r14 >= r13) goto L_0x0238
            r15 = r12[r14]     // Catch:{ Exception -> 0x04af }
            android.net.NetworkInfo r16 = r0.getNetworkInfo(r15)     // Catch:{ Exception -> 0x04af }
            android.net.NetworkCapabilities r6 = r0.getNetworkCapabilities(r15)     // Catch:{ Exception -> 0x04af }
            if (r6 == 0) goto L_0x0234
            if (r16 != 0) goto L_0x0219
            goto L_0x0234
        L_0x0219:
            boolean r16 = r16.isConnected()     // Catch:{ Exception -> 0x04af }
            if (r16 != 0) goto L_0x0220
            goto L_0x0234
        L_0x0220:
            boolean r6 = r6.hasTransport(r7)     // Catch:{ Exception -> 0x04af }
            if (r6 == 0) goto L_0x0234
            java.net.Proxy r0 = java.net.Proxy.NO_PROXY     // Catch:{ Exception -> 0x04af }
            r5.proxy(r0)     // Catch:{ Exception -> 0x04af }
            javax.net.SocketFactory r0 = r15.getSocketFactory()     // Catch:{ Exception -> 0x04af }
            r5.socketFactory(r0)     // Catch:{ Exception -> 0x04af }
            r0 = r7
            goto L_0x0239
        L_0x0234:
            int r14 = r14 + 1
            r6 = 2
            goto L_0x0208
        L_0x0238:
            r0 = r10
        L_0x0239:
            if (r0 != 0) goto L_0x024f
            com.facebook.react.bridge.Callback r0 = r1.callback     // Catch:{ Exception -> 0x04af }
            java.lang.Object[] r2 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x04af }
            java.lang.String r3 = "No available WiFi connections."
            r2[r10] = r3     // Catch:{ Exception -> 0x04af }
            r2[r7] = r11     // Catch:{ Exception -> 0x04af }
            r3 = 2
            r2[r3] = r11     // Catch:{ Exception -> 0x04af }
            r0.invoke(r2)     // Catch:{ Exception -> 0x04af }
            r17.releaseTaskResource()     // Catch:{ Exception -> 0x04af }
            return
        L_0x024f:
            okhttp3.Request$Builder r6 = new okhttp3.Request$Builder     // Catch:{ Exception -> 0x04af }
            r6.<init>()     // Catch:{ Exception -> 0x04af }
            java.net.URL r0 = new java.net.URL     // Catch:{ MalformedURLException -> 0x025f }
            java.lang.String r12 = r1.url     // Catch:{ MalformedURLException -> 0x025f }
            r0.<init>(r12)     // Catch:{ MalformedURLException -> 0x025f }
            r6.url((java.net.URL) r0)     // Catch:{ MalformedURLException -> 0x025f }
            goto L_0x0263
        L_0x025f:
            r0 = move-exception
            r0.printStackTrace()     // Catch:{ Exception -> 0x04af }
        L_0x0263:
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ Exception -> 0x04af }
            r0.<init>()     // Catch:{ Exception -> 0x04af }
            com.facebook.react.bridge.ReadableMap r12 = r1.headers     // Catch:{ Exception -> 0x04af }
            if (r12 == 0) goto L_0x02b2
            com.facebook.react.bridge.ReadableMapKeySetIterator r12 = r12.keySetIterator()     // Catch:{ Exception -> 0x04af }
        L_0x0270:
            boolean r13 = r12.hasNextKey()     // Catch:{ Exception -> 0x04af }
            if (r13 == 0) goto L_0x02b2
            java.lang.String r13 = r12.nextKey()     // Catch:{ Exception -> 0x04af }
            com.facebook.react.bridge.ReadableMap r14 = r1.headers     // Catch:{ Exception -> 0x04af }
            java.lang.String r14 = r14.getString(r13)     // Catch:{ Exception -> 0x04af }
            java.lang.String r15 = "RNFB-Response"
            boolean r15 = r13.equalsIgnoreCase(r15)     // Catch:{ Exception -> 0x04af }
            if (r15 == 0) goto L_0x02a3
            java.lang.String r13 = "base64"
            boolean r13 = r14.equalsIgnoreCase(r13)     // Catch:{ Exception -> 0x04af }
            if (r13 == 0) goto L_0x0295
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseFormat r13 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.ResponseFormat.BASE64     // Catch:{ Exception -> 0x04af }
            r1.responseFormat = r13     // Catch:{ Exception -> 0x04af }
            goto L_0x0270
        L_0x0295:
            java.lang.String r13 = "utf8"
            boolean r13 = r14.equalsIgnoreCase(r13)     // Catch:{ Exception -> 0x04af }
            if (r13 == 0) goto L_0x0270
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseFormat r13 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.ResponseFormat.UTF8     // Catch:{ Exception -> 0x04af }
            r1.responseFormat = r13     // Catch:{ Exception -> 0x04af }
            goto L_0x0270
        L_0x02a3:
            java.lang.String r15 = r13.toLowerCase()     // Catch:{ Exception -> 0x04af }
            r6.header(r15, r14)     // Catch:{ Exception -> 0x04af }
            java.lang.String r13 = r13.toLowerCase()     // Catch:{ Exception -> 0x04af }
            r0.put(r13, r14)     // Catch:{ Exception -> 0x04af }
            goto L_0x0270
        L_0x02b2:
            java.lang.String r12 = r1.method     // Catch:{ Exception -> 0x04af }
            boolean r12 = r12.equalsIgnoreCase(r3)     // Catch:{ Exception -> 0x04af }
            java.lang.String r13 = "patch"
            java.lang.String r14 = "put"
            java.lang.String r15 = "content-type"
            if (r12 != 0) goto L_0x02d7
            java.lang.String r12 = r1.method     // Catch:{ Exception -> 0x04af }
            boolean r12 = r12.equalsIgnoreCase(r14)     // Catch:{ Exception -> 0x04af }
            if (r12 != 0) goto L_0x02d7
            java.lang.String r12 = r1.method     // Catch:{ Exception -> 0x04af }
            boolean r12 = r12.equalsIgnoreCase(r13)     // Catch:{ Exception -> 0x04af }
            if (r12 == 0) goto L_0x02d1
            goto L_0x02d7
        L_0x02d1:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.WithoutBody     // Catch:{ Exception -> 0x04af }
            r1.requestType = r2     // Catch:{ Exception -> 0x04af }
            goto L_0x0355
        L_0x02d7:
            java.lang.String r12 = r1.getHeaderIgnoreCases((java.util.HashMap) r0, (java.lang.String) r4)     // Catch:{ Exception -> 0x04af }
            java.lang.String r12 = r12.toLowerCase()     // Catch:{ Exception -> 0x04af }
            com.facebook.react.bridge.ReadableArray r10 = r1.rawRequestBodyArray     // Catch:{ Exception -> 0x04af }
            if (r10 == 0) goto L_0x02e8
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r10 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.Form     // Catch:{ Exception -> 0x04af }
            r1.requestType = r10     // Catch:{ Exception -> 0x04af }
            goto L_0x02fd
        L_0x02e8:
            boolean r10 = r12.isEmpty()     // Catch:{ Exception -> 0x04af }
            if (r10 == 0) goto L_0x02fd
            boolean r10 = r12.equalsIgnoreCase(r9)     // Catch:{ Exception -> 0x04af }
            if (r10 != 0) goto L_0x02f9
            java.lang.String r10 = "application/octet-stream"
            r6.header(r4, r10)     // Catch:{ Exception -> 0x04af }
        L_0x02f9:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r10 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.SingleFile     // Catch:{ Exception -> 0x04af }
            r1.requestType = r10     // Catch:{ Exception -> 0x04af }
        L_0x02fd:
            java.lang.String r10 = r1.rawRequestBody     // Catch:{ Exception -> 0x04af }
            if (r10 == 0) goto L_0x0355
            java.lang.String r11 = "ReactNativeBlobUtil-file://"
            boolean r10 = r10.startsWith(r11)     // Catch:{ Exception -> 0x04af }
            if (r10 != 0) goto L_0x0351
            java.lang.String r10 = r1.rawRequestBody     // Catch:{ Exception -> 0x04af }
            java.lang.String r11 = "ReactNativeBlobUtil-content://"
            boolean r10 = r10.startsWith(r11)     // Catch:{ Exception -> 0x04af }
            if (r10 == 0) goto L_0x0314
            goto L_0x0351
        L_0x0314:
            java.lang.String r10 = r12.toLowerCase()     // Catch:{ Exception -> 0x04af }
            boolean r10 = r10.contains(r2)     // Catch:{ Exception -> 0x04af }
            if (r10 != 0) goto L_0x0330
            java.lang.String r10 = r12.toLowerCase()     // Catch:{ Exception -> 0x04af }
            java.lang.String r11 = "application/octet"
            boolean r10 = r10.startsWith(r11)     // Catch:{ Exception -> 0x04af }
            if (r10 == 0) goto L_0x032b
            goto L_0x0330
        L_0x032b:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.AsIs     // Catch:{ Exception -> 0x04af }
            r1.requestType = r2     // Catch:{ Exception -> 0x04af }
            goto L_0x0355
        L_0x0330:
            java.lang.String r2 = r12.replace(r2, r9)     // Catch:{ Exception -> 0x04af }
            java.lang.String r10 = ";BASE64"
            java.lang.String r2 = r2.replace(r10, r9)     // Catch:{ Exception -> 0x04af }
            boolean r9 = r0.containsKey(r15)     // Catch:{ Exception -> 0x04af }
            if (r9 == 0) goto L_0x0343
            r0.put(r15, r2)     // Catch:{ Exception -> 0x04af }
        L_0x0343:
            boolean r9 = r0.containsKey(r4)     // Catch:{ Exception -> 0x04af }
            if (r9 == 0) goto L_0x034c
            r0.put(r4, r2)     // Catch:{ Exception -> 0x04af }
        L_0x034c:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.SingleFile     // Catch:{ Exception -> 0x04af }
            r1.requestType = r2     // Catch:{ Exception -> 0x04af }
            goto L_0x0355
        L_0x0351:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.SingleFile     // Catch:{ Exception -> 0x04af }
            r1.requestType = r2     // Catch:{ Exception -> 0x04af }
        L_0x0355:
            java.lang.String r2 = "Transfer-Encoding"
            java.lang.String r2 = r1.getHeaderIgnoreCases((java.util.HashMap) r0, (java.lang.String) r2)     // Catch:{ Exception -> 0x04af }
            java.lang.String r4 = "chunked"
            boolean r2 = r2.equalsIgnoreCase(r4)     // Catch:{ Exception -> 0x04af }
            int[] r4 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.AnonymousClass4.$SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$RequestType     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r9 = r1.requestType     // Catch:{ Exception -> 0x04af }
            int r9 = r9.ordinal()     // Catch:{ Exception -> 0x04af }
            r4 = r4[r9]     // Catch:{ Exception -> 0x04af }
            if (r4 == r7) goto L_0x041d
            r9 = 2
            if (r4 == r9) goto L_0x03f2
            if (r4 == r8) goto L_0x03a7
            r0 = 4
            if (r4 == r0) goto L_0x0377
            goto L_0x0447
        L_0x0377:
            java.lang.String r0 = r1.method     // Catch:{ Exception -> 0x04af }
            boolean r0 = r0.equalsIgnoreCase(r3)     // Catch:{ Exception -> 0x04af }
            if (r0 != 0) goto L_0x0398
            java.lang.String r0 = r1.method     // Catch:{ Exception -> 0x04af }
            boolean r0 = r0.equalsIgnoreCase(r14)     // Catch:{ Exception -> 0x04af }
            if (r0 != 0) goto L_0x0398
            java.lang.String r0 = r1.method     // Catch:{ Exception -> 0x04af }
            boolean r0 = r0.equalsIgnoreCase(r13)     // Catch:{ Exception -> 0x04af }
            if (r0 == 0) goto L_0x0390
            goto L_0x0398
        L_0x0390:
            java.lang.String r0 = r1.method     // Catch:{ Exception -> 0x04af }
            r2 = 0
            r6.method(r0, r2)     // Catch:{ Exception -> 0x04af }
            goto L_0x0447
        L_0x0398:
            java.lang.String r0 = r1.method     // Catch:{ Exception -> 0x04af }
            r2 = 0
            byte[] r3 = new byte[r2]     // Catch:{ Exception -> 0x04af }
            r2 = 0
            okhttp3.RequestBody r2 = okhttp3.RequestBody.create((okhttp3.MediaType) r2, (byte[]) r3)     // Catch:{ Exception -> 0x04af }
            r6.method(r0, r2)     // Catch:{ Exception -> 0x04af }
            goto L_0x0447
        L_0x03a7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x04af }
            r0.<init>()     // Catch:{ Exception -> 0x04af }
            java.lang.String r3 = "ReactNativeBlobUtil-"
            r0.append(r3)     // Catch:{ Exception -> 0x04af }
            java.lang.String r3 = r1.taskId     // Catch:{ Exception -> 0x04af }
            r0.append(r3)     // Catch:{ Exception -> 0x04af }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r3 = new com.ReactNativeBlobUtil.ReactNativeBlobUtilBody     // Catch:{ Exception -> 0x04af }
            java.lang.String r4 = r1.taskId     // Catch:{ Exception -> 0x04af }
            r3.<init>(r4)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r3.chunkedEncoding(r2)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r3 = r1.requestType     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r2.setRequestType(r3)     // Catch:{ Exception -> 0x04af }
            com.facebook.react.bridge.ReadableArray r3 = r1.rawRequestBodyArray     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r2.setBody((com.facebook.react.bridge.ReadableArray) r3)     // Catch:{ Exception -> 0x04af }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x04af }
            r3.<init>()     // Catch:{ Exception -> 0x04af }
            java.lang.String r4 = "multipart/form-data; boundary="
            r3.append(r4)     // Catch:{ Exception -> 0x04af }
            r3.append(r0)     // Catch:{ Exception -> 0x04af }
            java.lang.String r0 = r3.toString()     // Catch:{ Exception -> 0x04af }
            okhttp3.MediaType r0 = okhttp3.MediaType.parse(r0)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r0 = r2.setMIME(r0)     // Catch:{ Exception -> 0x04af }
            r1.requestBody = r0     // Catch:{ Exception -> 0x04af }
            java.lang.String r2 = r1.method     // Catch:{ Exception -> 0x04af }
            r6.method(r2, r0)     // Catch:{ Exception -> 0x04af }
            goto L_0x0447
        L_0x03f2:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r3 = new com.ReactNativeBlobUtil.ReactNativeBlobUtilBody     // Catch:{ Exception -> 0x04af }
            java.lang.String r4 = r1.taskId     // Catch:{ Exception -> 0x04af }
            r3.<init>(r4)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r3.chunkedEncoding(r2)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r3 = r1.requestType     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r2.setRequestType(r3)     // Catch:{ Exception -> 0x04af }
            java.lang.String r3 = r1.rawRequestBody     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r2.setBody((java.lang.String) r3)     // Catch:{ Exception -> 0x04af }
            java.lang.String r0 = r1.getHeaderIgnoreCases((java.util.HashMap) r0, (java.lang.String) r15)     // Catch:{ Exception -> 0x04af }
            okhttp3.MediaType r0 = okhttp3.MediaType.parse(r0)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r0 = r2.setMIME(r0)     // Catch:{ Exception -> 0x04af }
            r1.requestBody = r0     // Catch:{ Exception -> 0x04af }
            java.lang.String r2 = r1.method     // Catch:{ Exception -> 0x04af }
            r6.method(r2, r0)     // Catch:{ Exception -> 0x04af }
            goto L_0x0447
        L_0x041d:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r3 = new com.ReactNativeBlobUtil.ReactNativeBlobUtilBody     // Catch:{ Exception -> 0x04af }
            java.lang.String r4 = r1.taskId     // Catch:{ Exception -> 0x04af }
            r3.<init>(r4)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r3.chunkedEncoding(r2)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r3 = r1.requestType     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r2.setRequestType(r3)     // Catch:{ Exception -> 0x04af }
            java.lang.String r3 = r1.rawRequestBody     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r2 = r2.setBody((java.lang.String) r3)     // Catch:{ Exception -> 0x04af }
            java.lang.String r0 = r1.getHeaderIgnoreCases((java.util.HashMap) r0, (java.lang.String) r15)     // Catch:{ Exception -> 0x04af }
            okhttp3.MediaType r0 = okhttp3.MediaType.parse(r0)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilBody r0 = r2.setMIME(r0)     // Catch:{ Exception -> 0x04af }
            r1.requestBody = r0     // Catch:{ Exception -> 0x04af }
            java.lang.String r2 = r1.method     // Catch:{ Exception -> 0x04af }
            r6.method(r2, r0)     // Catch:{ Exception -> 0x04af }
        L_0x0447:
            okhttp3.Request r0 = r6.build()     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$1 r2 = new com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$1     // Catch:{ Exception -> 0x04af }
            r2.<init>()     // Catch:{ Exception -> 0x04af }
            r5.addNetworkInterceptor(r2)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$2 r2 = new com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$2     // Catch:{ Exception -> 0x04af }
            r2.<init>(r0)     // Catch:{ Exception -> 0x04af }
            r5.addInterceptor(r2)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r2 = r1.options     // Catch:{ Exception -> 0x04af }
            long r2 = r2.timeout     // Catch:{ Exception -> 0x04af }
            r8 = 0
            int r4 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r4 < 0) goto L_0x0471
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ Exception -> 0x04af }
            r5.connectTimeout(r2, r4)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r2 = r1.options     // Catch:{ Exception -> 0x04af }
            long r2 = r2.timeout     // Catch:{ Exception -> 0x04af }
            r5.readTimeout(r2, r4)     // Catch:{ Exception -> 0x04af }
        L_0x0471:
            okhttp3.ConnectionPool r2 = pool     // Catch:{ Exception -> 0x04af }
            r5.connectionPool(r2)     // Catch:{ Exception -> 0x04af }
            r2 = 0
            r5.retryOnConnectionFailure(r2)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r2 = r1.options     // Catch:{ Exception -> 0x04af }
            java.lang.Boolean r2 = r2.followRedirect     // Catch:{ Exception -> 0x04af }
            boolean r2 = r2.booleanValue()     // Catch:{ Exception -> 0x04af }
            r5.followRedirects(r2)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r2 = r1.options     // Catch:{ Exception -> 0x04af }
            java.lang.Boolean r2 = r2.followRedirect     // Catch:{ Exception -> 0x04af }
            boolean r2 = r2.booleanValue()     // Catch:{ Exception -> 0x04af }
            r5.followSslRedirects(r2)     // Catch:{ Exception -> 0x04af }
            r5.retryOnConnectionFailure(r7)     // Catch:{ Exception -> 0x04af }
            okhttp3.OkHttpClient$Builder r2 = enableTls12OnPreLollipop(r5)     // Catch:{ Exception -> 0x04af }
            okhttp3.OkHttpClient r2 = r2.build()     // Catch:{ Exception -> 0x04af }
            okhttp3.Call r0 = r2.newCall(r0)     // Catch:{ Exception -> 0x04af }
            java.util.HashMap r2 = taskTable     // Catch:{ Exception -> 0x04af }
            java.lang.String r3 = r1.taskId     // Catch:{ Exception -> 0x04af }
            r2.put(r3, r0)     // Catch:{ Exception -> 0x04af }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$3 r2 = new com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$3     // Catch:{ Exception -> 0x04af }
            r2.<init>()     // Catch:{ Exception -> 0x04af }
            r0.enqueue(r2)     // Catch:{ Exception -> 0x04af }
            goto L_0x04db
        L_0x04af:
            r0 = move-exception
            r0.printStackTrace()
            r17.releaseTaskResource()
            com.facebook.react.bridge.Callback r2 = r1.callback
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "ReactNativeBlobUtil request error: "
            r3.append(r4)
            java.lang.String r4 = r0.getMessage()
            r3.append(r4)
            java.lang.Throwable r0 = r0.getCause()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r2.invoke(r0)
        L_0x04db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.run():void");
    }

    /* renamed from: com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$4  reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$RequestType;
        static final /* synthetic */ int[] $SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$ResponseType;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|5|6|7|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|5|6|7|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0043 */
        static {
            /*
                com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseType[] r0 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.ResponseType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$ResponseType = r0
                r1 = 1
                com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseType r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.ResponseType.KeepInMemory     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$ResponseType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseType r3 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.ResponseType.FileStorage     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType[] r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                $SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$RequestType = r2
                com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r3 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.SingleFile     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = $SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$RequestType     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.AsIs     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = $SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$RequestType     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r1 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.Form     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = $SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$RequestType     // Catch:{ NoSuchFieldError -> 0x004e }
                com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$RequestType r1 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.RequestType.WithoutBody     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.AnonymousClass4.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public void releaseTaskResource() {
        if (taskTable.containsKey(this.taskId)) {
            taskTable.remove(this.taskId);
        }
        if (androidDownloadManagerTaskTable.containsKey(this.taskId)) {
            androidDownloadManagerTaskTable.remove(this.taskId);
        }
        if (uploadProgressReport.containsKey(this.taskId)) {
            uploadProgressReport.remove(this.taskId);
        }
        if (progressReport.containsKey(this.taskId)) {
            progressReport.remove(this.taskId);
        }
        ReactNativeBlobUtilBody reactNativeBlobUtilBody = this.requestBody;
        if (reactNativeBlobUtilBody != null) {
            reactNativeBlobUtilBody.clearRequestBody();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:50|51|52|53|(1:55)(1:56)) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0055 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:52:0x0167 */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x016d A[Catch:{ IOException -> 0x0192 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0180 A[Catch:{ IOException -> 0x0192 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void done(okhttp3.Response r13) {
        /*
            r12 = this;
            boolean r0 = r12.isBlobResponse(r13)
            com.facebook.react.bridge.WritableMap r1 = r12.getResponseInfo(r13, r0)
            r12.emitStateEvent(r1)
            int[] r1 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.AnonymousClass4.$SwitchMap$com$ReactNativeBlobUtil$ReactNativeBlobUtilReq$ResponseType
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseType r2 = r12.responseType
            int r2 = r2.ordinal()
            r1 = r1[r2]
            java.lang.String r2 = "path"
            java.lang.String r3 = "UTF-8"
            java.lang.String r4 = "utf8"
            r5 = 3
            r6 = 0
            r7 = 2
            r8 = 1
            r9 = 0
            if (r1 == r8) goto L_0x00d8
            if (r1 == r7) goto L_0x004e
            com.facebook.react.bridge.Callback r0 = r12.callback     // Catch:{ IOException -> 0x0041 }
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch:{ IOException -> 0x0041 }
            r1[r6] = r9     // Catch:{ IOException -> 0x0041 }
            r1[r8] = r4     // Catch:{ IOException -> 0x0041 }
            java.lang.String r2 = new java.lang.String     // Catch:{ IOException -> 0x0041 }
            okhttp3.ResponseBody r4 = r13.body()     // Catch:{ IOException -> 0x0041 }
            byte[] r4 = r4.bytes()     // Catch:{ IOException -> 0x0041 }
            r2.<init>(r4, r3)     // Catch:{ IOException -> 0x0041 }
            r1[r7] = r2     // Catch:{ IOException -> 0x0041 }
            r0.invoke(r1)     // Catch:{ IOException -> 0x0041 }
            goto L_0x019d
        L_0x0041:
            com.facebook.react.bridge.Callback r0 = r12.callback
            java.lang.String r1 = "ReactNativeBlobUtil failed to encode response data to UTF8 string."
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r9}
            r0.invoke(r1)
            goto L_0x019d
        L_0x004e:
            okhttp3.ResponseBody r0 = r13.body()
            r0.bytes()     // Catch:{ Exception -> 0x0055 }
        L_0x0055:
            com.ReactNativeBlobUtil.Response.ReactNativeBlobUtilFileResp r0 = (com.ReactNativeBlobUtil.Response.ReactNativeBlobUtilFileResp) r0     // Catch:{ ClassCastException -> 0x0083 }
            if (r0 == 0) goto L_0x006c
            boolean r0 = r0.isDownloadComplete()
            if (r0 != 0) goto L_0x006c
            com.facebook.react.bridge.Callback r0 = r12.callback
            java.lang.String r1 = "Download interrupted."
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r9}
            r0.invoke(r1)
            goto L_0x019d
        L_0x006c:
            java.lang.String r0 = r12.destPath
            java.lang.String r1 = "?append=true"
            java.lang.String r3 = ""
            java.lang.String r0 = r0.replace(r1, r3)
            r12.destPath = r0
            com.facebook.react.bridge.Callback r1 = r12.callback
            java.lang.Object[] r0 = new java.lang.Object[]{r9, r2, r0}
            r1.invoke(r0)
            goto L_0x019d
        L_0x0083:
            if (r0 == 0) goto L_0x00cc
            okio.BufferedSource r13 = r0.source()     // Catch:{ IOException -> 0x00ac }
            okio.Buffer r13 = r13.buffer()     // Catch:{ IOException -> 0x00ac }
            long r1 = r13.size()     // Catch:{ IOException -> 0x00ac }
            r3 = 0
            int r13 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r13 <= 0) goto L_0x0099
            r13 = r8
            goto L_0x009a
        L_0x0099:
            r13 = r6
        L_0x009a:
            long r1 = r0.contentLength()     // Catch:{ IOException -> 0x00ac }
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x00a3
            r6 = r8
        L_0x00a3:
            if (r13 == 0) goto L_0x00b0
            if (r6 == 0) goto L_0x00b0
            java.lang.String r13 = r0.string()     // Catch:{ IOException -> 0x00ac }
            goto L_0x00b1
        L_0x00ac:
            r13 = move-exception
            r13.printStackTrace()
        L_0x00b0:
            r13 = r9
        L_0x00b1:
            com.facebook.react.bridge.Callback r0 = r12.callback
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unexpected FileStorage response file: "
            r1.append(r2)
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            java.lang.Object[] r13 = new java.lang.Object[]{r13, r9}
            r0.invoke(r13)
            goto L_0x00d7
        L_0x00cc:
            com.facebook.react.bridge.Callback r13 = r12.callback
            java.lang.String r0 = "Unexpected FileStorage response with no file."
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r9}
            r13.invoke(r0)
        L_0x00d7:
            return
        L_0x00d8:
            if (r0 == 0) goto L_0x0123
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r0 = r12.options     // Catch:{ IOException -> 0x0192 }
            java.lang.Boolean r0 = r0.auto     // Catch:{ IOException -> 0x0192 }
            boolean r0 = r0.booleanValue()     // Catch:{ IOException -> 0x0192 }
            if (r0 == 0) goto L_0x0123
            java.lang.String r0 = r12.taskId     // Catch:{ IOException -> 0x0192 }
            java.lang.String r0 = com.ReactNativeBlobUtil.ReactNativeBlobUtilFS.getTmpPath(r0)     // Catch:{ IOException -> 0x0192 }
            okhttp3.ResponseBody r1 = r13.body()     // Catch:{ IOException -> 0x0192 }
            java.io.InputStream r1 = r1.byteStream()     // Catch:{ IOException -> 0x0192 }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0192 }
            java.io.File r4 = new java.io.File     // Catch:{ IOException -> 0x0192 }
            r4.<init>(r0)     // Catch:{ IOException -> 0x0192 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x0192 }
            r4 = 10240(0x2800, float:1.4349E-41)
            byte[] r4 = new byte[r4]     // Catch:{ IOException -> 0x0192 }
        L_0x0100:
            int r10 = r1.read(r4)     // Catch:{ IOException -> 0x0192 }
            r11 = -1
            if (r10 == r11) goto L_0x010b
            r3.write(r4, r6, r10)     // Catch:{ IOException -> 0x0192 }
            goto L_0x0100
        L_0x010b:
            r1.close()     // Catch:{ IOException -> 0x0192 }
            r3.flush()     // Catch:{ IOException -> 0x0192 }
            r3.close()     // Catch:{ IOException -> 0x0192 }
            com.facebook.react.bridge.Callback r1 = r12.callback     // Catch:{ IOException -> 0x0192 }
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch:{ IOException -> 0x0192 }
            r3[r6] = r9     // Catch:{ IOException -> 0x0192 }
            r3[r8] = r2     // Catch:{ IOException -> 0x0192 }
            r3[r7] = r0     // Catch:{ IOException -> 0x0192 }
            r1.invoke(r3)     // Catch:{ IOException -> 0x0192 }
            goto L_0x019d
        L_0x0123:
            okhttp3.ResponseBody r0 = r13.body()     // Catch:{ IOException -> 0x0192 }
            byte[] r0 = r0.bytes()     // Catch:{ IOException -> 0x0192 }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseFormat r1 = r12.responseFormat     // Catch:{ IOException -> 0x0192 }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseFormat r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.ResponseFormat.BASE64     // Catch:{ IOException -> 0x0192 }
            java.lang.String r10 = "base64"
            if (r1 != r2) goto L_0x0145
            com.facebook.react.bridge.Callback r1 = r12.callback     // Catch:{ IOException -> 0x0192 }
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ IOException -> 0x0192 }
            r2[r6] = r9     // Catch:{ IOException -> 0x0192 }
            r2[r8] = r10     // Catch:{ IOException -> 0x0192 }
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r7)     // Catch:{ IOException -> 0x0192 }
            r2[r7] = r0     // Catch:{ IOException -> 0x0192 }
            r1.invoke(r2)     // Catch:{ IOException -> 0x0192 }
            return
        L_0x0145:
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r3)     // Catch:{ CharacterCodingException -> 0x0167 }
            java.nio.charset.CharsetDecoder r2 = r1.newDecoder()     // Catch:{ CharacterCodingException -> 0x0167 }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r0)     // Catch:{ CharacterCodingException -> 0x0167 }
            r2.decode(r3)     // Catch:{ CharacterCodingException -> 0x0167 }
            java.lang.String r2 = new java.lang.String     // Catch:{ CharacterCodingException -> 0x0167 }
            r2.<init>(r0, r1)     // Catch:{ CharacterCodingException -> 0x0167 }
            com.facebook.react.bridge.Callback r1 = r12.callback     // Catch:{ CharacterCodingException -> 0x0167 }
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch:{ CharacterCodingException -> 0x0167 }
            r3[r6] = r9     // Catch:{ CharacterCodingException -> 0x0167 }
            r3[r8] = r4     // Catch:{ CharacterCodingException -> 0x0167 }
            r3[r7] = r2     // Catch:{ CharacterCodingException -> 0x0167 }
            r1.invoke(r3)     // Catch:{ CharacterCodingException -> 0x0167 }
            goto L_0x019d
        L_0x0167:
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseFormat r1 = r12.responseFormat     // Catch:{ IOException -> 0x0192 }
            com.ReactNativeBlobUtil.ReactNativeBlobUtilReq$ResponseFormat r2 = com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.ResponseFormat.UTF8     // Catch:{ IOException -> 0x0192 }
            if (r1 != r2) goto L_0x0180
            java.lang.String r1 = new java.lang.String     // Catch:{ IOException -> 0x0192 }
            r1.<init>(r0)     // Catch:{ IOException -> 0x0192 }
            com.facebook.react.bridge.Callback r0 = r12.callback     // Catch:{ IOException -> 0x0192 }
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ IOException -> 0x0192 }
            r2[r6] = r9     // Catch:{ IOException -> 0x0192 }
            r2[r8] = r4     // Catch:{ IOException -> 0x0192 }
            r2[r7] = r1     // Catch:{ IOException -> 0x0192 }
            r0.invoke(r2)     // Catch:{ IOException -> 0x0192 }
            goto L_0x019d
        L_0x0180:
            com.facebook.react.bridge.Callback r1 = r12.callback     // Catch:{ IOException -> 0x0192 }
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ IOException -> 0x0192 }
            r2[r6] = r9     // Catch:{ IOException -> 0x0192 }
            r2[r8] = r10     // Catch:{ IOException -> 0x0192 }
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r7)     // Catch:{ IOException -> 0x0192 }
            r2[r7] = r0     // Catch:{ IOException -> 0x0192 }
            r1.invoke(r2)     // Catch:{ IOException -> 0x0192 }
            goto L_0x019d
        L_0x0192:
            com.facebook.react.bridge.Callback r0 = r12.callback
            java.lang.String r1 = "ReactNativeBlobUtil failed to encode response data to BASE64 string."
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r9}
            r0.invoke(r1)
        L_0x019d:
            okhttp3.ResponseBody r13 = r13.body()
            r13.close()
            r12.releaseTaskResource()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.done(okhttp3.Response):void");
    }

    public static ReactNativeBlobUtilProgressConfig getReportProgress(String str) {
        if (!progressReport.containsKey(str)) {
            return null;
        }
        return (ReactNativeBlobUtilProgressConfig) progressReport.get(str);
    }

    public static ReactNativeBlobUtilProgressConfig getReportUploadProgress(String str) {
        if (!uploadProgressReport.containsKey(str)) {
            return null;
        }
        return (ReactNativeBlobUtilProgressConfig) uploadProgressReport.get(str);
    }

    private WritableMap getResponseInfo(Response response, boolean z) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("status", response.code());
        createMap.putString("state", "2");
        createMap.putString("taskId", this.taskId);
        createMap.putBoolean("timeout", this.timeout);
        WritableMap createMap2 = Arguments.createMap();
        for (int i = 0; i < response.headers().size(); i++) {
            createMap2.putString(response.headers().name(i), response.headers().value(i));
        }
        WritableArray createArray = Arguments.createArray();
        Iterator it = this.redirects.iterator();
        while (it.hasNext()) {
            createArray.pushString((String) it.next());
        }
        createMap.putArray("redirects", createArray);
        createMap.putMap("headers", createMap2);
        Headers headers2 = response.headers();
        if (z) {
            createMap.putString("respType", "blob");
        } else if (getHeaderIgnoreCases(headers2, "content-type").equalsIgnoreCase("text/")) {
            createMap.putString("respType", TextBundle.TEXT_ENTRY);
        } else if (getHeaderIgnoreCases(headers2, "content-type").contains("application/json")) {
            createMap.putString("respType", "json");
        } else {
            createMap.putString("respType", "");
        }
        return createMap;
    }

    private boolean isBlobResponse(Response response) {
        boolean z;
        String headerIgnoreCases = getHeaderIgnoreCases(response.headers(), "Content-Type");
        boolean z2 = !headerIgnoreCases.equalsIgnoreCase("text/");
        boolean z3 = !headerIgnoreCases.equalsIgnoreCase("application/json");
        if (this.options.binaryContentTypes != null) {
            int i = 0;
            while (true) {
                if (i >= this.options.binaryContentTypes.size()) {
                    break;
                } else if (headerIgnoreCases.toLowerCase().contains(this.options.binaryContentTypes.getString(i).toLowerCase())) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if ((!z3 || z2) && !z) {
                return false;
            }
            return true;
        }
        z = false;
        if (!z3) {
        }
        return false;
    }

    private String getHeaderIgnoreCases(Headers headers2, String str) {
        String str2 = headers2.get(str);
        if (str2 != null) {
            return str2;
        }
        return headers2.get(str.toLowerCase()) == null ? "" : headers2.get(str.toLowerCase());
    }

    private String getHeaderIgnoreCases(HashMap hashMap, String str) {
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        String str3 = (String) hashMap.get(str.toLowerCase());
        return str3 == null ? "" : str3;
    }

    private void emitStateEvent(WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) ReactNativeBlobUtil.RCTContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilState", writableMap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00e7 A[SYNTHETIC, Splitter:B:26:0x00e7] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0122  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onReceive(android.content.Context r14, android.content.Intent r15) {
        /*
            r13 = this;
            java.lang.String r14 = r15.getAction()
            java.lang.String r0 = "android.intent.action.DOWNLOAD_COMPLETE"
            boolean r14 = r0.equals(r14)
            if (r14 == 0) goto L_0x013f
            com.facebook.react.bridge.ReactApplicationContext r14 = com.ReactNativeBlobUtil.ReactNativeBlobUtil.RCTContext
            android.content.Context r14 = r14.getApplicationContext()
            android.os.Bundle r15 = r15.getExtras()
            java.lang.String r0 = "extra_download_id"
            long r0 = r15.getLong(r0)
            long r2 = r13.downloadManagerId
            int r15 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r15 != 0) goto L_0x013f
            r13.releaseTaskResource()
            android.app.DownloadManager$Query r15 = new android.app.DownloadManager$Query
            r15.<init>()
            r0 = 1
            long[] r1 = new long[r0]
            long r2 = r13.downloadManagerId
            r4 = 0
            r1[r4] = r2
            r15.setFilterById(r1)
            java.lang.String r1 = "download"
            java.lang.Object r1 = r14.getSystemService(r1)
            android.app.DownloadManager r1 = (android.app.DownloadManager) r1
            r1.query(r15)
            android.database.Cursor r15 = r1.query(r15)
            java.lang.String r1 = "Download manager failed to download from  "
            r2 = 0
            if (r15 != 0) goto L_0x0069
            com.facebook.react.bridge.Callback r14 = r13.callback
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r1)
            java.lang.String r0 = r13.url
            r15.append(r0)
            java.lang.String r0 = ". Query was unsuccessful "
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            java.lang.Object[] r15 = new java.lang.Object[]{r15, r2, r2}
            r14.invoke(r15)
            return
        L_0x0069:
            boolean r3 = r15.moveToFirst()     // Catch:{ all -> 0x013a }
            r5 = 2
            r6 = 3
            if (r3 == 0) goto L_0x00d7
            java.lang.String r3 = "status"
            int r3 = r15.getColumnIndex(r3)     // Catch:{ all -> 0x013a }
            int r3 = r15.getInt(r3)     // Catch:{ all -> 0x013a }
            r7 = 16
            if (r3 != r7) goto L_0x00a9
            com.facebook.react.bridge.Callback r14 = r13.callback     // Catch:{ all -> 0x013a }
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch:{ all -> 0x013a }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x013a }
            r7.<init>()     // Catch:{ all -> 0x013a }
            r7.append(r1)     // Catch:{ all -> 0x013a }
            java.lang.String r1 = r13.url     // Catch:{ all -> 0x013a }
            r7.append(r1)     // Catch:{ all -> 0x013a }
            java.lang.String r1 = ". Status Code = "
            r7.append(r1)     // Catch:{ all -> 0x013a }
            r7.append(r3)     // Catch:{ all -> 0x013a }
            java.lang.String r1 = r7.toString()     // Catch:{ all -> 0x013a }
            r6[r4] = r1     // Catch:{ all -> 0x013a }
            r6[r0] = r2     // Catch:{ all -> 0x013a }
            r6[r5] = r2     // Catch:{ all -> 0x013a }
            r14.invoke(r6)     // Catch:{ all -> 0x013a }
            r15.close()
            return
        L_0x00a9:
            java.lang.String r1 = "local_uri"
            int r1 = r15.getColumnIndex(r1)     // Catch:{ all -> 0x013a }
            java.lang.String r1 = r15.getString(r1)     // Catch:{ all -> 0x013a }
            if (r1 == 0) goto L_0x00d7
            android.net.Uri r8 = android.net.Uri.parse(r1)     // Catch:{ all -> 0x013a }
            android.content.ContentResolver r7 = r14.getContentResolver()     // Catch:{ all -> 0x013a }
            java.lang.String[] r9 = new java.lang.String[r0]     // Catch:{ all -> 0x013a }
            java.lang.String r14 = "_data"
            r9[r4] = r14     // Catch:{ all -> 0x013a }
            r10 = 0
            r11 = 0
            r12 = 0
            android.database.Cursor r14 = r7.query(r8, r9, r10, r11, r12)     // Catch:{ all -> 0x013a }
            if (r14 == 0) goto L_0x00d7
            r14.moveToFirst()     // Catch:{ all -> 0x013a }
            java.lang.String r1 = r14.getString(r4)     // Catch:{ all -> 0x013a }
            r14.close()     // Catch:{ all -> 0x013a }
            goto L_0x00d8
        L_0x00d7:
            r1 = r2
        L_0x00d8:
            r15.close()
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r14 = r13.options
            com.facebook.react.bridge.ReadableMap r14 = r14.addAndroidDownloads
            java.lang.String r15 = "path"
            boolean r14 = r14.hasKey(r15)
            if (r14 == 0) goto L_0x0122
            com.ReactNativeBlobUtil.ReactNativeBlobUtilConfig r14 = r13.options     // Catch:{ Exception -> 0x0110 }
            com.facebook.react.bridge.ReadableMap r14 = r14.addAndroidDownloads     // Catch:{ Exception -> 0x0110 }
            java.lang.String r14 = r14.getString(r15)     // Catch:{ Exception -> 0x0110 }
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x0110 }
            r1.<init>(r14)     // Catch:{ Exception -> 0x0110 }
            boolean r1 = r1.exists()     // Catch:{ Exception -> 0x0110 }
            if (r1 == 0) goto L_0x0108
            com.facebook.react.bridge.Callback r1 = r13.callback     // Catch:{ Exception -> 0x0110 }
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x0110 }
            r3[r4] = r2     // Catch:{ Exception -> 0x0110 }
            r3[r0] = r15     // Catch:{ Exception -> 0x0110 }
            r3[r5] = r14     // Catch:{ Exception -> 0x0110 }
            r1.invoke(r3)     // Catch:{ Exception -> 0x0110 }
            goto L_0x013f
        L_0x0108:
            java.lang.Exception r14 = new java.lang.Exception     // Catch:{ Exception -> 0x0110 }
            java.lang.String r15 = "Download manager download failed, the file does not downloaded to destination."
            r14.<init>(r15)     // Catch:{ Exception -> 0x0110 }
            throw r14     // Catch:{ Exception -> 0x0110 }
        L_0x0110:
            r14 = move-exception
            r14.printStackTrace()
            com.facebook.react.bridge.Callback r15 = r13.callback
            java.lang.String r14 = r14.getLocalizedMessage()
            java.lang.Object[] r14 = new java.lang.Object[]{r14, r2}
            r15.invoke(r14)
            goto L_0x013f
        L_0x0122:
            if (r1 != 0) goto L_0x0130
            com.facebook.react.bridge.Callback r14 = r13.callback
            java.lang.String r0 = "Download manager could not resolve downloaded file path."
            java.lang.Object[] r15 = new java.lang.Object[]{r0, r15, r2}
            r14.invoke(r15)
            goto L_0x013f
        L_0x0130:
            com.facebook.react.bridge.Callback r14 = r13.callback
            java.lang.Object[] r15 = new java.lang.Object[]{r2, r15, r1}
            r14.invoke(r15)
            goto L_0x013f
        L_0x013a:
            r14 = move-exception
            r15.close()
            throw r14
        L_0x013f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ReactNativeBlobUtil.ReactNativeBlobUtilReq.onReceive(android.content.Context, android.content.Intent):void");
    }
}
