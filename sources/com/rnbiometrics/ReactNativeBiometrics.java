package com.rnbiometrics;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import im.status.ethereum.BuildConfig;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.concurrent.Executors;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

public class ReactNativeBiometrics extends ReactContextBaseJavaModule {
    protected String biometricKeyAlias = "biometric_key";

    private boolean isCurrentSDKMarshmallowOrLater() {
        return true;
    }

    public String getName() {
        return "ReactNativeBiometrics";
    }

    public ReactNativeBiometrics(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void isSensorAvailable(ReadableMap readableMap, Promise promise) {
        try {
            if (isCurrentSDKMarshmallowOrLater()) {
                int canAuthenticate = BiometricManager.from(getReactApplicationContext()).canAuthenticate(getAllowedAuthenticators(readableMap.getBoolean("allowDeviceCredentials")));
                if (canAuthenticate == 0) {
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putBoolean("available", true);
                    writableNativeMap.putString("biometryType", "Biometrics");
                    promise.resolve(writableNativeMap);
                    return;
                }
                WritableNativeMap writableNativeMap2 = new WritableNativeMap();
                writableNativeMap2.putBoolean("available", false);
                if (canAuthenticate == 1) {
                    writableNativeMap2.putString(BuildConfig.LOG_LEVEL, "BIOMETRIC_ERROR_HW_UNAVAILABLE");
                } else if (canAuthenticate == 11) {
                    writableNativeMap2.putString(BuildConfig.LOG_LEVEL, "BIOMETRIC_ERROR_NONE_ENROLLED");
                } else if (canAuthenticate == 12) {
                    writableNativeMap2.putString(BuildConfig.LOG_LEVEL, "BIOMETRIC_ERROR_NO_HARDWARE");
                }
                promise.resolve(writableNativeMap2);
                return;
            }
            WritableNativeMap writableNativeMap3 = new WritableNativeMap();
            writableNativeMap3.putBoolean("available", false);
            writableNativeMap3.putString(BuildConfig.LOG_LEVEL, "Unsupported android version");
            promise.resolve(writableNativeMap3);
        } catch (Exception e) {
            promise.reject("Error detecting biometrics availability: " + e.getMessage(), "Error detecting biometrics availability: " + e.getMessage());
        }
    }

    @ReactMethod
    public void createKeys(ReadableMap readableMap, Promise promise) {
        try {
            if (isCurrentSDKMarshmallowOrLater()) {
                deleteBiometricKey();
                KeyPairGenerator instance = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                instance.initialize(new KeyGenParameterSpec.Builder(this.biometricKeyAlias, 4).setDigests(new String[]{McElieceCCA2KeyGenParameterSpec.SHA256}).setSignaturePaddings(new String[]{"PKCS1"}).setAlgorithmParameterSpec(new RSAKeyGenParameterSpec(2048, RSAKeyGenParameterSpec.F4)).setUserAuthenticationRequired(true).build());
                String replaceAll = Base64.encodeToString(instance.generateKeyPair().getPublic().getEncoded(), 0).replaceAll("\r", "").replaceAll("\n", "");
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putString("publicKey", replaceAll);
                promise.resolve(writableNativeMap);
                return;
            }
            promise.reject("Cannot generate keys on android versions below 6.0", "Cannot generate keys on android versions below 6.0");
        } catch (Exception e) {
            promise.reject("Error generating public private keys: " + e.getMessage(), "Error generating public private keys");
        }
    }

    @ReactMethod
    public void deleteKeys(Promise promise) {
        if (!doesBiometricKeyExist()) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putBoolean("keysDeleted", false);
            promise.resolve(writableNativeMap);
        } else if (deleteBiometricKey()) {
            WritableNativeMap writableNativeMap2 = new WritableNativeMap();
            writableNativeMap2.putBoolean("keysDeleted", true);
            promise.resolve(writableNativeMap2);
        } else {
            promise.reject("Error deleting biometric key from keystore", "Error deleting biometric key from keystore");
        }
    }

