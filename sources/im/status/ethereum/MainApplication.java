package im.status.ethereum;

import android.webkit.WebView;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.modules.network.OkHttpClientProvider;
import com.reactnativenavigation.NavigationApplication;

/* compiled from: MainApplication.kt */
public final class MainApplication extends NavigationApplication {
    private final MainApplication$mReactNativeHost$1 mReactNativeHost = new MainApplication$mReactNativeHost$1(this);

    public ReactNativeHost getReactNativeHost() {
        return this.mReactNativeHost;
    }

    public void onCreate() {
        super.onCreate();
        OkHttpClientProvider.setOkHttpClientFactory(new StatusOkHttpClientFactory());
        WebView.setWebContentsDebuggingEnabled(false);
    }
}
