package com.reactnativenavigation.views.animations;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.reactnativenavigation.utils.ViewUtils;
import com.reactnativenavigation.views.animations.BaseViewAnimator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultViewAnimatorCreator.kt */
public final class DefaultViewAnimatorCreator implements ViewAnimatorCreator {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final long DURATION = 300;
    private static final FastOutSlowInInterpolator fastOutSlowInInterpolator = new FastOutSlowInInterpolator();

    /* compiled from: DefaultViewAnimatorCreator.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Animator getShowAnimator(View view, BaseViewAnimator.HideDirection hideDirection, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hideDirection, "hideDirection");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, new float[]{((float) (hideDirection == BaseViewAnimator.HideDirection.Up ? 1 : -1)) * (((float) (-ViewUtils.getHeight(view))) - f), 0.0f});
        ofFloat.setInterpolator(fastOutSlowInInterpolator);
        ofFloat.setDuration(DURATION);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    public Animator getHideAnimator(View view, BaseViewAnimator.HideDirection hideDirection, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hideDirection, "hideDirection");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, new float[]{view.getTranslationY(), ((float) (hideDirection == BaseViewAnimator.HideDirection.Up ? -1 : 1)) * (((float) view.getMeasuredHeight()) + f)});
        ofFloat.setInterpolator(fastOutSlowInInterpolator);
        ofFloat.setDuration(DURATION);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }
}
