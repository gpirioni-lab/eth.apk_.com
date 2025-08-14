package androidx.core.splashscreen;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.splashscreen.SplashScreen;

/* compiled from: SplashScreen.kt */
public final class SplashScreen$Impl$setKeepOnScreenCondition$1 implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ View $contentView;
    final /* synthetic */ SplashScreen.Impl this$0;

    SplashScreen$Impl$setKeepOnScreenCondition$1(SplashScreen.Impl impl, View view) {
        this.this$0 = impl;
        this.$contentView = view;
    }

    public boolean onPreDraw() {
        if (this.this$0.getSplashScreenWaitPredicate().shouldKeepOnScreen()) {
            return false;
        }
        this.$contentView.getViewTreeObserver().removeOnPreDrawListener(this);
        SplashScreenViewProvider unused = this.this$0.getClass();
        return true;
    }
}
