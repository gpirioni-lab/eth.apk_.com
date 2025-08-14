package com.facebook.imagepipeline.backends.okhttp3;

import com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcher;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;

/* compiled from: OkHttpNetworkFetcher.kt */
public final class OkHttpNetworkFetcher$fetchWithRequest$2 implements Callback {
    final /* synthetic */ NetworkFetcher.Callback $callback;
    final /* synthetic */ OkHttpNetworkFetcher.OkHttpNetworkFetchState $fetchState;
    final /* synthetic */ OkHttpNetworkFetcher this$0;

    OkHttpNetworkFetcher$fetchWithRequest$2(OkHttpNetworkFetcher.OkHttpNetworkFetchState okHttpNetworkFetchState, OkHttpNetworkFetcher okHttpNetworkFetcher, NetworkFetcher.Callback callback) {
        this.$fetchState = okHttpNetworkFetchState;
        this.this$0 = okHttpNetworkFetcher;
        this.$callback = callback;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0088, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0089, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008c, code lost:
        throw r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onResponse(okhttp3.Call r9, okhttp3.Response r10) {
        /*
            r8 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcher$OkHttpNetworkFetchState r0 = r8.$fetchState
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.responseTime = r1
            okhttp3.ResponseBody r0 = r10.body()
            r1 = 0
            if (r0 == 0) goto L_0x008d
            com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcher r2 = r8.this$0
            com.facebook.imagepipeline.producers.NetworkFetcher$Callback r3 = r8.$callback
            com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcher$OkHttpNetworkFetchState r4 = r8.$fetchState
            boolean r5 = r10.isSuccessful()     // Catch:{ Exception -> 0x007b }
            if (r5 != 0) goto L_0x003f
            java.io.IOException r4 = new java.io.IOException     // Catch:{ Exception -> 0x007b }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x007b }
            r5.<init>()     // Catch:{ Exception -> 0x007b }
            java.lang.String r6 = "Unexpected HTTP code "
            r5.append(r6)     // Catch:{ Exception -> 0x007b }
            r5.append(r10)     // Catch:{ Exception -> 0x007b }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x007b }
            r4.<init>(r5)     // Catch:{ Exception -> 0x007b }
            r2.handleException(r9, r4, r3)     // Catch:{ Exception -> 0x007b }
            goto L_0x007f
        L_0x003f:
            com.facebook.imagepipeline.common.BytesRange$Companion r5 = com.facebook.imagepipeline.common.BytesRange.Companion     // Catch:{ Exception -> 0x007b }
            java.lang.String r6 = "Content-Range"
            java.lang.String r6 = r10.header(r6)     // Catch:{ Exception -> 0x007b }
            com.facebook.imagepipeline.common.BytesRange r5 = r5.fromContentRangeHeader(r6)     // Catch:{ Exception -> 0x007b }
            if (r5 == 0) goto L_0x0060
            int r6 = r5.from     // Catch:{ Exception -> 0x007b }
            if (r6 != 0) goto L_0x0058
            int r6 = r5.to     // Catch:{ Exception -> 0x007b }
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r7) goto L_0x0060
        L_0x0058:
            r4.setResponseBytesRange(r5)     // Catch:{ Exception -> 0x007b }
            r5 = 8
            r4.setOnNewResultStatusFlags(r5)     // Catch:{ Exception -> 0x007b }
        L_0x0060:
            long r4 = r0.contentLength()     // Catch:{ Exception -> 0x007b }
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L_0x006c
            r4 = 0
            goto L_0x0071
        L_0x006c:
            long r4 = r0.contentLength()     // Catch:{ Exception -> 0x007b }
            int r4 = (int) r4     // Catch:{ Exception -> 0x007b }
        L_0x0071:
            java.io.InputStream r5 = r0.byteStream()     // Catch:{ Exception -> 0x007b }
            r3.onResponse(r5, r4)     // Catch:{ Exception -> 0x007b }
            goto L_0x007f
        L_0x0079:
            r9 = move-exception
            goto L_0x0087
        L_0x007b:
            r4 = move-exception
            r2.handleException(r9, r4, r3)     // Catch:{ all -> 0x0079 }
        L_0x007f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0079 }
            kotlin.io.CloseableKt.closeFinally(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L_0x008d
        L_0x0087:
            throw r9     // Catch:{ all -> 0x0088 }
        L_0x0088:
            r10 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r9)
            throw r10
        L_0x008d:
            if (r1 != 0) goto L_0x00ac
            com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcher r0 = r8.this$0
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Response body null: "
            r2.append(r3)
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            r1.<init>(r10)
            com.facebook.imagepipeline.producers.NetworkFetcher$Callback r10 = r8.$callback
            r0.handleException(r9, r1, r10)
        L_0x00ac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcher$fetchWithRequest$2.onResponse(okhttp3.Call, okhttp3.Response):void");
    }

    public void onFailure(Call call, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(iOException, "e");
        this.this$0.handleException(call, iOException, this.$callback);
    }
}
