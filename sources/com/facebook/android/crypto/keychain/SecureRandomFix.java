package com.facebook.android.crypto.keychain;

public abstract class SecureRandomFix {
    private static boolean sFixApplied;

    private static void tryApplyOpenSSLFix() {
    }

    private static void tryInstallLinuxPRNGSecureRandom() {
    }

    public static class FixException extends RuntimeException {
        public FixException(Throwable th) {
            super("Error fixing the Android's SecureRandom", th);
        }
    }

    public static synchronized void tryApplyFixes() {
        synchronized (SecureRandomFix.class) {
            if (!sFixApplied) {
                try {
                    tryApplyOpenSSLFix();
                    tryInstallLinuxPRNGSecureRandom();
                    sFixApplied = true;
                } catch (Throwable th) {
                    throw new FixException(th);
                }
            }
        }
    }
}
