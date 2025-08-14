package im.status.ethereum;

import com.facebook.react.PackageList;
import com.reactnativecommunity.blurview.BlurViewPackage;
import com.reactnativenavigation.react.NavigationReactNativeHost;
import im.status.ethereum.keycard.RNStatusKeycardPackage;
import im.status.ethereum.module.StatusPackage;
import im.status.ethereum.pushnotifications.PushNotificationPackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainApplication.kt */
public final class MainApplication$mReactNativeHost$1 extends NavigationReactNativeHost {
    private final boolean isHermesEnabled = true;
    private final boolean isNewArchEnabled;

    /* access modifiers changed from: protected */
    public String getJSMainModuleName() {
        return "index";
    }

    public boolean getUseDeveloperSupport() {
        return false;
    }

    MainApplication$mReactNativeHost$1(MainApplication mainApplication) {
        super(mainApplication);
    }

    /* access modifiers changed from: protected */
    public List getPackages() {
        ArrayList packages = new PackageList(this).getPackages();
        packages.add(new StatusPackage(RootUtil.INSTANCE.isDeviceRooted()));
        packages.add(new RNStatusKeycardPackage());
        packages.add(new PushNotificationPackage());
        packages.add(new BlurViewPackage());
        Intrinsics.checkNotNullExpressionValue(packages, "apply(...)");
        return packages;
    }

    /* access modifiers changed from: protected */
    public boolean isNewArchEnabled() {
        return this.isNewArchEnabled;
    }

    /* access modifiers changed from: protected */
    public Boolean isHermesEnabled() {
        return Boolean.valueOf(this.isHermesEnabled);
    }
}
