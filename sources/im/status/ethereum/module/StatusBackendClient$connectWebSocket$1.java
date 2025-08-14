package im.status.ethereum.module;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: StatusBackendClient.kt */
public final class StatusBackendClient$connectWebSocket$1 extends WebSocketListener {
    StatusBackendClient$connectWebSocket$1() {
    }

    public void onMessage(WebSocket webSocket, String str) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(str, TextBundle.TEXT_ENTRY);
        StatusModule instance = StatusModule.Companion.getInstance();
        if (instance != null) {
            instance.handleSignal(str);
        }
    }

    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(th, "t");
        String message = th.getMessage();
        Log.e("StatusBackendClient", "WebSocket error: " + message);
    }
}
