package im.status.ethereum.module;

import com.facebook.react.bridge.Callback;
import im.status.ethereum.module.StatusBackendClient;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class StatusBackendClient$Companion$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ StatusBackendClient f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ String f$2;
    public final /* synthetic */ Callback f$3;

    public /* synthetic */ StatusBackendClient$Companion$$ExternalSyntheticLambda0(StatusBackendClient statusBackendClient, String str, String str2, Callback callback) {
        this.f$0 = statusBackendClient;
        this.f$1 = str;
        this.f$2 = str2;
        this.f$3 = callback;
    }

    public final void run() {
        StatusBackendClient.Companion.executeStatusGoRequestWithCallback$lambda$4(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
