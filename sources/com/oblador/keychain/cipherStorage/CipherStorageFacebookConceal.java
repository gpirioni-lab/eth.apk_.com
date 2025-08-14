package com.oblador.keychain.cipherStorage;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.util.Log;
import com.facebook.android.crypto.keychain.AndroidConceal;
import com.facebook.android.crypto.keychain.SharedPrefsBackedKeyChain;
import com.facebook.crypto.Crypto;
import com.facebook.crypto.CryptoConfig;
import com.facebook.crypto.Entity;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.SecurityLevel;
import com.oblador.keychain.cipherStorage.CipherStorage;
import com.oblador.keychain.decryptionHandler.DecryptionResultHandler;
import com.oblador.keychain.exceptions.CryptoFailedException;
import java.nio.charset.Charset;
import java.security.Key;

public class CipherStorageFacebookConceal extends CipherStorageBase {
    private final Crypto crypto;

    public String getCipherStorageName() {
        return "FacebookConceal";
    }

    public int getMinSupportedApiLevel() {
        return 16;
    }

    public boolean isBiometrySupported() {
        return false;
    }

    public boolean supportsSecureHardware() {
        return false;
    }

    public CipherStorageFacebookConceal(ReactApplicationContext reactApplicationContext) {
        this.crypto = AndroidConceal.get().createDefaultCrypto(new SharedPrefsBackedKeyChain(reactApplicationContext, CryptoConfig.KEY_256));
    }

    public SecurityLevel securityLevel() {
        return SecurityLevel.ANY;
    }

    public CipherStorage.EncryptionResult encrypt(String str, String str2, String str3, SecurityLevel securityLevel) {
        throwIfInsufficientLevel(securityLevel);
        throwIfNoCryptoAvailable();
        Entity createUsernameEntity = createUsernameEntity(str);
        Entity createPasswordEntity = createPasswordEntity(str);
        try {
            Crypto crypto2 = this.crypto;
            Charset charset = CipherStorageBase.UTF8;
            return new CipherStorage.EncryptionResult(crypto2.encrypt(str2.getBytes(charset), createUsernameEntity), this.crypto.encrypt(str3.getBytes(charset), createPasswordEntity), (CipherStorage) this);
        } catch (Throwable th) {
            throw new CryptoFailedException("Encryption failed for alias: " + str, th);
        }
    }

    public CipherStorage.DecryptionResult decrypt(String str, byte[] bArr, byte[] bArr2, SecurityLevel securityLevel) {
        throwIfInsufficientLevel(securityLevel);
        throwIfNoCryptoAvailable();
        Entity createUsernameEntity = createUsernameEntity(str);
        Entity createPasswordEntity = createPasswordEntity(str);
        try {
            byte[] decrypt = this.crypto.decrypt(bArr, createUsernameEntity);
            byte[] decrypt2 = this.crypto.decrypt(bArr2, createPasswordEntity);
            Charset charset = CipherStorageBase.UTF8;
            return new CipherStorage.DecryptionResult(new String(decrypt, charset), new String(decrypt2, charset), SecurityLevel.ANY);
        } catch (Throwable th) {
            throw new CryptoFailedException("Decryption failed for alias: " + str, th);
        }
    }

    public void decrypt(DecryptionResultHandler decryptionResultHandler, String str, byte[] bArr, byte[] bArr2, SecurityLevel securityLevel) {
        try {
            decryptionResultHandler.onDecrypt(decrypt(str, bArr, bArr2, securityLevel), (Throwable) null);
        } catch (Throwable th) {
            decryptionResultHandler.onDecrypt((CipherStorage.DecryptionResult) null, th);
        }
    }

    public void removeKey(String str) {
        String str2 = CipherStorageBase.LOG_TAG;
        Log.w(str2, "CipherStorageFacebookConceal removeKey called. alias: " + str);
    }

    /* access modifiers changed from: protected */
    public KeyGenParameterSpec.Builder getKeyGenSpecBuilder(String str, boolean z) {
        throw new CryptoFailedException("Not designed for a call");
    }

    /* access modifiers changed from: protected */
    public KeyInfo getKeyInfo(Key key) {
        throw new CryptoFailedException("Not designed for a call");
    }

    /* access modifiers changed from: protected */
    public Key generateKey(KeyGenParameterSpec keyGenParameterSpec) {
        throw new CryptoFailedException("Not designed for a call");
    }

    /* access modifiers changed from: protected */
    public String getEncryptionTransformation() {
        throw new AssertionException("Not designed for a call");
    }

    private void throwIfNoCryptoAvailable() {
        if (!this.crypto.isAvailable()) {
            throw new CryptoFailedException("Crypto is missing");
        }
    }

    private static Entity createUsernameEntity(String str) {
        String entityPrefix = getEntityPrefix(str);
        return Entity.create(entityPrefix + "user");
    }

    private static Entity createPasswordEntity(String str) {
        String entityPrefix = getEntityPrefix(str);
        return Entity.create(entityPrefix + "pass");
    }

    private static String getEntityPrefix(String str) {
        return "RN_KEYCHAIN:" + str;
    }
}
