package com.oblador.keychain.cipherStorage;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.util.Log;
import com.oblador.keychain.SecurityLevel;
import com.oblador.keychain.cipherStorage.CipherStorage;
import com.oblador.keychain.cipherStorage.CipherStorageBase;
import com.oblador.keychain.decryptionHandler.DecryptionResultHandler;
import com.oblador.keychain.exceptions.CryptoFailedException;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;

public class CipherStorageKeystoreAesCbc extends CipherStorageBase {
    public String getCipherStorageName() {
        return "KeystoreAESCBC";
    }

    public String getDefaultAliasServiceName() {
        return "RN_KEYCHAIN_DEFAULT_ALIAS";
    }

    /* access modifiers changed from: protected */
    public String getEncryptionAlgorithm() {
        return "AES";
    }

    /* access modifiers changed from: protected */
    public String getEncryptionTransformation() {
        return "AES/CBC/PKCS7Padding";
    }

    public int getMinSupportedApiLevel() {
        return 23;
    }

    public boolean isBiometrySupported() {
        return false;
    }

    public SecurityLevel securityLevel() {
        return SecurityLevel.SECURE_HARDWARE;
    }

    public CipherStorage.EncryptionResult encrypt(String str, String str2, String str3, SecurityLevel securityLevel) {
        throwIfInsufficientLevel(securityLevel);
        try {
            Key extractGeneratedKey = extractGeneratedKey(CipherStorageBase.getDefaultAliasIfEmpty(str, getDefaultAliasServiceName()), securityLevel, new AtomicInteger(1));
            return new CipherStorage.EncryptionResult(encryptString(extractGeneratedKey, str2), encryptString(extractGeneratedKey, str3), (CipherStorage) this);
        } catch (GeneralSecurityException e) {
            throw new CryptoFailedException("Could not encrypt data with alias: " + str, e);
        } catch (Throwable th) {
            throw new CryptoFailedException("Unknown error with alias: " + str + ", error: " + th.getMessage(), th);
        }
    }

    public CipherStorage.DecryptionResult decrypt(String str, byte[] bArr, byte[] bArr2, SecurityLevel securityLevel) {
        throwIfInsufficientLevel(securityLevel);
        try {
            Key extractGeneratedKey = extractGeneratedKey(CipherStorageBase.getDefaultAliasIfEmpty(str, getDefaultAliasServiceName()), securityLevel, new AtomicInteger(1));
            return new CipherStorage.DecryptionResult(decryptBytes(extractGeneratedKey, bArr), decryptBytes(extractGeneratedKey, bArr2), getSecurityLevel(extractGeneratedKey));
        } catch (GeneralSecurityException e) {
            throw new CryptoFailedException("Could not decrypt data with alias: " + str, e);
        } catch (Throwable th) {
            throw new CryptoFailedException("Unknown error with alias: " + str + ", error: " + th.getMessage(), th);
        }
    }

    public void decrypt(DecryptionResultHandler decryptionResultHandler, String str, byte[] bArr, byte[] bArr2, SecurityLevel securityLevel) {
        try {
            decryptionResultHandler.onDecrypt(decrypt(str, bArr, bArr2, securityLevel), (Throwable) null);
        } catch (Throwable th) {
            decryptionResultHandler.onDecrypt((CipherStorage.DecryptionResult) null, th);
        }
    }

    /* access modifiers changed from: protected */
    public KeyGenParameterSpec.Builder getKeyGenSpecBuilder(String str, boolean z) {
        return new KeyGenParameterSpec.Builder(str, 3).setBlockModes(new String[]{"CBC"}).setEncryptionPaddings(new String[]{"PKCS7Padding"}).setRandomizedEncryptionRequired(true).setKeySize(256);
    }

    /* access modifiers changed from: protected */
    public KeyInfo getKeyInfo(Key key) {
        return (KeyInfo) SecretKeyFactory.getInstance(key.getAlgorithm(), "AndroidKeyStore").getKeySpec((SecretKey) key, KeyInfo.class);
    }

    /* access modifiers changed from: protected */
    public Key generateKey(KeyGenParameterSpec keyGenParameterSpec) {
        KeyGenerator instance = KeyGenerator.getInstance(getEncryptionAlgorithm(), "AndroidKeyStore");
        instance.init(keyGenParameterSpec);
        return instance.generateKey();
    }

    /* access modifiers changed from: protected */
    public String decryptBytes(Key key, byte[] bArr, CipherStorageBase.DecryptBytesHandler decryptBytesHandler) {
        Cipher cachedInstance = getCachedInstance();
        try {
            cachedInstance.init(2, key, CipherStorageBase.IV.readIv(bArr));
            return new String(cachedInstance.doFinal(bArr, 16, bArr.length - 16), CipherStorageBase.UTF8);
        } catch (Throwable th) {
            Log.w(CipherStorageBase.LOG_TAG, th.getMessage(), th);
            throw th;
        }
    }

    public byte[] encryptString(Key key, String str) {
        return encryptString(key, str, CipherStorageBase.IV.encrypt);
    }

    public String decryptBytes(Key key, byte[] bArr) {
        return decryptBytes(key, bArr, CipherStorageBase.IV.decrypt);
    }
}
