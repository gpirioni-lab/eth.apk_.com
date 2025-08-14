package com.facebook.react;

import cl.json.RNSharePackage;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilPackage;
import com.aakashns.reactnativedialogs.ReactNativeDialogsPackage;
import com.clipsub.RNShake.RNShakeEventPackage;
import com.dylanvann.fastimage.FastImageViewPackage;
import com.facebook.react.shell.MainPackageConfig;
import com.facebook.react.shell.MainReactPackage;
import com.horcrux.svg.SvgPackage;
import com.ibitcy.react_native_hole_view.RNHoleViewPackage;
import com.lugg.RNCConfig.RNCConfigPackage;
import com.oblador.keychain.KeychainPackage;
import com.ocetnik.timer.BackgroundTimerPackage;
import com.reactnative.ivpusic.imagepicker.PickerPackage;
import com.reactnativecommunity.asyncstorage.AsyncStoragePackage;
import com.reactnativecommunity.cameraroll.CameraRollPackage;
import com.reactnativecommunity.clipboard.ClipboardPackage;
import com.reactnativecommunity.netinfo.NetInfoPackage;
import com.reactnativecommunity.rctaudiotoolkit.AudioPackage;
import com.reactnativecommunity.slider.ReactSliderPackage;
import com.reactnativecommunity.webview.RNCWebViewPackage;
import com.reactnativemmkv.MmkvPackage;
import com.reactnativenavigation.react.NavigationPackage;
import com.rnbiometrics.ReactNativeBiometricsPackage;
import com.rncamerakit.RNCameraKitPackage;
import com.rnfs.RNFSPackage;
import com.rnlineargradient.LinearGradientPackage;
import com.swmansion.gesturehandler.RNGestureHandlerPackage;
import com.swmansion.reanimated.ReanimatedPackage;
import com.th3rdwave.safeareacontext.SafeAreaContextPackage;
import com.walletconnect.reactnativemodule.RNWalletConnectModulePackage;
import com.zoontek.rnpermissions.RNPermissionsPackage;
import fr.bamlab.rnimageresizer.ImageResizerPackage;
import io.invertase.firebase.app.ReactNativeFirebaseAppPackage;
import io.invertase.firebase.messaging.ReactNativeFirebaseMessagingPackage;
import java.util.ArrayList;
import java.util.Arrays;
import org.devio.rn.splashscreen.SplashScreenReactPackage;
import org.linusu.RNGetRandomValuesPackage;
import org.reactnative.maskedview.RNCMaskedViewPackage;
import org.wonday.orientation.OrientationPackage;
import org.wonday.pdf.RNPDFPackage;

public class PackageList {
    private ReactNativeHost reactNativeHost;

    public PackageList(ReactNativeHost reactNativeHost2) {
        this(reactNativeHost2, (MainPackageConfig) null);
    }

    public PackageList(ReactNativeHost reactNativeHost2, MainPackageConfig mainPackageConfig) {
        this.reactNativeHost = reactNativeHost2;
    }

    public ArrayList getPackages() {
        return new ArrayList(Arrays.asList(new ReactPackage[]{new MainReactPackage((MainPackageConfig) null), new RNCConfigPackage(), new ImageResizerPackage(), new AsyncStoragePackage(), new CameraRollPackage(), new ClipboardPackage(), new AudioPackage(), new RNCMaskedViewPackage(), new NetInfoPackage(), new ReactSliderPackage(), new ReactNativeFirebaseAppPackage(), new ReactNativeFirebaseMessagingPackage(), new RNWalletConnectModulePackage(), new BackgroundTimerPackage(), new ReactNativeBiometricsPackage(), new ReactNativeBlobUtilPackage(), new RNCameraKitPackage(), new ReactNativeDialogsPackage(), new FastImageViewPackage(), new RNFSPackage(), new RNGestureHandlerPackage(), new RNGetRandomValuesPackage(), new RNHoleViewPackage(), new PickerPackage(), new KeychainPackage(), new LinearGradientPackage(), new SplashScreenReactPackage(), new MmkvPackage(), new NavigationPackage(this.reactNativeHost), new OrientationPackage(), new RNPDFPackage(), new RNPermissionsPackage(), new ReanimatedPackage(), new SafeAreaContextPackage(), new RNShakeEventPackage(), new RNSharePackage(), new SvgPackage(), new RNCWebViewPackage()}));
    }
}
