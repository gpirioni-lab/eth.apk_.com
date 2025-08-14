package com.reactnativenavigation.viewcontrollers.stack;

import android.animation.Animator;
import android.animation.AnimatorSet;
import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.reactnativenavigation.viewcontrollers.stack.StackAnimator$animatePop$1", f = "StackAnimator.kt", l = {119}, m = "invokeSuspend")
/* compiled from: StackAnimator.kt */
final class StackAnimator$animatePop$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<Animator> $additionalAnimations;
    final /* synthetic */ ViewController<?> $appearing;
    final /* synthetic */ ViewController<?> $disappearing;
    final /* synthetic */ Options $disappearingOptions;
    final /* synthetic */ Runnable $onAnimationEnd;
    int label;
    final /* synthetic */ StackAnimator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StackAnimator$animatePop$1(StackAnimator stackAnimator, ViewController<?> viewController, Runnable runnable, Options options, ViewController<?> viewController2, List<? extends Animator> list, Continuation continuation) {
        super(2, continuation);
        this.this$0 = stackAnimator;
        this.$disappearing = viewController;
        this.$onAnimationEnd = runnable;
        this.$disappearingOptions = options;
        this.$appearing = viewController2;
        this.$additionalAnimations = list;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new StackAnimator$animatePop$1(this.this$0, this.$disappearing, this.$onAnimationEnd, this.$disappearingOptions, this.$appearing, this.$additionalAnimations, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StackAnimator$animatePop$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnimatorSet access$createPopAnimator = this.this$0.createPopAnimator(this.$disappearing, this.$onAnimationEnd);
            if (this.$disappearingOptions.animations.pop.getSharedElements().hasValue()) {
                StackAnimator stackAnimator = this.this$0;
                ViewController<?> viewController = this.$appearing;
                ViewController<?> viewController2 = this.$disappearing;
                Options options = this.$disappearingOptions;
                this.label = 1;
                if (stackAnimator.popWithElementTransitions(viewController, viewController2, options, access$createPopAnimator, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.this$0.popWithoutElementTransitions(this.$appearing, this.$disappearing, this.$disappearingOptions, access$createPopAnimator, this.$additionalAnimations);
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
