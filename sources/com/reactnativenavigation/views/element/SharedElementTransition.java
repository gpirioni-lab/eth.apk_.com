package com.reactnativenavigation.views.element;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import com.reactnativenavigation.views.element.animators.BackgroundColorAnimator;
import com.reactnativenavigation.views.element.animators.FastImageBorderRadiusAnimator;
import com.reactnativenavigation.views.element.animators.FastImageBoundsAnimator;
import com.reactnativenavigation.views.element.animators.FastImageMatrixAnimator;
import com.reactnativenavigation.views.element.animators.PropertyAnimatorCreator;
import com.reactnativenavigation.views.element.animators.ReactImageBoundsAnimator;
import com.reactnativenavigation.views.element.animators.ReactImageMatrixAnimator;
import com.reactnativenavigation.views.element.animators.ReactViewOutlineAnimator;
import com.reactnativenavigation.views.element.animators.ReactViewRotationAnimator;
import com.reactnativenavigation.views.element.animators.RotationAnimator;
import com.reactnativenavigation.views.element.animators.TextChangeAnimator;
import com.reactnativenavigation.views.element.animators.XAnimator;
import com.reactnativenavigation.views.element.animators.YAnimator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedElementTransition.kt */
public final class SharedElementTransition extends Transition {
    public View from;
    private final String fromId;
    private final SharedElementTransitionOptions options;
    public View to;
    private final String toId;
    private ViewController<?> viewController;

    public SharedElementTransition(ViewController<?> viewController2, SharedElementTransitionOptions sharedElementTransitionOptions) {
        Intrinsics.checkNotNullParameter(viewController2, "appearing");
        Intrinsics.checkNotNullParameter(sharedElementTransitionOptions, "options");
        this.options = sharedElementTransitionOptions;
        Object obj = sharedElementTransitionOptions.getFromId().get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.fromId = (String) obj;
        Object obj2 = sharedElementTransitionOptions.getToId().get();
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.toId = (String) obj2;
        this.viewController = viewController2;
    }

    public final String getFromId() {
        return this.fromId;
    }

    public final String getToId() {
        return this.toId;
    }

    public final View getFrom() {
        View view = this.from;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("from");
        return null;
    }

    public final void setFrom(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.from = view;
    }

    public final View getTo() {
        View view = this.to;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("to");
        return null;
    }

    public final void setTo(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.to = view;
    }

    public ViewController<?> getViewController() {
        return this.viewController;
    }

    public void setViewController(ViewController<?> viewController2) {
        Intrinsics.checkNotNullParameter(viewController2, "<set-?>");
        this.viewController = viewController2;
    }

    public View getView() {
        return getTo();
    }

    public int getTopInset() {
        return getViewController().getTopInset();
    }

    public final boolean isValid() {
        return (this.from == null || this.to == null) ? false : true;
    }

    public AnimatorSet createAnimators() {
        List<PropertyAnimatorCreator<?>> animators = animators();
        ArrayList<PropertyAnimatorCreator> arrayList = new ArrayList<>();
        for (T next : animators) {
            if (((PropertyAnimatorCreator) next).shouldAnimateProperty()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (PropertyAnimatorCreator create : arrayList) {
            Animator create2 = create.create(this.options);
            create2.setDuration(this.options.getDuration());
            create2.setStartDelay(this.options.getStartDelay());
            create2.setInterpolator(this.options.getInterpolator());
            arrayList2.add(create2);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList2);
        return animatorSet;
    }

    private final List<PropertyAnimatorCreator<?>> animators() {
        return CollectionsKt__CollectionsKt.listOf(new ReactImageMatrixAnimator(getFrom(), getTo()), new FastImageMatrixAnimator(getFrom(), getTo()), new ReactImageBoundsAnimator(getFrom(), getTo()), new FastImageBoundsAnimator(getFrom(), getTo()), new FastImageBorderRadiusAnimator(getFrom(), getTo()), new XAnimator(getFrom(), getTo()), new YAnimator(getFrom(), getTo()), new RotationAnimator(getFrom(), getTo()), new ReactViewRotationAnimator(getFrom(), getTo()), new BackgroundColorAnimator(getFrom(), getTo()), new ReactViewOutlineAnimator(getFrom(), getTo()), new TextChangeAnimator(getFrom(), getTo()));
    }
}
