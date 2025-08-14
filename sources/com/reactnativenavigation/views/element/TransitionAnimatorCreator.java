package com.reactnativenavigation.views.element;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.reactnativenavigation.R;
import com.reactnativenavigation.options.AnimationOptions;
import com.reactnativenavigation.utils.ViewExtensionsKt;
import com.reactnativenavigation.utils.ViewTags;
import com.reactnativenavigation.utils.ViewUtils;
import com.reactnativenavigation.viewcontrollers.parent.ParentController;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransitionAnimatorCreator.kt */
public class TransitionAnimatorCreator {
    private final TransitionSetCreator transitionSetCreator;

    public TransitionAnimatorCreator() {
        this((TransitionSetCreator) null, 1, (DefaultConstructorMarker) null);
    }

    public TransitionAnimatorCreator(TransitionSetCreator transitionSetCreator2) {
        Intrinsics.checkNotNullParameter(transitionSetCreator2, "transitionSetCreator");
        this.transitionSetCreator = transitionSetCreator2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TransitionAnimatorCreator(TransitionSetCreator transitionSetCreator2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TransitionSetCreator() : transitionSetCreator2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: com.reactnativenavigation.options.AnimationOptions} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object create(com.reactnativenavigation.options.LayoutAnimation r5, com.reactnativenavigation.options.AnimationOptions r6, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r7, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r8, kotlin.coroutines.Continuation r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.reactnativenavigation.views.element.TransitionAnimatorCreator$create$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.reactnativenavigation.views.element.TransitionAnimatorCreator$create$1 r0 = (com.reactnativenavigation.views.element.TransitionAnimatorCreator$create$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.reactnativenavigation.views.element.TransitionAnimatorCreator$create$1 r0 = new com.reactnativenavigation.views.element.TransitionAnimatorCreator$create$1
            r0.<init>(r4, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r5 = r0.L$1
            r6 = r5
            com.reactnativenavigation.options.AnimationOptions r6 = (com.reactnativenavigation.options.AnimationOptions) r6
            java.lang.Object r5 = r0.L$0
            com.reactnativenavigation.views.element.TransitionAnimatorCreator r5 = (com.reactnativenavigation.views.element.TransitionAnimatorCreator) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x004d
        L_0x0032:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003a:
            kotlin.ResultKt.throwOnFailure(r9)
            com.reactnativenavigation.views.element.TransitionSetCreator r9 = r4.transitionSetCreator
            r0.L$0 = r4
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r9 = r9.create(r5, r7, r8, r0)
            if (r9 != r1) goto L_0x004c
            return r1
        L_0x004c:
            r5 = r4
        L_0x004d:
            com.reactnativenavigation.views.element.TransitionSet r9 = (com.reactnativenavigation.views.element.TransitionSet) r9
            android.animation.AnimatorSet r5 = r5.createAnimator(r6, r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.views.element.TransitionAnimatorCreator.create(com.reactnativenavigation.options.LayoutAnimation, com.reactnativenavigation.options.AnimationOptions, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final AnimatorSet createAnimator(AnimationOptions animationOptions, TransitionSet transitionSet) {
        recordIndices(transitionSet);
        reparentViews(transitionSet);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(createSharedElementTransitionAnimators(transitionSet.getValidSharedElementTransitions()));
        arrayList.addAll(createElementTransitionAnimators(transitionSet.getValidElementTransitions()));
        setAnimatorsDuration(arrayList, animationOptions);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new TransitionAnimatorCreator$createAnimator$lambda$4$$inlined$doOnStart$1(transitionSet));
        animatorSet.addListener(new TransitionAnimatorCreator$createAnimator$lambda$4$$inlined$doOnEnd$1(this, transitionSet));
        animatorSet.addListener(new TransitionAnimatorCreator$createAnimator$lambda$4$$inlined$doOnCancel$1(this, transitionSet));
        return animatorSet;
    }

    private final void recordIndices(TransitionSet transitionSet) {
        transitionSet.forEach(TransitionAnimatorCreator$recordIndices$1.INSTANCE);
    }

    private final void setAnimatorsDuration(Collection<? extends Animator> collection, AnimationOptions animationOptions) {
        for (Animator animator : collection) {
            if (animator instanceof AnimatorSet) {
                ArrayList<Animator> childAnimations = ((AnimatorSet) animator).getChildAnimations();
                Intrinsics.checkNotNullExpressionValue(childAnimations, "getChildAnimations(...)");
                setAnimatorsDuration(childAnimations, animationOptions);
            } else if (((int) animator.getDuration()) <= 0) {
                animator.setDuration((long) animationOptions.getDuration());
            }
        }
    }

    private final void reparentViews(TransitionSet transitionSet) {
        for (Transition reparent : CollectionsKt___CollectionsKt.sortedWith(transitionSet.getTransitions(), new TransitionAnimatorCreator$reparentViews$$inlined$sortedBy$1(this))) {
            reparent(reparent);
        }
        for (SharedElementTransition view : transitionSet.getValidSharedElementTransitions()) {
            view.getView().setVisibility(4);
        }
    }

    private final List<AnimatorSet> createSharedElementTransitionAnimators(List<SharedElementTransition> list) {
        ArrayList arrayList = new ArrayList();
        for (SharedElementTransition createSharedElementAnimator : list) {
            arrayList.add(createSharedElementAnimator(createSharedElementAnimator));
        }
        return arrayList;
    }

    private final AnimatorSet createSharedElementAnimator(SharedElementTransition sharedElementTransition) {
        AnimatorSet createAnimators = sharedElementTransition.createAnimators();
        createAnimators.addListener(new TransitionAnimatorCreator$createSharedElementAnimator$1$1(sharedElementTransition));
        return createAnimators;
    }

    private final List<Animator> createElementTransitionAnimators(List<ElementTransition> list) {
        ArrayList arrayList = new ArrayList();
        for (ElementTransition createAnimators : list) {
            arrayList.add(createAnimators.createAnimators());
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final void restoreViewsToOriginalState(TransitionSet transitionSet) {
        ArrayList<Transition> arrayList = new ArrayList<>();
        arrayList.addAll(transitionSet.getValidSharedElementTransitions());
        arrayList.addAll(transitionSet.getValidElementTransitions());
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new TransitionAnimatorCreator$restoreViewsToOriginalState$lambda$12$$inlined$sortBy$1(this));
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new TransitionAnimatorCreator$restoreViewsToOriginalState$lambda$12$$inlined$sortBy$2());
        }
        for (Transition transition : arrayList) {
            removeFromOverlay(transition.getViewController(), transition.getView());
            returnToOriginalParent(transition.getView());
        }
        for (SharedElementTransition from : transitionSet.getValidSharedElementTransitions()) {
            from.getFrom().setAlpha(1.0f);
        }
    }

    private final void reparent(Transition transition) {
        Point locationOnScreen = ViewUtils.getLocationOnScreen(transition.getView());
        ViewParent parent = transition.getView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        transition.getView().setTag(R.id.original_parent, viewGroup);
        transition.getView().setTag(R.id.original_layout_params, transition.getView().getLayoutParams());
        transition.getView().setTag(R.id.original_top, Integer.valueOf(transition.getView().getTop()));
        transition.getView().setTag(R.id.original_bottom, Integer.valueOf(transition.getView().getBottom()));
        transition.getView().setTag(R.id.original_right, Integer.valueOf(transition.getView().getRight()));
        transition.getView().setTag(R.id.original_left, Integer.valueOf(transition.getView().getLeft()));
        transition.getView().setTag(R.id.original_pivot_x, Float.valueOf(transition.getView().getPivotX()));
        transition.getView().setTag(R.id.original_pivot_y, Float.valueOf(transition.getView().getPivotY()));
        transition.getView().setTag(R.id.original_z_index, Integer.valueOf(getZIndex(transition.getView())));
        viewGroup.removeView(transition.getView());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(transition.getView().getLayoutParams());
        layoutParams.topMargin = locationOnScreen.y;
        layoutParams.leftMargin = locationOnScreen.x;
        layoutParams.gravity = 0;
        layoutParams.width = transition.getView().getWidth();
        layoutParams.height = transition.getView().getHeight();
        addToOverlay(transition.getViewController(), transition.getView(), layoutParams);
    }

    private final void returnToOriginalParent(View view) {
        ViewExtensionsKt.removeFromParent(view);
        Object obj = ViewTags.get(view, R.id.original_top);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        view.setTop(((Number) obj).intValue());
        Object obj2 = ViewTags.get(view, R.id.original_bottom);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        view.setBottom(((Number) obj2).intValue());
        Object obj3 = ViewTags.get(view, R.id.original_right);
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        view.setRight(((Number) obj3).intValue());
        Object obj4 = ViewTags.get(view, R.id.original_left);
        Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
        view.setLeft(((Number) obj4).intValue());
        Object obj5 = ViewTags.get(view, R.id.original_pivot_x);
        Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
        view.setPivotX(((Number) obj5).floatValue());
        Object obj6 = ViewTags.get(view, R.id.original_pivot_y);
        Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
        view.setPivotY(((Number) obj6).floatValue());
        Object obj7 = ViewTags.get(view, R.id.original_parent);
        Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
        Object obj8 = ViewTags.get(view, R.id.original_layout_params);
        Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
        Object obj9 = ViewTags.get(view, R.id.original_index_in_parent);
        Intrinsics.checkNotNullExpressionValue(obj9, "get(...)");
        ((ViewGroup) obj7).addView(view, ((Number) obj9).intValue(), (ViewGroup.LayoutParams) obj8);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Integer} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getZIndex(android.view.View r2) {
        /*
            r1 = this;
            java.lang.Integer r0 = com.facebook.react.uimanager.ViewGroupManager.getViewZIndex(r2)
            if (r0 != 0) goto L_0x0016
            int r0 = com.reactnativenavigation.R.id.original_z_index
            java.lang.Object r2 = com.reactnativenavigation.utils.ViewTags.get(r2, r0)
            r0 = r2
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L_0x0016
            r2 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L_0x0016:
            int r2 = r0.intValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.views.element.TransitionAnimatorCreator.getZIndex(android.view.View):int");
    }

    private final void addToOverlay(ViewController<?> viewController, View view, FrameLayout.LayoutParams layoutParams) {
        ParentController parentController = viewController.getParentController();
        if (parentController != null) {
            viewController = parentController;
        }
        viewController.addOverlay(view, layoutParams);
    }

    private final void removeFromOverlay(ViewController<?> viewController, View view) {
        ParentController parentController = viewController.getParentController();
        if (parentController != null) {
            viewController = parentController;
        }
        viewController.removeOverlay(view);
    }
}
