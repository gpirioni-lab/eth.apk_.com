package com.reactnativenavigation.viewcontrollers.modal;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import com.reactnativenavigation.options.AnimationOptions;
import com.reactnativenavigation.options.TransitionAnimationOptions;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.reactnativenavigation.viewcontrollers.modal.ModalAnimator$showModalWithoutElementTransition$1", f = "ModalAnimator.kt", l = {}, m = "invokeSuspend")
/* compiled from: ModalAnimator.kt */
final class ModalAnimator$showModalWithoutElementTransition$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TransitionAnimationOptions $animationOptions;
    final /* synthetic */ ViewController<?> $appearing;
    final /* synthetic */ ViewController<?> $disappearing;
    final /* synthetic */ AnimatorSet $set;
    int label;
    final /* synthetic */ ModalAnimator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ModalAnimator$showModalWithoutElementTransition$1(TransitionAnimationOptions transitionAnimationOptions, ViewController<?> viewController, ModalAnimator modalAnimator, ViewController<?> viewController2, AnimatorSet animatorSet, Continuation continuation) {
        super(2, continuation);
        this.$animationOptions = transitionAnimationOptions;
        this.$appearing = viewController;
        this.this$0 = modalAnimator;
        this.$disappearing = viewController2;
        this.$set = animatorSet;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new ModalAnimator$showModalWithoutElementTransition$1(this.$animationOptions, this.$appearing, this.this$0, this.$disappearing, this.$set, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ModalAnimator$showModalWithoutElementTransition$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Animator animator;
        Animator animator2;
        Object unused = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$animationOptions.getEnter().hasValue()) {
                AnimationOptions enter = this.$animationOptions.getEnter();
                ViewGroup view = this.$appearing.getView();
                Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                animator = enter.getAnimation(view);
            } else {
                animator = this.this$0.getDefaultPushAnimation(this.$appearing.getView());
                Intrinsics.checkNotNullExpressionValue(animator, "getDefaultPushAnimation(...)");
            }
            Unit unit = null;
            if (this.$disappearing == null || !this.$animationOptions.getExit().hasValue()) {
                animator2 = null;
            } else {
                AnimationOptions exit = this.$animationOptions.getExit();
                ViewGroup view2 = this.$disappearing.getView();
                Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                animator2 = exit.getAnimation(view2);
            }
            if (animator2 != null) {
                this.$set.playTogether(new Animator[]{animator, animator2});
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.$set.playTogether(new Animator[]{animator});
            }
            this.$set.start();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
