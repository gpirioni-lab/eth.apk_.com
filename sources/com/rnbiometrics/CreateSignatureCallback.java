package com.rnbiometrics;

import android.util.Base64;
import androidx.biometric.BiometricPrompt;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableNativeMap;
import im.status.ethereum.BuildConfig;
import java.security.Signature;

public class CreateSignatureCallback extends BiometricPrompt.AuthenticationCallback {
    private String payload;
    private Promise promise;

    public CreateSignatureCallback(Promise promise2, String str) {
        this.promise = promise2;
        this.payload = str;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        super.onAuthenticationError(i, charSequence);
        if (i == 13 || i == 10) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putBoolean("success", false);
            writableNativeMap.putString(BuildConfig.LOG_LEVEL, "User cancellation");
            this.promise.resolve(writableNativeMap);
            return;
        }
        this.promise.reject(charSequence.toString(), charSequence.toString());
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        super.onAuthenticationSucceeded(authenticationResult);
        try {
            Signature signature = authenticationResult.getCryptoObject().getSignature();
            signature.update(this.payload.getBytes());
            String replaceAll = Base64.encodeToString(signature.sign(), 0).replaceAll("\r", "").replaceAll("\n", "");
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putBoolean("success", true);
            writableNativeMap.putString("signature", replaceAll);
            this.promise.resolve(writableNativeMap);
        } catch (Exception e) {
            Promise promise2 = this.promise;
            promise2.reject("Error creating signature: " + e.getMessage(), "Error creating signature");
        }
    }
}
