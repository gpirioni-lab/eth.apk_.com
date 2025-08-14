package com.reactnativenavigation.views.touch;

import android.view.MotionEvent;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.options.params.NullBool;
import com.reactnativenavigation.react.ReactView;
import com.reactnativenavigation.utils.MotionEventKt;
import com.reactnativenavigation.views.component.ComponentLayout;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OverlayTouchDelegate.kt */
public class OverlayTouchDelegate {
    private final ComponentLayout component;
    private Bool interceptTouchOutside = new NullBool();
    private final ReactView reactView;

    public OverlayTouchDelegate(ComponentLayout componentLayout, ReactView reactView2) {
        Intrinsics.checkNotNullParameter(componentLayout, "component");
        Intrinsics.checkNotNullParameter(reactView2, "reactView");
        this.component = componentLayout;
        this.reactView = reactView2;
    }

    public final Bool getInterceptTouchOutside() {
        return this.interceptTouchOutside;
    }

    public final void setInterceptTouchOutside(Bool bool) {
        Intrinsics.checkNotNullParameter(bool, "<set-?>");
        this.interceptTouchOutside = bool;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        boolean z = this.interceptTouchOutside.hasValue() && motionEvent.getActionMasked() == 0;
        if (z) {
            return handleDown(motionEvent);
        }
        if (!z) {
            return this.component.superOnInterceptTouchEvent(motionEvent);
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean handleDown(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        boolean coordinatesInsideView = MotionEventKt.coordinatesInsideView(motionEvent, this.reactView.getChildAt(0));
        if (coordinatesInsideView) {
            return this.component.superOnInterceptTouchEvent(motionEvent);
        }
        if (!coordinatesInsideView) {
            return this.interceptTouchOutside.isFalse();
        }
        throw new NoWhenBranchMatchedException();
    }
}