    @ReactMethod
    public void createSignature(final ReadableMap readableMap, final Promise promise) {
        if (isCurrentSDKMarshmallowOrLater()) {
            UiThreadUtil.runOnUiThread(new Runnable() {
                public void run() {
                    try {
                        String string = readableMap.getString("promptMessage");
                        String string2 = readableMap.getString("payload");
                        String string3 = readableMap.getString("cancelButtonText");
                        boolean z = readableMap.getBoolean("allowDeviceCredentials");
                        Signature instance = Signature.getInstance("SHA256withRSA");
                        KeyStore instance2 = KeyStore.getInstance("AndroidKeyStore");
                        instance2.load((KeyStore.LoadStoreParameter) null);
                        instance.initSign((PrivateKey) instance2.getKey(ReactNativeBiometrics.this.biometricKeyAlias, (char[]) null));
                        new BiometricPrompt((FragmentActivity) ReactNativeBiometrics.this.getCurrentActivity(), Executors.newSingleThreadExecutor(), new CreateSignatureCallback(promise, string2)).authenticate(ReactNativeBiometrics.this.getPromptInfo(string, string3, z), new BiometricPrompt.CryptoObject(instance));
                    } catch (Exception e) {
                        promise.reject("Error signing payload: " + e.getMessage(), "Error generating signature: " + e.getMessage());
                    }
                }
            });
        } else {
            promise.reject("Cannot generate keys on android versions below 6.0", "Cannot generate keys on android versions below 6.0");
        }
    }

    /* access modifiers changed from: private */
    public BiometricPrompt.PromptInfo getPromptInfo(String str, String str2, boolean z) {
        BiometricPrompt.PromptInfo.Builder title = new BiometricPrompt.PromptInfo.Builder().setTitle(str);
        title.setAllowedAuthenticators(getAllowedAuthenticators(z));
        if (!z || isCurrentSDK29OrEarlier()) {
            title.setNegativeButtonText(str2);
        }
        return title.build();
    }

    private int getAllowedAuthenticators(boolean z) {
        return (!z || isCurrentSDK29OrEarlier()) ? 15 : 32783;
    }

    private boolean isCurrentSDK29OrEarlier() {
        return Build.VERSION.SDK_INT <= 29;
    }

    @ReactMethod
    public void simplePrompt(final ReadableMap readableMap, final Promise promise) {
        if (isCurrentSDKMarshmallowOrLater()) {
            UiThreadUtil.runOnUiThread(new Runnable() {
                public void run() {
                    try {
                        new BiometricPrompt((FragmentActivity) ReactNativeBiometrics.this.getCurrentActivity(), Executors.newSingleThreadExecutor(), new SimplePromptCallback(promise)).authenticate(ReactNativeBiometrics.this.getPromptInfo(readableMap.getString("promptMessage"), readableMap.getString("cancelButtonText"), readableMap.getBoolean("allowDeviceCredentials")));
                    } catch (Exception e) {
                        promise.reject("Error displaying local biometric prompt: " + e.getMessage(), "Error displaying local biometric prompt: " + e.getMessage());
                    }
                }
            });
        } else {
            promise.reject("Cannot display biometric prompt on android versions below 6.0", "Cannot display biometric prompt on android versions below 6.0");
        }
    }

    @ReactMethod
    public void biometricKeysExist(Promise promise) {
        try {
            boolean doesBiometricKeyExist = doesBiometricKeyExist();
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putBoolean("keysExist", doesBiometricKeyExist);
            promise.resolve(writableNativeMap);
        } catch (Exception e) {
            promise.reject("Error checking if biometric key exists: " + e.getMessage(), "Error checking if biometric key exists: " + e.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public boolean doesBiometricKeyExist() {
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load((KeyStore.LoadStoreParameter) null);
            return instance.containsAlias(this.biometricKeyAlias);
        } catch (Exception unused) {
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public boolean deleteBiometricKey() {
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load((KeyStore.LoadStoreParameter) null);
            instance.deleteEntry(this.biometricKeyAlias);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
