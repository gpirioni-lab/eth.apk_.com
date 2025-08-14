package com.aurelhubert.ahbottomnavigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorUpdateListener;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.aurelhubert.ahbottomnavigation.AHBottomNavigation;
import com.google.android.material.snackbar.Snackbar$SnackbarLayout;
import com.google.android.material.tabs.TabLayout;

public class AHBottomNavigationBehavior<V extends View> extends VerticalScrollingBehavior<V> {
    private static final Interpolator INTERPOLATOR = new LinearOutSlowInInterpolator();
    private boolean behaviorTranslationEnabled;
    private boolean fabBottomMarginInitialized;
    private float fabDefaultBottomMargin;
    private float fabTargetOffset;
    private boolean hidden;
    private int mSnackbarHeight;
    private TabLayout mTabLayout;
    private int mTabLayoutId;
    private int navigationBarHeight;
    private float snackBarY;
    private Snackbar$SnackbarLayout snackbarLayout;
    private float targetOffset;
    private ViewPropertyAnimatorCompat translationAnimator;

    public void onDirectionNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
    }

    /* access modifiers changed from: protected */
    public boolean onNestedDirectionFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2, int i) {
        return false;
    }

    public void onNestedVerticalOverScroll(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
    }

    public void removeOnNavigationPositionListener() {
    }

    public void setOnNavigationPositionListener(AHBottomNavigation.OnNavigationPositionListener onNavigationPositionListener) {
    }

    public AHBottomNavigationBehavior() {
        this.hidden = false;
        this.mSnackbarHeight = -1;
        this.navigationBarHeight = 0;
        this.fabBottomMarginInitialized = false;
        this.targetOffset = 0.0f;
        this.fabTargetOffset = 0.0f;
        this.fabDefaultBottomMargin = 0.0f;
        this.snackBarY = 0.0f;
        this.behaviorTranslationEnabled = true;
    }

    public AHBottomNavigationBehavior(boolean z, int i) {
        this.hidden = false;
        this.mSnackbarHeight = -1;
        this.fabBottomMarginInitialized = false;
        this.targetOffset = 0.0f;
        this.fabTargetOffset = 0.0f;
        this.fabDefaultBottomMargin = 0.0f;
        this.snackBarY = 0.0f;
        this.behaviorTranslationEnabled = z;
        this.navigationBarHeight = i;
    }

    public AHBottomNavigationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hidden = false;
        this.mSnackbarHeight = -1;
        this.navigationBarHeight = 0;
        this.fabBottomMarginInitialized = false;
        this.targetOffset = 0.0f;
        this.fabTargetOffset = 0.0f;
        this.fabDefaultBottomMargin = 0.0f;
        this.snackBarY = 0.0f;
        this.behaviorTranslationEnabled = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AHBottomNavigationBehavior_Params);
        this.mTabLayoutId = obtainStyledAttributes.getResourceId(R$styleable.AHBottomNavigationBehavior_Params_tabLayoutId, -1);
        obtainStyledAttributes.recycle();
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        boolean onLayoutChild = super.onLayoutChild(coordinatorLayout, view, i);
        if (this.mTabLayout == null && this.mTabLayoutId != -1) {
            this.mTabLayout = findTabLayout(view);
        }
        return onLayoutChild;
    }

    private TabLayout findTabLayout(View view) {
        int i = this.mTabLayoutId;
        if (i == 0) {
            return null;
        }
        return (TabLayout) view.findViewById(i);
    }

    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return super.onDependentViewChanged(coordinatorLayout, view, view2);
    }

    public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
        super.onDependentViewRemoved(coordinatorLayout, view, view2);
    }

    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view2 == null || !(view2 instanceof Snackbar$SnackbarLayout)) {
            return super.layoutDependsOn(coordinatorLayout, view, view2);
        }
        updateSnackbar(view, view2);
        return true;
    }

    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4) {
        super.onNestedScroll(coordinatorLayout, view, view2, i, i2, i3, i4);
        if (i2 < 0) {
            handleDirection(view, -1);
        } else if (i2 > 0) {
            handleDirection(view, 1);
        }
    }

    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
        return i == 2 || super.onStartNestedScroll(coordinatorLayout, view, view2, view3, i);
    }

    private void handleDirection(View view, int i) {
        if (this.behaviorTranslationEnabled) {
            if (i == -1 && this.hidden) {
                this.hidden = false;
                animateOffset(view, 0, false, true);
            } else if (i == 1 && !this.hidden) {
                this.hidden = true;
                animateOffset(view, view.getHeight(), false, true);
            }
        }
    }

    private void animateOffset(View view, int i, boolean z, boolean z2) {
        if (this.behaviorTranslationEnabled || z) {
            ensureOrCancelAnimator(view, z2);
            this.translationAnimator.translationY((float) i).start();
        }
    }

    private void ensureOrCancelAnimator(View view, boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.translationAnimator;
        long j = 300;
        if (viewPropertyAnimatorCompat == null) {
            ViewPropertyAnimatorCompat animate = ViewCompat.animate(view);
            this.translationAnimator = animate;
            if (!z) {
                j = 0;
            }
            animate.setDuration(j);
            this.translationAnimator.setUpdateListener(new ViewPropertyAnimatorUpdateListener() {
                public void onAnimationUpdate(View view) {
                    AHBottomNavigation.OnNavigationPositionListener unused = AHBottomNavigationBehavior.this.getClass();
                }
            });
            this.translationAnimator.setInterpolator(INTERPOLATOR);
            return;
        }
        if (!z) {
            j = 0;
        }
        viewPropertyAnimatorCompat.setDuration(j);
        this.translationAnimator.cancel();
    }

    public void setBehaviorTranslationEnabled(boolean z, int i) {
        this.behaviorTranslationEnabled = z;
        this.navigationBarHeight = i;
    }

    public void hideView(View view, int i, boolean z) {
        if (!this.hidden) {
            this.hidden = true;
            animateOffset(view, i, true, z);
        }
    }

    public void resetOffset(View view, boolean z) {
        if (this.hidden) {
            this.hidden = false;
            animateOffset(view, 0, true, z);
        }
    }

    public void updateSnackbar(View view, View view2) {
        if (view2 != null && (view2 instanceof Snackbar$SnackbarLayout)) {
            this.snackbarLayout = (Snackbar$SnackbarLayout) view2;
            if (this.mSnackbarHeight == -1) {
                this.mSnackbarHeight = view2.getHeight();
            }
            int measuredHeight = (int) (((float) view.getMeasuredHeight()) - view.getTranslationY());
            if (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, measuredHeight);
                view2.requestLayout();
            }
        }
    }

    public boolean isHidden() {
        return this.hidden;
    }
}
