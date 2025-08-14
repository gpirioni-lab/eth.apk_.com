package androidx.core.splashscreen;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SplashScreen.kt */
public final class SplashScreen {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final Impl impl;

    /* compiled from: SplashScreen.kt */
    public interface KeepOnScreenCondition {
        boolean shouldKeepOnScreen();
    }

    public /* synthetic */ SplashScreen(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    private SplashScreen(Activity activity) {
        Impl impl2;
        if (Build.VERSION.SDK_INT >= 31) {
            impl2 = new Impl31(activity);
        } else {
            impl2 = new Impl(activity);
        }
        this.impl = impl2;
    }

    /* compiled from: SplashScreen.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SplashScreen installSplashScreen(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "<this>");
            SplashScreen splashScreen = new SplashScreen(activity, (DefaultConstructorMarker) null);
            splashScreen.install();
            return splashScreen;
        }
    }

    public final void setKeepOnScreenCondition(KeepOnScreenCondition keepOnScreenCondition) {
        Intrinsics.checkNotNullParameter(keepOnScreenCondition, "condition");
        this.impl.setKeepOnScreenCondition(keepOnScreenCondition);
    }

    /* access modifiers changed from: private */
    public final void install() {
        this.impl.install();
    }

    /* compiled from: SplashScreen.kt */
    private static class Impl {
        private final Activity activity;
        private Integer backgroundColor;
        private Integer backgroundResId;
        private int finalThemeId;
        private boolean hasBackground;
        private Drawable icon;
        private KeepOnScreenCondition splashScreenWaitPredicate = new SplashScreen$Impl$$ExternalSyntheticLambda0();

        /* access modifiers changed from: private */
        /* renamed from: splashScreenWaitPredicate$lambda-0  reason: not valid java name */
        public static final boolean m68splashScreenWaitPredicate$lambda0() {
            return false;
        }

        public Impl(Activity activity2) {
            Intrinsics.checkNotNullParameter(activity2, "activity");
            this.activity = activity2;
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final KeepOnScreenCondition getSplashScreenWaitPredicate() {
            return this.splashScreenWaitPredicate;
        }

        public final void setSplashScreenWaitPredicate(KeepOnScreenCondition keepOnScreenCondition) {
            Intrinsics.checkNotNullParameter(keepOnScreenCondition, "<set-?>");
            this.splashScreenWaitPredicate = keepOnScreenCondition;
        }

        public void install() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = this.activity.getTheme();
            boolean z = true;
            if (theme.resolveAttribute(R$attr.windowSplashScreenBackground, typedValue, true)) {
                this.backgroundResId = Integer.valueOf(typedValue.resourceId);
                this.backgroundColor = Integer.valueOf(typedValue.data);
            }
            if (theme.resolveAttribute(R$attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
                this.icon = theme.getDrawable(typedValue.resourceId);
            }
            if (theme.resolveAttribute(R$attr.splashScreenIconSize, typedValue, true)) {
                if (typedValue.resourceId != R$dimen.splashscreen_icon_size_with_background) {
                    z = false;
                }
                this.hasBackground = z;
            }
            Intrinsics.checkNotNullExpressionValue(theme, "currentTheme");
            setPostSplashScreenTheme(theme, typedValue);
        }

        /* access modifiers changed from: protected */
        public final void setPostSplashScreenTheme(Resources.Theme theme, TypedValue typedValue) {
            Intrinsics.checkNotNullParameter(theme, "currentTheme");
            Intrinsics.checkNotNullParameter(typedValue, "typedValue");
            if (theme.resolveAttribute(R$attr.postSplashScreenTheme, typedValue, true)) {
                int i = typedValue.resourceId;
                this.finalThemeId = i;
                if (i != 0) {
                    this.activity.setTheme(i);
                }
            }
        }

        public void setKeepOnScreenCondition(KeepOnScreenCondition keepOnScreenCondition) {
            Intrinsics.checkNotNullParameter(keepOnScreenCondition, "keepOnScreenCondition");
            this.splashScreenWaitPredicate = keepOnScreenCondition;
            View findViewById = this.activity.findViewById(16908290);
            findViewById.getViewTreeObserver().addOnPreDrawListener(new SplashScreen$Impl$setKeepOnScreenCondition$1(this, findViewById));
        }
    }

    /* compiled from: SplashScreen.kt */
    private static final class Impl31 extends Impl {
        private final ViewGroup.OnHierarchyChangeListener hierarchyListener;
        private boolean mDecorFitWindowInsets = true;
        private ViewTreeObserver.OnPreDrawListener preDrawListener;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public Impl31(Activity activity) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.hierarchyListener = new SplashScreen$Impl31$hierarchyListener$1(this, activity);
        }

        public final void setMDecorFitWindowInsets(boolean z) {
            this.mDecorFitWindowInsets = z;
        }

        public final boolean computeDecorFitsWindow(SplashScreenView splashScreenView) {
            Intrinsics.checkNotNullParameter(splashScreenView, "child");
            WindowInsets m = SplashScreen$Impl31$$ExternalSyntheticApiModelOutline0.m().build();
            Intrinsics.checkNotNullExpressionValue(m, "Builder().build()");
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            return m != splashScreenView.getRootView().computeSystemWindowInsets(m, rect) || !rect.isEmpty();
        }

        public void install() {
            Resources.Theme theme = getActivity().getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "activity.theme");
            setPostSplashScreenTheme(theme, new TypedValue());
            ((ViewGroup) getActivity().getWindow().getDecorView()).setOnHierarchyChangeListener(this.hierarchyListener);
        }

        public void setKeepOnScreenCondition(KeepOnScreenCondition keepOnScreenCondition) {
            Intrinsics.checkNotNullParameter(keepOnScreenCondition, "keepOnScreenCondition");
            setSplashScreenWaitPredicate(keepOnScreenCondition);
            View findViewById = getActivity().findViewById(16908290);
            ViewTreeObserver viewTreeObserver = findViewById.getViewTreeObserver();
            if (this.preDrawListener != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.preDrawListener);
            }
            SplashScreen$Impl31$setKeepOnScreenCondition$1 splashScreen$Impl31$setKeepOnScreenCondition$1 = new SplashScreen$Impl31$setKeepOnScreenCondition$1(this, findViewById);
            this.preDrawListener = splashScreen$Impl31$setKeepOnScreenCondition$1;
            viewTreeObserver.addOnPreDrawListener(splashScreen$Impl31$setKeepOnScreenCondition$1);
        }
    }
}
