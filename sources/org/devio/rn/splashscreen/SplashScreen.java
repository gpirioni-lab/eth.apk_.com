package org.devio.rn.splashscreen;

import android.app.Activity;
import android.app.Dialog;
import java.lang.ref.WeakReference;

public abstract class SplashScreen {
    /* access modifiers changed from: private */
    public static Boolean isAnimationFinished;
    private static WeakReference mActivity;
    /* access modifiers changed from: private */
    public static Dialog mSplashDialog;
    private static Boolean waiting;

    static {
        Boolean bool = Boolean.FALSE;
        isAnimationFinished = bool;
        waiting = bool;
    }

    public static void hide(final Activity activity) {
        if (activity == null) {
            WeakReference weakReference = mActivity;
            if (weakReference != null) {
                activity = (Activity) weakReference.get();
            } else {
                return;
            }
        }
        if (activity != null) {
            waiting = Boolean.TRUE;
            activity.runOnUiThread(new Runnable() {
                public void run() {
                    if (SplashScreen.mSplashDialog != null && SplashScreen.mSplashDialog.isShowing()) {
                        boolean isDestroyed = activity.isDestroyed();
                        if (!activity.isFinishing() && !isDestroyed && SplashScreen.isAnimationFinished.booleanValue()) {
                            SplashScreen.mSplashDialog.dismiss();
                            SplashScreen.mSplashDialog = null;
                        }
                    }
                }
            });
        }
    }
}
