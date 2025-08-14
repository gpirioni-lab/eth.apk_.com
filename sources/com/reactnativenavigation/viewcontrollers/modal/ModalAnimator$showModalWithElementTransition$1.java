package com.reactnativenavigation.viewcontrollers.modal;

import android.animation.AnimatorSet;
import com.reactnativenavigation.options.TransitionAnimationOptions;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.reactnativenavigation.viewcontrollers.modal.ModalAnimator$showModalWithElementTransition$1", f = "ModalAnimator.kt", l = {54, 56}, m = "invokeSuspend")
/* compiled from: ModalAnimator.kt */
final class ModalAnimator$showModalWithElementTransition$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TransitionAnimationOptions $animationOptions;
    final /* synthetic */ ViewController<?> $appearing;
    final /* synthetic */ ViewController<?> $disappearing;
    final /* synthetic */ AnimatorSet $set;
    Object L$0;
    int label;
    final /* synthetic */ ModalAnimator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ModalAnimator$showModalWithElementTransition$1(ViewController<?> viewController, TransitionAnimationOptions transitionAnimationOptions, ModalAnimator modalAnimator, ViewController<?> viewController2, AnimatorSet animatorSet, Continuation continuation) {
        super(2, continuation);
        this.$appearing = viewController;
        this.$animationOptions = transitionAnimationOptions;
        this.this$0 = modalAnimator;
        this.$disappearing = viewController2;
        this.$set = animatorSet;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new ModalAnimator$showModalWithElementTransition$1(this.$appearing, this.$animationOptions, this.this$0, this.$disappearing, this.$set, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ModalAnimator$showModalWithElementTransition$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00b2 A[LOOP:0: B:20:0x00ac->B:22:0x00b2, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0022
            if (r1 == r3) goto L_0x001e
            if (r1 != r2) goto L_0x0016
            java.lang.Object r0 = r10.L$0
            com.reactnativenavigation.options.AnimationOptions r0 = (com.reactnativenavigation.options.AnimationOptions) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x0080
        L_0x0016:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x001e:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x0048
        L_0x0022:
            kotlin.ResultKt.throwOnFailure(r11)
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r11 = r10.$appearing
            com.reactnativenavigation.options.params.Bool r1 = new com.reactnativenavigation.options.params.Bool
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r1.<init>(r4)
            r11.setWaitForRender(r1)
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r11 = r10.$appearing
            android.view.ViewGroup r11 = r11.getView()
            r1 = 0
            r11.setAlpha(r1)
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r11 = r10.$appearing
            r10.label = r3
            java.lang.Object r11 = com.reactnativenavigation.utils.ViewControllerKt.awaitRender(r11, r10)
            if (r11 != r0) goto L_0x0048
            return r0
        L_0x0048:
            com.reactnativenavigation.options.TransitionAnimationOptions r11 = r10.$animationOptions
            com.reactnativenavigation.options.AnimationOptions r11 = r11.getEnter()
            boolean r11 = r11.isFadeAnimation()
            if (r11 == 0) goto L_0x005b
            com.reactnativenavigation.options.TransitionAnimationOptions r11 = r10.$animationOptions
            com.reactnativenavigation.options.AnimationOptions r11 = r11.getEnter()
            goto L_0x0065
        L_0x005b:
            com.reactnativenavigation.viewcontrollers.modal.ModalAnimator r11 = r10.this$0
            com.reactnativenavigation.options.StackAnimationOptions r11 = r11.defaultAnimation
            com.reactnativenavigation.options.animations.ViewAnimationOptions r11 = r11.content
            com.reactnativenavigation.options.AnimationOptions r11 = r11.enter
        L_0x0065:
            com.reactnativenavigation.viewcontrollers.modal.ModalAnimator r1 = r10.this$0
            com.reactnativenavigation.views.element.TransitionAnimatorCreator r4 = r1.transitionAnimatorCreator
            com.reactnativenavigation.options.TransitionAnimationOptions r5 = r10.$animationOptions
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r7 = r10.$disappearing
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r8 = r10.$appearing
            r10.L$0 = r11
            r10.label = r2
            r6 = r11
            r9 = r10
            java.lang.Object r1 = r4.create(r5, r6, r7, r8, r9)
            if (r1 != r0) goto L_0x007e
            return r0
        L_0x007e:
            r0 = r11
            r11 = r1
        L_0x0080:
            android.animation.AnimatorSet r11 = (android.animation.AnimatorSet) r11
            android.animation.AnimatorSet r1 = r10.$set
            android.animation.Animator[] r2 = new android.animation.Animator[r2]
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r4 = r10.$appearing
            android.view.ViewGroup r4 = r4.getView()
            java.lang.String r5 = "getView(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.animation.Animator r0 = r0.getAnimation(r4)
            r4 = 0
            r2[r4] = r0
            r2[r3] = r11
            r1.playTogether(r2)
            java.util.ArrayList r0 = r11.getListeners()
            java.lang.String r1 = "getListeners(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.animation.AnimatorSet r1 = r10.$set
            java.util.Iterator r0 = r0.iterator()
        L_0x00ac:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00bc
            java.lang.Object r2 = r0.next()
            android.animation.Animator$AnimatorListener r2 = (android.animation.Animator.AnimatorListener) r2
            r1.addListener(r2)
            goto L_0x00ac
        L_0x00bc:
            r11.removeAllListeners()
            android.animation.AnimatorSet r11 = r10.$set
            r11.start()
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.viewcontrollers.modal.ModalAnimator$showModalWithElementTransition$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
