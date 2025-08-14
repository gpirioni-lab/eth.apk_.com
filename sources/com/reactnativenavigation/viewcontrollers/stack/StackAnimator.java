package com.reactnativenavigation.viewcontrollers.stack;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.options.StackAnimationOptions;
import com.reactnativenavigation.viewcontrollers.common.BaseAnimator;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import com.reactnativenavigation.views.element.TransitionAnimatorCreator;
import com.reactnativenavigation.views.element.TransitionSetCreator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: StackAnimator.kt */
public class StackAnimator extends BaseAnimator {
    private final Map<ViewController<?>, AnimatorSet> runningPopAnimations;
    private final Map<ViewController<?>, AnimatorSet> runningPushAnimations;
    private final Map<ViewController<?>, AnimatorSet> runningSetRootAnimations;
    /* access modifiers changed from: private */
    public final TransitionAnimatorCreator transitionAnimatorCreator;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public StackAnimator(Context context) {
        this(context, (TransitionAnimatorCreator) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void getRunningPopAnimations$annotations() {
    }

    public static /* synthetic */ void getRunningPushAnimations$annotations() {
    }

    public static /* synthetic */ void getRunningSetRootAnimations$annotations() {
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StackAnimator(Context context, TransitionAnimatorCreator transitionAnimatorCreator2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new TransitionAnimatorCreator((TransitionSetCreator) null, 1, (DefaultConstructorMarker) null) : transitionAnimatorCreator2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StackAnimator(Context context, TransitionAnimatorCreator transitionAnimatorCreator2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transitionAnimatorCreator2, "transitionAnimatorCreator");
        this.transitionAnimatorCreator = transitionAnimatorCreator2;
        this.runningPushAnimations = new HashMap();
        this.runningPopAnimations = new HashMap();
        this.runningSetRootAnimations = new HashMap();
    }

    public final Map<ViewController<?>, AnimatorSet> getRunningPushAnimations() {
        return this.runningPushAnimations;
    }

    public final Map<ViewController<?>, AnimatorSet> getRunningPopAnimations() {
        return this.runningPopAnimations;
    }

    public final Map<ViewController<?>, AnimatorSet> getRunningSetRootAnimations() {
        return this.runningSetRootAnimations;
    }

    public final void cancelPushAnimations() {
        for (Animator cancel : this.runningPushAnimations.values()) {
            cancel.cancel();
        }
    }

    public boolean isChildInTransition(ViewController<?> viewController) {
        return this.runningPushAnimations.containsKey(viewController) || this.runningPopAnimations.containsKey(viewController) || this.runningSetRootAnimations.containsKey(viewController);
    }

    public final void cancelAllAnimations() {
        this.runningPushAnimations.clear();
        this.runningPopAnimations.clear();
        this.runningSetRootAnimations.clear();
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setRoot(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r9, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r10, com.reactnativenavigation.options.Options r11, java.util.List<? extends android.animation.Animator> r12, java.lang.Runnable r13) {
        /*
            r8 = this;
            java.lang.String r0 = "appearing"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "disappearing"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "options"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "additionalAnimations"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "onAnimationEnd"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            android.animation.AnimatorSet r13 = r8.createSetRootAnimator(r9, r13)
            java.util.Map<com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>, android.animation.AnimatorSet> r0 = r8.runningSetRootAnimations
            r0.put(r9, r13)
            com.reactnativenavigation.options.AnimationsOptions r11 = r11.animations
            com.reactnativenavigation.options.StackAnimationOptions r11 = r11.setStackRoot
            com.reactnativenavigation.options.params.Bool r0 = r11.waitForRender
            boolean r0 = r0.isTrue()
            if (r0 == 0) goto L_0x0046
            android.view.ViewGroup r0 = r9.getView()
            r1 = 0
            r0.setAlpha(r1)
            com.reactnativenavigation.viewcontrollers.stack.StackAnimator$$ExternalSyntheticLambda0 r0 = new com.reactnativenavigation.viewcontrollers.stack.StackAnimator$$ExternalSyntheticLambda0
            r1 = r0
            r2 = r9
            r3 = r8
            r4 = r13
            r5 = r11
            r6 = r10
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r9.addOnAppearedListener(r0)
            goto L_0x004f
        L_0x0046:
            r1 = r8
            r2 = r13
            r3 = r11
            r4 = r9
            r5 = r10
            r6 = r12
            r1.animateSetRoot(r2, r3, r4, r5, r6)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.viewcontrollers.stack.StackAnimator.setRoot(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.options.Options, java.util.List, java.lang.Runnable):void");
    }

    /* access modifiers changed from: private */
    public static final void setRoot$lambda$0(ViewController viewController, StackAnimator stackAnimator, AnimatorSet animatorSet, StackAnimationOptions stackAnimationOptions, ViewController viewController2, List list) {
        Intrinsics.checkNotNullParameter(viewController, "$appearing");
        Intrinsics.checkNotNullParameter(stackAnimator, "this$0");
        Intrinsics.checkNotNullParameter(animatorSet, "$set");
        Intrinsics.checkNotNullParameter(stackAnimationOptions, "$setRoot");
        Intrinsics.checkNotNullParameter(viewController2, "$disappearing");
        Intrinsics.checkNotNullParameter(list, "$additionalAnimations");
        viewController.getView().setAlpha(1.0f);
        stackAnimator.animateSetRoot(animatorSet, stackAnimationOptions, viewController, viewController2, list);
    }

    public final void push(ViewController<?> viewController, ViewController<?> viewController2, Options options, List<? extends Animator> list, Runnable runnable) {
        Intrinsics.checkNotNullParameter(viewController, "appearing");
        Intrinsics.checkNotNullParameter(viewController2, "disappearing");
        Intrinsics.checkNotNullParameter(options, "resolvedOptions");
        Intrinsics.checkNotNullParameter(list, "additionalAnimations");
        Intrinsics.checkNotNullParameter(runnable, "onAnimationEnd");
        AnimatorSet createPushAnimator = createPushAnimator(viewController, runnable);
        this.runningPushAnimations.put(viewController, createPushAnimator);
        if (options.animations.push.getSharedElements().hasValue()) {
            pushWithElementTransition(viewController, viewController2, options, createPushAnimator);
        } else {
            pushWithoutElementTransitions(viewController, viewController2, options, createPushAnimator, list);
        }
    }

    public void pop(ViewController<?> viewController, ViewController<?> viewController2, Options options, List<? extends Animator> list, Runnable runnable) {
        Intrinsics.checkNotNullParameter(viewController, "appearing");
        Intrinsics.checkNotNullParameter(viewController2, "disappearing");
        Intrinsics.checkNotNullParameter(options, "disappearingOptions");
        Intrinsics.checkNotNullParameter(list, "additionalAnimations");
        Intrinsics.checkNotNullParameter(runnable, "onAnimationEnd");
        if (this.runningPushAnimations.containsKey(viewController2)) {
            AnimatorSet animatorSet = this.runningPushAnimations.get(viewController2);
            Intrinsics.checkNotNull(animatorSet);
            animatorSet.cancel();
            runnable.run();
            return;
        }
        animatePop(viewController, viewController2, options, list, runnable);
    }

    private final void animatePop(ViewController<?> viewController, ViewController<?> viewController2, Options options, List<? extends Animator> list, Runnable runnable) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), (CoroutineStart) null, new StackAnimator$animatePop$1(this, viewController2, runnable, options, viewController, list, (Continuation) null), 2, (Object) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: android.animation.AnimatorSet} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x009d A[LOOP:0: B:21:0x0097->B:23:0x009d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object popWithElementTransitions(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r9, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r10, com.reactnativenavigation.options.Options r11, android.animation.AnimatorSet r12, kotlin.coroutines.Continuation r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.reactnativenavigation.viewcontrollers.stack.StackAnimator$popWithElementTransitions$1
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.reactnativenavigation.viewcontrollers.stack.StackAnimator$popWithElementTransitions$1 r0 = (com.reactnativenavigation.viewcontrollers.stack.StackAnimator$popWithElementTransitions$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.reactnativenavigation.viewcontrollers.stack.StackAnimator$popWithElementTransitions$1 r0 = new com.reactnativenavigation.viewcontrollers.stack.StackAnimator$popWithElementTransitions$1
            r0.<init>(r8, r13)
        L_0x0018:
            r6 = r0
            java.lang.Object r13 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 != r7) goto L_0x0037
            java.lang.Object r9 = r6.L$2
            com.reactnativenavigation.options.StackAnimationOptions r9 = (com.reactnativenavigation.options.StackAnimationOptions) r9
            java.lang.Object r10 = r6.L$1
            r12 = r10
            android.animation.AnimatorSet r12 = (android.animation.AnimatorSet) r12
            java.lang.Object r10 = r6.L$0
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController r10 = (com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController) r10
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x006c
        L_0x0037:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003f:
            kotlin.ResultKt.throwOnFailure(r13)
            com.reactnativenavigation.options.AnimationsOptions r11 = r11.animations
            com.reactnativenavigation.options.StackAnimationOptions r2 = r11.pop
            com.reactnativenavigation.options.animations.ViewAnimationOptions r11 = r2.content
            com.reactnativenavigation.options.AnimationOptions r11 = r11.exit
            boolean r11 = r11.isFadeAnimation()
            if (r11 == 0) goto L_0x0052
            r11 = r2
            goto L_0x0054
        L_0x0052:
            com.reactnativenavigation.options.FadeAnimation r11 = com.reactnativenavigation.options.FadeAnimation.INSTANCE
        L_0x0054:
            com.reactnativenavigation.views.element.TransitionAnimatorCreator r1 = r8.transitionAnimatorCreator
            com.reactnativenavigation.options.animations.ViewAnimationOptions r13 = r11.content
            com.reactnativenavigation.options.AnimationOptions r3 = r13.exit
            r6.L$0 = r10
            r6.L$1 = r12
            r6.L$2 = r11
            r6.label = r7
            r4 = r10
            r5 = r9
            java.lang.Object r13 = r1.create(r2, r3, r4, r5, r6)
            if (r13 != r0) goto L_0x006b
            return r0
        L_0x006b:
            r9 = r11
        L_0x006c:
            android.animation.AnimatorSet r13 = (android.animation.AnimatorSet) r13
            r11 = 2
            android.animation.Animator[] r11 = new android.animation.Animator[r11]
            com.reactnativenavigation.options.animations.ViewAnimationOptions r9 = r9.content
            com.reactnativenavigation.options.AnimationOptions r9 = r9.exit
            android.view.ViewGroup r10 = r10.getView()
            java.lang.String r0 = "getView(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            android.animation.Animator r9 = r9.getAnimation(r10)
            r10 = 0
            r11[r10] = r9
            r11[r7] = r13
            r12.playTogether(r11)
            java.util.ArrayList r9 = r13.getListeners()
            java.lang.String r10 = "getListeners(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
            java.util.Iterator r9 = r9.iterator()
        L_0x0097:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x00a7
            java.lang.Object r10 = r9.next()
            android.animation.Animator$AnimatorListener r10 = (android.animation.Animator.AnimatorListener) r10
            r12.addListener(r10)
            goto L_0x0097
        L_0x00a7:
            r13.removeAllListeners()
            r12.start()
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.viewcontrollers.stack.StackAnimator.popWithElementTransitions(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.options.Options, android.animation.AnimatorSet, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* JADX WARNING: type inference failed for: r7v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void popWithoutElementTransitions(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r6, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r7, com.reactnativenavigation.options.Options r8, android.animation.AnimatorSet r9, java.util.List<? extends android.animation.Animator> r10) {
        /*
            r5 = this;
            com.reactnativenavigation.options.AnimationsOptions r8 = r8.animations
            com.reactnativenavigation.options.StackAnimationOptions r8 = r8.pop
            r0 = 1
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            com.reactnativenavigation.options.animations.ViewAnimationOptions r1 = r8.content
            com.reactnativenavigation.options.AnimationOptions r1 = r1.exit
            android.view.ViewGroup r2 = r7.getView()
            java.lang.String r3 = "getView(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.view.ViewGroup r7 = r7.getView()
            android.animation.AnimatorSet r7 = r5.getDefaultPopAnimation(r7)
            java.lang.String r4 = "getDefaultPopAnimation(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            android.animation.Animator r7 = r1.getAnimation(r2, r7)
            r1 = 0
            r0[r1] = r7
            java.util.List r7 = kotlin.collections.CollectionsKt__CollectionsKt.mutableListOf(r0)
            r7.addAll(r10)
            com.reactnativenavigation.options.animations.ViewAnimationOptions r10 = r8.content
            com.reactnativenavigation.options.AnimationOptions r10 = r10.enter
            boolean r10 = r10.hasValue()
            if (r10 == 0) goto L_0x004b
            com.reactnativenavigation.options.animations.ViewAnimationOptions r8 = r8.content
            com.reactnativenavigation.options.AnimationOptions r8 = r8.enter
            android.view.ViewGroup r6 = r6.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            android.animation.Animator r6 = r8.getAnimation(r6)
            r7.add(r6)
        L_0x004b:
            java.util.List r6 = kotlin.collections.CollectionsKt___CollectionsKt.toList(r7)
            r9.playTogether(r6)
            r9.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.viewcontrollers.stack.StackAnimator.popWithoutElementTransitions(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.options.Options, android.animation.AnimatorSet, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public final AnimatorSet createPopAnimator(ViewController<?> viewController, Runnable runnable) {
        AnimatorSet createAnimatorSet = createAnimatorSet();
        this.runningPopAnimations.put(viewController, createAnimatorSet);
        createAnimatorSet.addListener(new StackAnimator$createPopAnimator$1(this, viewController, runnable));
        return createAnimatorSet;
    }

    private final AnimatorSet createPushAnimator(ViewController<?> viewController, Runnable runnable) {
        AnimatorSet createAnimatorSet = createAnimatorSet();
        createAnimatorSet.addListener(new StackAnimator$createPushAnimator$1(this, viewController, runnable));
        return createAnimatorSet;
    }

    private final AnimatorSet createSetRootAnimator(ViewController<?> viewController, Runnable runnable) {
        AnimatorSet createAnimatorSet = createAnimatorSet();
        createAnimatorSet.addListener(new StackAnimator$createSetRootAnimator$1(this, viewController, runnable));
        return createAnimatorSet;
    }

    private final Job pushWithElementTransition(ViewController<?> viewController, ViewController<?> viewController2, Options options, AnimatorSet animatorSet) {
        return BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), (CoroutineStart) null, new StackAnimator$pushWithElementTransition$1(viewController, options, this, viewController2, animatorSet, (Continuation) null), 2, (Object) null);
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void pushWithoutElementTransitions(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r9, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r10, com.reactnativenavigation.options.Options r11, android.animation.AnimatorSet r12, java.util.List<? extends android.animation.Animator> r13) {
        /*
            r8 = this;
            com.reactnativenavigation.options.AnimationsOptions r11 = r11.animations
            com.reactnativenavigation.options.StackAnimationOptions r11 = r11.push
            com.reactnativenavigation.options.params.Bool r0 = r11.waitForRender
            boolean r0 = r0.isTrue()
            if (r0 == 0) goto L_0x0024
            android.view.ViewGroup r0 = r9.getView()
            r1 = 0
            r0.setAlpha(r1)
            com.reactnativenavigation.viewcontrollers.stack.StackAnimator$$ExternalSyntheticLambda1 r7 = new com.reactnativenavigation.viewcontrollers.stack.StackAnimator$$ExternalSyntheticLambda1
            r0 = r7
            r1 = r9
            r2 = r8
            r3 = r12
            r4 = r11
            r5 = r10
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.addOnAppearedListener(r7)
            goto L_0x002d
        L_0x0024:
            r0 = r8
            r1 = r12
            r2 = r11
            r3 = r9
            r4 = r10
            r5 = r13
            r0.animatePushWithoutElementTransitions(r1, r2, r3, r4, r5)
        L_0x002d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.viewcontrollers.stack.StackAnimator.pushWithoutElementTransitions(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.options.Options, android.animation.AnimatorSet, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public static final void pushWithoutElementTransitions$lambda$2(ViewController viewController, StackAnimator stackAnimator, AnimatorSet animatorSet, StackAnimationOptions stackAnimationOptions, ViewController viewController2, List list) {
        Intrinsics.checkNotNullParameter(viewController, "$appearing");
        Intrinsics.checkNotNullParameter(stackAnimator, "this$0");
        Intrinsics.checkNotNullParameter(animatorSet, "$set");
        Intrinsics.checkNotNullParameter(stackAnimationOptions, "$push");
        Intrinsics.checkNotNullParameter(viewController2, "$disappearing");
        Intrinsics.checkNotNullParameter(list, "$additionalAnimations");
        viewController.getView().setAlpha(1.0f);
        stackAnimator.animatePushWithoutElementTransitions(animatorSet, stackAnimationOptions, viewController, viewController2, list);
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* JADX WARNING: type inference failed for: r9v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void animatePushWithoutElementTransitions(android.animation.AnimatorSet r6, com.reactnativenavigation.options.StackAnimationOptions r7, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r8, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r9, java.util.List<? extends android.animation.Animator> r10) {
        /*
            r5 = this;
            r0 = 1
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            com.reactnativenavigation.options.animations.ViewAnimationOptions r1 = r7.content
            com.reactnativenavigation.options.AnimationOptions r1 = r1.enter
            android.view.ViewGroup r2 = r8.getView()
            java.lang.String r3 = "getView(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.view.ViewGroup r8 = r8.getView()
            android.animation.AnimatorSet r8 = r5.getDefaultPushAnimation(r8)
            java.lang.String r4 = "getDefaultPushAnimation(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)
            android.animation.Animator r8 = r1.getAnimation(r2, r8)
            r1 = 0
            r0[r1] = r8
            java.util.List r8 = kotlin.collections.CollectionsKt__CollectionsKt.mutableListOf(r0)
            r8.addAll(r10)
            com.reactnativenavigation.options.animations.ViewAnimationOptions r10 = r7.content
            com.reactnativenavigation.options.AnimationOptions r10 = r10.exit
            boolean r10 = r10.hasValue()
            if (r10 == 0) goto L_0x0047
            com.reactnativenavigation.options.animations.ViewAnimationOptions r7 = r7.content
            com.reactnativenavigation.options.AnimationOptions r7 = r7.exit
            android.view.ViewGroup r10 = r9.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r3)
            android.animation.Animator r7 = r7.getAnimation(r10)
            r8.add(r7)
        L_0x0047:
            java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.toList(r8)
            r6.playTogether(r7)
            com.reactnativenavigation.viewcontrollers.stack.StackAnimator$animatePushWithoutElementTransitions$$inlined$doOnEnd$1 r7 = new com.reactnativenavigation.viewcontrollers.stack.StackAnimator$animatePushWithoutElementTransitions$$inlined$doOnEnd$1
            r7.<init>(r9)
            r6.addListener(r7)
            r6.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.viewcontrollers.stack.StackAnimator.animatePushWithoutElementTransitions(android.animation.AnimatorSet, com.reactnativenavigation.options.StackAnimationOptions, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, java.util.List):void");
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* JADX WARNING: type inference failed for: r9v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void animateSetRoot(android.animation.AnimatorSet r6, com.reactnativenavigation.options.StackAnimationOptions r7, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r8, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r9, java.util.List<? extends android.animation.Animator> r10) {
        /*
            r5 = this;
            r0 = 1
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            com.reactnativenavigation.options.animations.ViewAnimationOptions r1 = r7.content
            com.reactnativenavigation.options.AnimationOptions r1 = r1.enter
            android.view.ViewGroup r2 = r8.getView()
            java.lang.String r3 = "getView(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.view.ViewGroup r8 = r8.getView()
            android.animation.AnimatorSet r8 = r5.getDefaultSetStackRootAnimation(r8)
            java.lang.String r4 = "getDefaultSetStackRootAnimation(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)
            android.animation.Animator r8 = r1.getAnimation(r2, r8)
            r1 = 0
            r0[r1] = r8
            java.util.List r8 = kotlin.collections.CollectionsKt__CollectionsKt.mutableListOf(r0)
            r8.addAll(r10)
            com.reactnativenavigation.options.animations.ViewAnimationOptions r10 = r7.content
            com.reactnativenavigation.options.AnimationOptions r10 = r10.exit
            boolean r10 = r10.hasValue()
            if (r10 == 0) goto L_0x0047
            com.reactnativenavigation.options.animations.ViewAnimationOptions r7 = r7.content
            com.reactnativenavigation.options.AnimationOptions r7 = r7.exit
            android.view.ViewGroup r9 = r9.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r3)
            android.animation.Animator r7 = r7.getAnimation(r9)
            r8.add(r7)
        L_0x0047:
            java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.toList(r8)
            r6.playTogether(r7)
            r6.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.viewcontrollers.stack.StackAnimator.animateSetRoot(android.animation.AnimatorSet, com.reactnativenavigation.options.StackAnimationOptions, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, java.util.List):void");
    }

    /* access modifiers changed from: protected */
    public AnimatorSet createAnimatorSet() {
        return new AnimatorSet();
    }

    public final void endPushAnimation(ViewController<?> viewController) {
        Intrinsics.checkNotNullParameter(viewController, "view");
        if (this.runningPushAnimations.containsKey(viewController)) {
            AnimatorSet animatorSet = this.runningPushAnimations.get(viewController);
            Intrinsics.checkNotNull(animatorSet);
            animatorSet.end();
        }
    }
}
