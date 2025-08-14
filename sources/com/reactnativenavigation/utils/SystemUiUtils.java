package com.reactnativenavigation.utils;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* compiled from: SystemUiUtils.kt */
public final class SystemUiUtils {
    public static final SystemUiUtils INSTANCE = new SystemUiUtils();
    private static final int STATUS_BAR_HEIGHT_L = 25;
    private static final int STATUS_BAR_HEIGHT_M = 24;
    public static final float STATUS_BAR_HEIGHT_TRANSLUCENCY = 0.65f;
    private static int navigationBarDefaultColor = -1;
    private static int statusBarHeight = -1;

    private SystemUiUtils() {
    }

    public final int getNavigationBarDefaultColor() {
        return navigationBarDefaultColor;
    }

    public static final int getStatusBarHeight(Activity activity) {
        int i;
        Integer num;
        int i2 = statusBarHeight;
        if (i2 > 0) {
            return i2;
        }
        if (activity != null) {
            Rect rect = new Rect();
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            window.getDecorView().getWindowVisibleDisplayFrame(rect);
            int i3 = rect.top;
            View findViewById = window.findViewById(16908290);
            if (findViewById != null) {
                Intrinsics.checkNotNull(findViewById);
                num = Integer.valueOf(Math.abs(findViewById.getTop() - i3));
            } else {
                num = null;
            }
            if (num != null) {
                i = num.intValue();
                int i4 = i;
                statusBarHeight = i4;
                return i4;
            }
        }
        i = 24;
        int i42 = i;
        statusBarHeight = i42;
        return i42;
    }

    public static final void saveStatusBarHeight(int i) {
        statusBarHeight = i;
    }

    public static final int getStatusBarHeightDp(Activity activity) {
        return (int) UiUtils.pxToDp(activity, (float) getStatusBarHeight(activity));
    }

    public static final void hideNavigationBar(Window window, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (window != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, view);
            windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.navigationBars());
            windowInsetsControllerCompat.setSystemBarsBehavior(2);
        }
    }

    public static final void showNavigationBar(Window window, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (window != null) {
            WindowCompat.setDecorFitsSystemWindows(window, true);
            new WindowInsetsControllerCompat(window, view).show(WindowInsetsCompat.Type.navigationBars());
        }
    }

    public static final void setStatusBarColorScheme(Window window, View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (window != null) {
            new WindowInsetsControllerCompat(window, view).setAppearanceLightStatusBars(z);
            int systemUiVisibility = view.getSystemUiVisibility();
            view.setSystemUiVisibility(z ? systemUiVisibility | PKIFailureInfo.certRevoked : systemUiVisibility & -8193);
        }
    }

    public static final void setStatusBarTranslucent(Window window) {
        if (window != null) {
            setStatusBarColor(window, window.getStatusBarColor(), true);
        }
    }

    public static final boolean isTranslucent(Window window) {
        return window != null && Color.alpha(window.getStatusBarColor()) < 255;
    }

    public static final void clearStatusBarTranslucency(Window window) {
        if (window != null) {
            setStatusBarColor(window, window.getStatusBarColor(), false);
        }
    }

    public static final void setStatusBarColor(Window window, int i, boolean z) {
        int alpha = Color.alpha(i);
        int argb = Color.argb((int) ((float) Math.ceil((double) (((!z || alpha != 255) ? ((float) alpha) / 255.0f : 0.65f) * ((float) 255)))), Color.red(i), Color.green(i), Color.blue(i));
        if (window != null) {
            window.setStatusBarColor(argb);
        }
    }

    public static final void hideStatusBar(Window window, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (window != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, view);
            windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.statusBars());
            windowInsetsControllerCompat.setSystemBarsBehavior(2);
        }
    }

    public static final void showStatusBar(Window window, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (window != null) {
            WindowCompat.setDecorFitsSystemWindows(window, true);
            new WindowInsetsControllerCompat(window, view).show(WindowInsetsCompat.Type.statusBars());
        }
    }

    public static final void setNavigationBarBackgroundColor(Window window, int i, boolean z) {
        if (window != null) {
            if (navigationBarDefaultColor == -1) {
                navigationBarDefaultColor = window.getNavigationBarColor();
            }
            new WindowInsetsControllerCompat(window, window.getDecorView()).setAppearanceLightNavigationBars(z);
            window.setNavigationBarColor(i);
        }
    }
}
