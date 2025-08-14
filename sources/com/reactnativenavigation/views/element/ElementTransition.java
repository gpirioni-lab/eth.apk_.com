package com.reactnativenavigation.views.element;

import android.animation.Animator;
import android.view.View;
import com.reactnativenavigation.options.ElementTransitionOptions;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ElementTransition.kt */
public final class ElementTransition extends Transition {
    private final ElementTransitionOptions transitionOptions;
    public View view;
    public ViewController<?> viewController;

    public ElementTransition(ElementTransitionOptions elementTransitionOptions) {
        Intrinsics.checkNotNullParameter(elementTransitionOptions, "transitionOptions");
        this.transitionOptions = elementTransitionOptions;
    }

    public final String getId() {
        return this.transitionOptions.getId();
    }

    public ViewController<?> getViewController() {
        ViewController<?> viewController2 = this.viewController;
        if (viewController2 != null) {
            return viewController2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewController");
        return null;
    }

    public void setViewController(ViewController<?> viewController2) {
        Intrinsics.checkNotNullParameter(viewController2, "<set-?>");
        this.viewController = viewController2;
    }

    public View getView() {
        View view2 = this.view;
        if (view2 != null) {
            return view2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    public void setView(View view2) {
        Intrinsics.checkNotNullParameter(view2, "<set-?>");
        this.view = view2;
    }

    public int getTopInset() {
        return getViewController().getTopInset();
    }

    public Animator createAnimators() {
        return this.transitionOptions.getAnimation(getView());
    }

    public final boolean isInvalid() {
        return !isValid();
    }

    public final boolean isValid() {
        return this.view != null;
    }
}
