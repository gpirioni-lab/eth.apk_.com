package com.facebook.crypto.cipher;

import com.facebook.crypto.util.Assertions;
import com.facebook.crypto.util.NativeCryptoLibrary;
import java.util.Locale;

public class NativeGCMCipher {
    private STATE mCurrentState = STATE.UNINITIALIZED;
    private final NativeCryptoLibrary mNativeCryptoLibrary;

    private enum STATE {
        UNINITIALIZED,
        ENCRYPT_INITIALIZED,
        DECRYPT_INITIALIZED,
        ENCRYPT_FINALIZED,
        DECRYPT_FINALIZED
    }

    private native int nativeDecryptFinal(byte[] bArr, int i);

    private native int nativeDecryptInit(byte[] bArr, byte[] bArr2);

    private native int nativeDestroy();

    private native int nativeEncryptFinal(byte[] bArr, int i);

    private native int nativeEncryptInit(byte[] bArr, byte[] bArr2);

    private static native int nativeFailure();

    private native int nativeGetCipherBlockSize();

    private native int nativeUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    private native int nativeUpdateAad(byte[] bArr, int i);

    public NativeGCMCipher(NativeCryptoLibrary nativeCryptoLibrary) {
        this.mNativeCryptoLibrary = nativeCryptoLibrary;
    }

    public void encryptInit(byte[] bArr, byte[] bArr2) {
        Assertions.checkState(this.mCurrentState == STATE.UNINITIALIZED, "Cipher has already been initialized");
        this.mNativeCryptoLibrary.ensureCryptoLoaded();
        if (nativeEncryptInit(bArr, bArr2) != nativeFailure()) {
            this.mCurrentState = STATE.ENCRYPT_INITIALIZED;
            return;
        }
        throw new NativeGCMCipherException("encryptInit");
    }

    public void decryptInit(byte[] bArr, byte[] bArr2) {
        Assertions.checkState(this.mCurrentState == STATE.UNINITIALIZED, "Cipher has already been initialized");
        this.mNativeCryptoLibrary.ensureCryptoLoaded();
        if (nativeDecryptInit(bArr, bArr2) != nativeFailure()) {
            this.mCurrentState = STATE.DECRYPT_INITIALIZED;
            return;
        }
        throw new NativeGCMCipherException("decryptInit");
    }

    public int update(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        ensureInInitalizedState();
        int nativeUpdate = nativeUpdate(bArr, i, i2, bArr2, i3);
        if (nativeUpdate >= 0) {
            return nativeUpdate;
        }
        throw new NativeGCMCipherException(formatStrLocaleSafe("update: Offset = %d; DataLen = %d; Result = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(nativeUpdate)));
    }

    public void updateAad(byte[] bArr, int i) {
        ensureInInitalizedState();
        if (nativeUpdateAad(bArr, i) < 0) {
            throw new NativeGCMCipherException(formatStrLocaleSafe("updateAAd: DataLen = %d", Integer.valueOf(i)));
        }
    }

    public void encryptFinal(byte[] bArr, int i) {
        Assertions.checkState(this.mCurrentState == STATE.ENCRYPT_INITIALIZED, "Cipher has not been initialized");
        this.mCurrentState = STATE.ENCRYPT_FINALIZED;
        if (nativeEncryptFinal(bArr, i) == nativeFailure()) {
            throw new NativeGCMCipherException(formatStrLocaleSafe("encryptFinal: %d", Integer.valueOf(i)));
        }
    }

    public void decryptFinal(byte[] bArr, int i) {
        Assertions.checkState(this.mCurrentState == STATE.DECRYPT_INITIALIZED, "Cipher has not been initialized");
        this.mCurrentState = STATE.DECRYPT_FINALIZED;
        if (nativeDecryptFinal(bArr, i) == nativeFailure()) {
            throw new NativeGCMCipherException("The message could not be decrypted successfully.It has either been tampered with or the wrong resource is being decrypted.");
        }
    }

    public void destroy() {
        ensureInFinalizedState();
        if (nativeDestroy() != nativeFailure()) {
            this.mCurrentState = STATE.UNINITIALIZED;
            return;
        }
        throw new NativeGCMCipherException("destroy");
    }

    public int getCipherBlockSize() {
        ensureInInitalizedState();
        return nativeGetCipherBlockSize();
    }

    private void ensureInInitalizedState() {
        STATE state = this.mCurrentState;
        Assertions.checkState(state == STATE.DECRYPT_INITIALIZED || state == STATE.ENCRYPT_INITIALIZED, "Cipher has not been initialized");
    }

    private void ensureInFinalizedState() {
        STATE state = this.mCurrentState;
        Assertions.checkState(state == STATE.DECRYPT_FINALIZED || state == STATE.ENCRYPT_FINALIZED, "Cipher has not been finalized");
    }

    private String formatStrLocaleSafe(String str, Object... objArr) {
        return String.format((Locale) null, str, objArr);
    }
}
