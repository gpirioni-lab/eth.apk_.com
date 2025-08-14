package com.reactnativenavigation.hierarchy.root;

import android.animation.AnimatorSet;
import kotlin.jvm.functions.Function0;

/* compiled from: RootAnimator.kt */
public class RootAnimator {
    /* JADX WARNING: type inference failed for: r5v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setRoot(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r5, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r6, com.reactnativenavigation.options.TransitionAnimationOptions r7, kotlin.jvm.functions.Function0 r8) {
        /*
            r4 = this;
            java.lang.String r0 = "appearing"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "setRoot"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "onAnimationEnd"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.view.ViewGroup r0 = r5.getView()
            r1 = 0
            r0.setVisibility(r1)
            boolean r0 = r7.hasValue()
            if (r0 == 0) goto L_0x008e
            com.reactnativenavigation.options.AnimationOptions r0 = r7.getEnter()
            boolean r0 = r0.hasAnimation()
            if (r0 != 0) goto L_0x0032
            com.reactnativenavigation.options.AnimationOptions r0 = r7.getExit()
            boolean r0 = r0.hasAnimation()
            if (r0 != 0) goto L_0x0032
            goto L_0x008e
        L_0x0032:
            android.animation.AnimatorSet r8 = r4.createAnimator(r8)
            com.reactnativenavigation.options.AnimationOptions r0 = r7.getEnter()
            boolean r0 = r0.hasAnimation()
            java.lang.String r2 = "getView(...)"
            r3 = 0
            if (r0 == 0) goto L_0x0053
            com.reactnativenavigation.options.AnimationOptions r0 = r7.getEnter()
            android.view.ViewGroup r5 = r5.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            android.animation.Animator r5 = r0.getAnimation(r5)
            goto L_0x0054
        L_0x0053:
            r5 = r3
        L_0x0054:
            if (r6 == 0) goto L_0x006f
            com.reactnativenavigation.options.AnimationOptions r0 = r7.getExit()
            boolean r0 = r0.hasAnimation()
            if (r0 == 0) goto L_0x006f
            com.reactnativenavigation.options.AnimationOptions r7 = r7.getExit()
            android.view.ViewGroup r6 = r6.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
            android.animation.Animator r3 = r7.getAnimation(r6)
        L_0x006f:
            if (r5 == 0) goto L_0x007f
            if (r3 == 0) goto L_0x007f
            r6 = 2
            android.animation.Animator[] r6 = new android.animation.Animator[r6]
            r6[r1] = r5
            r5 = 1
            r6[r5] = r3
            r8.playTogether(r6)
            goto L_0x008a
        L_0x007f:
            if (r5 == 0) goto L_0x0085
            r8.play(r5)
            goto L_0x008a
        L_0x0085:
            if (r3 == 0) goto L_0x008a
            r8.play(r3)
        L_0x008a:
            r8.start()
            return
        L_0x008e:
            r8.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.hierarchy.root.RootAnimator.setRoot(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.options.TransitionAnimationOptions, kotlin.jvm.functions.Function0):void");
    }

    private final AnimatorSet createAnimator(Function0 function0) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new RootAnimator$createAnimator$1(function0));
        return animatorSet;
    }
}
