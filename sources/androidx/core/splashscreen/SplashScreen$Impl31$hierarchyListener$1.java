package androidx.core.splashscreen;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.splashscreen.SplashScreen;

/* compiled from: SplashScreen.kt */
public final class SplashScreen$Impl31$hierarchyListener$1 implements ViewGroup.OnHierarchyChangeListener {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ SplashScreen.Impl31 this$0;

    public void onChildViewRemoved(View view, View view2) {
    }

    SplashScreen$Impl31$hierarchyListener$1(SplashScreen.Impl31 impl31, Activity activity) {
        this.this$0 = impl31;
        this.$activity = activity;
    }

    public void onChildViewAdded(View view, View view2) {
        if (SplashScreen$Impl31$hierarchyListener$1$$ExternalSyntheticApiModelOutline0.m(view2)) {
            SplashScreen.Impl31 impl31 = this.this$0;
            impl31.setMDecorFitWindowInsets(impl31.computeDecorFitsWindow(SplashScreen$Impl31$hierarchyListener$1$$ExternalSyntheticApiModelOutline1.m(view2)));
            ((ViewGroup) this.$activity.getWindow().getDecorView()).setOnHierarchyChangeListener((ViewGroup.OnHierarchyChangeListener) null);
        }
    }
}
