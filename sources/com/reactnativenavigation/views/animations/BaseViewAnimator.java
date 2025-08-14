package com.reactnativenavigation.views.animations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import com.reactnativenavigation.options.AnimationOptions;
import com.reactnativenavigation.options.animations.ViewAnimationOptions;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.utils.ViewExtensionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: BaseViewAnimator.kt */
public class BaseViewAnimator<T extends View> {
    /* access modifiers changed from: private */
    public AnimationState animationState;
    private final ViewAnimatorCreator defaultAnimatorCreator;
    private Animator hideAnimator;
    private final BaseViewAnimator<T>.AnimatorListener hideAnimatorListener;
    private final HideDirection hideDirection;
    private Animator showAnimator;
    private final BaseViewAnimator<T>.AnimatorListener showAnimatorListener;
    protected T view;

    public static /* synthetic */ void getHideAnimator$annotations() {
    }

    public static /* synthetic */ void getShowAnimator$annotations() {
    }

    public void onHideAnimationEnd() {
    }

    public void onShowAnimationEnd() {
    }

    public BaseViewAnimator(HideDirection hideDirection2, T t, ViewAnimatorCreator viewAnimatorCreator) {
        Intrinsics.checkNotNullParameter(hideDirection2, "hideDirection");
        Intrinsics.checkNotNullParameter(viewAnimatorCreator, "defaultAnimatorCreator");
        this.hideDirection = hideDirection2;
        this.defaultAnimatorCreator = viewAnimatorCreator;
        this.showAnimator = new AnimatorSet();
        this.hideAnimator = new AnimatorSet();
        this.showAnimatorListener = new AnimatorListener(this, AnimationState.AnimatingEnter, 0);
        this.hideAnimatorListener = new AnimatorListener(this, AnimationState.AnimatingExit, 8);
        this.animationState = AnimationState.Idle;
        if (t != null) {
            setView(t);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BaseViewAnimator(HideDirection hideDirection2, View view2, ViewAnimatorCreator viewAnimatorCreator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hideDirection2, (i & 2) != 0 ? null : view2, (i & 4) != 0 ? new DefaultViewAnimatorCreator() : viewAnimatorCreator);
    }

    /* compiled from: BaseViewAnimator.kt */
    public enum HideDirection {
        Up,
        Down;

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        static {
            HideDirection[] $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: BaseViewAnimator.kt */
    private enum AnimationState {
        Idle,
        AnimatingEnter,
        AnimatingExit;

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        static {
            AnimationState[] $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* access modifiers changed from: protected */
    public final T getView() {
        T t = this.view;
        if (t != null) {
            return t;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    /* access modifiers changed from: protected */
    public final void setView(T t) {
        Intrinsics.checkNotNullParameter(t, "<set-?>");
        this.view = t;
    }

    public final Animator getShowAnimator() {
        return this.showAnimator;
    }

    private final void setShowAnimator(Animator animator) {
        this.showAnimator = animator;
        animator.addListener(this.showAnimatorListener);
        this.showAnimator.addListener(new BaseViewAnimator$special$$inlined$doOnEnd$1(this));
    }

    public final Animator getHideAnimator() {
        return this.hideAnimator;
    }

    public final void setHideAnimator(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "value");
        this.hideAnimator = animator;
        animator.addListener(this.hideAnimatorListener);
        this.hideAnimator.addListener(new BaseViewAnimator$special$$inlined$doOnEnd$2(this));
    }

    /* compiled from: BaseViewAnimator.kt */
    private final class AnimatorListener extends AnimatorListenerAdapter {
        private final int endVisibility;
        private boolean isCancelled;
        private final AnimationState startState;
        final /* synthetic */ BaseViewAnimator<T> this$0;

        public AnimatorListener(BaseViewAnimator baseViewAnimator, AnimationState animationState, int i) {
            Intrinsics.checkNotNullParameter(animationState, "startState");
            this.this$0 = baseViewAnimator;
            this.startState = animationState;
            this.endVisibility = i;
        }

        public final boolean isCancelled() {
            return this.isCancelled;
        }

        public final void setCancelled(boolean z) {
            this.isCancelled = z;
        }

        public void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            ViewExtensionsKt.resetViewProperties(this.this$0.getView());
            this.this$0.getView().setVisibility(0);
            this.this$0.animationState = this.startState;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.isCancelled = true;
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            if (!this.isCancelled) {
                this.this$0.animationState = AnimationState.Idle;
                this.this$0.getView().setVisibility(this.endVisibility);
            }
        }
    }

    private final boolean isOrWillBeVisible() {
        return isFullyVisible() || this.animationState == AnimationState.AnimatingEnter;
    }

    private final boolean isFullyVisible() {
        return getView().getVisibility() == 0 && this.animationState == AnimationState.Idle;
    }

    public final boolean isOrWillBeHidden() {
        return isFullyHidden() || this.animationState == AnimationState.AnimatingExit;
    }

    private final boolean isFullyHidden() {
        return getView().getVisibility() == 8 && this.animationState == AnimationState.Idle;
    }

    public void bindView(T t) {
        Intrinsics.checkNotNullParameter(t, "view");
        setView(t);
    }

    public final boolean isAnimatingHide() {
        return this.hideAnimator.isRunning();
    }

    public final boolean isAnimatingShow() {
        return this.showAnimator.isRunning();
    }

    public static /* synthetic */ Animator getPushAnimation$default(BaseViewAnimator baseViewAnimator, ViewAnimationOptions viewAnimationOptions, Bool bool, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                f = 0.0f;
            }
            return baseViewAnimator.getPushAnimation(viewAnimationOptions, bool, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPushAnimation");
    }

    public final Animator getPushAnimation(ViewAnimationOptions viewAnimationOptions, Bool bool, float f) {
        Intrinsics.checkNotNullParameter(viewAnimationOptions, "animation");
        Intrinsics.checkNotNullParameter(bool, "visible");
        if (isOrWillBeVisible() && bool.isFalse()) {
            this.showAnimator.cancel();
            setHideAnimator(viewAnimationOptions.exit.getAnimation(getView(), this.defaultAnimatorCreator.getHideAnimator(getView(), this.hideDirection, f)));
            return this.hideAnimator;
        } else if (!isOrWillBeHidden() || !bool.isTrueOrUndefined()) {
            return null;
        } else {
            this.hideAnimator.cancel();
            setShowAnimator(viewAnimationOptions.enter.getAnimation(getView(), this.defaultAnimatorCreator.getShowAnimator(getView(), this.hideDirection, f)));
            return this.showAnimator;
        }
    }

    public static /* synthetic */ Animator getPopAnimation$default(BaseViewAnimator baseViewAnimator, ViewAnimationOptions viewAnimationOptions, Bool bool, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                f = 0.0f;
            }
            return baseViewAnimator.getPopAnimation(viewAnimationOptions, bool, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPopAnimation");
    }

    public final Animator getPopAnimation(ViewAnimationOptions viewAnimationOptions, Bool bool, float f) {
        Intrinsics.checkNotNullParameter(viewAnimationOptions, "animation");
        Intrinsics.checkNotNullParameter(bool, "visible");
        if (isOrWillBeVisible() && bool.isFalse()) {
            this.showAnimator.cancel();
            setHideAnimator(viewAnimationOptions.exit.getAnimation(getView(), this.defaultAnimatorCreator.getHideAnimator(getView(), this.hideDirection, f)));
            return this.hideAnimator;
        } else if (!isOrWillBeHidden() || !bool.isTrueOrUndefined()) {
            return null;
        } else {
            this.hideAnimator.cancel();
            setShowAnimator(viewAnimationOptions.enter.getAnimation(getView(), this.defaultAnimatorCreator.getShowAnimator(getView(), this.hideDirection, f)));
            return this.showAnimator;
        }
    }

    public static /* synthetic */ Animator getSetStackRootAnimation$default(BaseViewAnimator baseViewAnimator, ViewAnimationOptions viewAnimationOptions, Bool bool, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                f = 0.0f;
            }
            return baseViewAnimator.getSetStackRootAnimation(viewAnimationOptions, bool, f);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSetStackRootAnimation");
    }

    public final Animator getSetStackRootAnimation(ViewAnimationOptions viewAnimationOptions, Bool bool, float f) {
        Intrinsics.checkNotNullParameter(viewAnimationOptions, "animation");
        Intrinsics.checkNotNullParameter(bool, "visible");
        if (isOrWillBeVisible() && bool.isFalse()) {
            this.showAnimator.cancel();
            setHideAnimator(viewAnimationOptions.exit.getAnimation(getView(), this.defaultAnimatorCreator.getHideAnimator(getView(), this.hideDirection, f)));
            return this.hideAnimator;
        } else if (!isOrWillBeHidden() || !bool.isTrueOrUndefined()) {
            return null;
        } else {
            this.hideAnimator.cancel();
            setShowAnimator(viewAnimationOptions.enter.getAnimation(getView(), this.defaultAnimatorCreator.getShowAnimator(getView(), this.hideDirection, f)));
            return this.showAnimator;
        }
    }

    public static /* synthetic */ void show$default(BaseViewAnimator baseViewAnimator, AnimationOptions animationOptions, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                animationOptions = new AnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            baseViewAnimator.show(animationOptions, f);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
    }

    public final void show(AnimationOptions animationOptions, float f) {
        Animator animator;
        Intrinsics.checkNotNullParameter(animationOptions, "options");
        if (!isOrWillBeVisible()) {
            if (animationOptions.hasValue()) {
                animationOptions.setValueDy(View.TRANSLATION_Y, -f, 0.0f);
                animator = animationOptions.getAnimation(getView());
            } else {
                animator = this.defaultAnimatorCreator.getShowAnimator(getView(), this.hideDirection, f);
            }
            setShowAnimator(animator);
            this.hideAnimator.cancel();
            this.showAnimator.start();
        }
    }

    public static /* synthetic */ void hide$default(BaseViewAnimator baseViewAnimator, AnimationOptions animationOptions, float f, Runnable runnable, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                animationOptions = new AnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
            }
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            if ((i & 4) != 0) {
                runnable = null;
            }
            baseViewAnimator.hide(animationOptions, f, runnable);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hide");
    }

    public void hide(AnimationOptions animationOptions, float f, Runnable runnable) {
        Animator animator;
        Intrinsics.checkNotNullParameter(animationOptions, "options");
        if (!isOrWillBeHidden()) {
            if (animationOptions.hasValue()) {
                animationOptions.setValueDy(View.TRANSLATION_Y, 0.0f, -f);
                animator = animationOptions.getAnimation(getView());
            } else {
                animator = this.defaultAnimatorCreator.getHideAnimator(getView(), this.hideDirection, f);
            }
            setHideAnimator(animator);
            this.showAnimator.cancel();
            Animator animator2 = this.hideAnimator;
            animator2.addListener(new BaseViewAnimator$hide$lambda$4$$inlined$doOnEnd$1(runnable));
            animator2.start();
        }
    }
}
