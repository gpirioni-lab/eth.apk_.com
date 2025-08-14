package com.facebook.android.crypto.keychain;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.facebook.crypto.CryptoConfig;
import com.facebook.crypto.keychain.KeyChain;

public class SharedPrefsBackedKeyChain implements KeyChain {
    protected byte[] mCipherKey;
    private final CryptoConfig mCryptoConfig;
    private final FixedSecureRandom mSecureRandom = new FixedSecureRandom();
    protected boolean mSetCipherKey;
    private final SharedPreferences mSharedPreferences;

    public SharedPrefsBackedKeyChain(Context context, CryptoConfig cryptoConfig) {
        this.mSharedPreferences = context.getSharedPreferences(prefNameForConfig(cryptoConfig), 0);
        this.mCryptoConfig = cryptoConfig;
    }

    private static String prefNameForConfig(CryptoConfig cryptoConfig) {
        if (cryptoConfig == CryptoConfig.KEY_128) {
            return "crypto";
        }
        return "crypto." + String.valueOf(cryptoConfig);
    }

    public synchronized byte[] getCipherKey() {
        if (!this.mSetCipherKey) {
            this.mCipherKey = maybeGenerateKey("cipher_key", this.mCryptoConfig.keyLength);
        }
        this.mSetCipherKey = true;
        return this.mCipherKey;
    }

    public byte[] getNewIV() {
        byte[] bArr = new byte[this.mCryptoConfig.ivLength];
        this.mSecureRandom.nextBytes(bArr);
        return bArr;
    }

    private byte[] maybeGenerateKey(String str, int i) {
        String string = this.mSharedPreferences.getString(str, (String) null);
        if (string == null) {
            return generateAndSaveKey(str, i);
        }
        return decodeFromPrefs(string);
    }

    private byte[] generateAndSaveKey(String str, int i) {
        byte[] bArr = new byte[i];
        this.mSecureRandom.nextBytes(bArr);
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        edit.putString(str, encodeForPrefs(bArr));
        edit.commit();
        return bArr;
    }

    /* access modifiers changed from: package-private */
    public byte[] decodeFromPrefs(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* access modifiers changed from: package-private */
    public String encodeForPrefs(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 0);
    }
}
