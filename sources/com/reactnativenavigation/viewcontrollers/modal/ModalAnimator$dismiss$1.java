package com.reactnativenavigation.viewcontrollers.modal;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import com.reactnativenavigation.options.AnimationOptions;
import com.reactnativenavigation.options.TransitionAnimationOptions;
import com.reactnativenavigation.utils.ScreenAnimationListener;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.reactnativenavigation.viewcontrollers.modal.ModalAnimator$dismiss$1", f = "ModalAnimator.kt", l = {87}, m = "invokeSuspend")
/* compiled from: ModalAnimator.kt */
final class ModalAnimator$dismiss$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TransitionAnimationOptions $animationOptions;
    final /* synthetic */ ViewController<?> $appearing;
    final /* synthetic */ ViewController<?> $disappearing;
    final /* synthetic */ ScreenAnimationListener $listener;
    Object L$0;
    int label;
    final /* synthetic */ ModalAnimator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ModalAnimator$dismiss$1(ModalAnimator modalAnimator, ViewController<?> viewController, ScreenAnimationListener screenAnimationListener, TransitionAnimationOptions transitionAnimationOptions, ViewController<?> viewController2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = modalAnimator;
        this.$disappearing = viewController;
        this.$listener = screenAnimationListener;
        this.$animationOptions = transitionAnimationOptions;
        this.$appearing = viewController2;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new ModalAnimator$dismiss$1(this.this$0, this.$disappearing, this.$listener, this.$animationOptions, this.$appearing, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ModalAnimator$dismiss$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        Animator animator;
        Animator animator2;
        ViewController<?> viewController;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getRunningAnimators$react_native_navigation_reactNative71Release().containsKey(this.$disappearing)) {
                AnimatorSet animatorSet3 = this.this$0.getRunningAnimators$react_native_navigation_reactNative71Release().get(this.$disappearing);
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                }
                this.$listener.onEnd();
                return Unit.INSTANCE;
            }
            animatorSet = this.this$0.createDismissAnimator(this.$disappearing, this.$listener);
            if (!this.$animationOptions.hasElementTransitions() || (viewController = this.$appearing) == null) {
                Unit unit = null;
                if (this.$appearing == null || !this.$animationOptions.getEnter().hasValue()) {
                    animator = null;
                } else {
                    AnimationOptions enter = this.$animationOptions.getEnter();
                    ViewGroup view = this.$appearing.getView();
                    Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                    animator = enter.getAnimation(view);
                }
                if (this.$animationOptions.getExit().hasValue()) {
                    AnimationOptions exit = this.$animationOptions.getExit();
                    ViewGroup view2 = this.$disappearing.getView();
                    Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                    animator2 = exit.getAnimation(view2);
                } else {
                    animator2 = this.this$0.getDefaultPopAnimation(this.$disappearing.getView());
                    Intrinsics.checkNotNullExpressionValue(animator2, "getDefaultPopAnimation(...)");
                }
                if (animator != null) {
                    animatorSet.playTogether(new Animator[]{animator, animator2});
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    animatorSet.playTogether(new Animator[]{animator2});
                }
                animatorSet.start();
                return Unit.INSTANCE;
            }
            ModalAnimator modalAnimator = this.this$0;
            ViewController<?> viewController2 = this.$disappearing;
            TransitionAnimationOptions transitionAnimationOptions = this.$animationOptions;
            this.L$0 = animatorSet;
            this.label = 1;
            if (modalAnimator.setupDismissAnimationWithSharedElementTransition(viewController2, viewController, transitionAnimationOptions, animatorSet, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            animatorSet2 = animatorSet;
        } else if (i == 1) {
            animatorSet2 = (AnimatorSet) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        animatorSet = animatorSet2;
        animatorSet.start();
        return Unit.INSTANCE;
    }
}
