package com.reactnativenavigation.views.stack.topbar.titlebar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.ReactInstanceManager;
import com.reactnativenavigation.react.ReactView;

@SuppressLint({"ViewConstructor"})
/* compiled from: TitleBarReactView.kt */
public final class TitleBarReactView extends ReactView {
    private boolean centered;

    @Deprecated
    public /* bridge */ /* synthetic */ void onChildStartedNativeGesture(MotionEvent motionEvent) {
        super.onChildStartedNativeGesture(motionEvent);
    }

    public TitleBarReactView(Context context, ReactInstanceManager reactInstanceManager, String str, String str2) {
        super(context, reactInstanceManager, str, str2);
    }

    public final boolean getCentered() {
        return this.centered;
    }

    public final void setCentered(boolean z) {
        this.centered = z;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        if (this.centered) {
            i2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            i = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        super.onMeasure(i, i2);
    }
}
