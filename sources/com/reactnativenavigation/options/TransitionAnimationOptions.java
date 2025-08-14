package com.reactnativenavigation.options;

import com.reactnativenavigation.options.params.Bool;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TransitionAnimationOptions.kt */
public class TransitionAnimationOptions implements LayoutAnimation {
    private ElementTransitions elementTransitions;
    private final AnimationOptions enter;
    private final AnimationOptions exit;
    private SharedElements sharedElements;

    public TransitionAnimationOptions() {
        this((AnimationOptions) null, (AnimationOptions) null, (SharedElements) null, (ElementTransitions) null, 15, (DefaultConstructorMarker) null);
    }

    public TransitionAnimationOptions(AnimationOptions animationOptions, AnimationOptions animationOptions2, SharedElements sharedElements2, ElementTransitions elementTransitions2) {
        Intrinsics.checkNotNullParameter(animationOptions, "enter");
        Intrinsics.checkNotNullParameter(animationOptions2, "exit");
        Intrinsics.checkNotNullParameter(sharedElements2, "sharedElements");
        Intrinsics.checkNotNullParameter(elementTransitions2, "elementTransitions");
        this.enter = animationOptions;
        this.exit = animationOptions2;
        this.sharedElements = sharedElements2;
        this.elementTransitions = elementTransitions2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TransitionAnimationOptions(AnimationOptions animationOptions, AnimationOptions animationOptions2, SharedElements sharedElements2, ElementTransitions elementTransitions2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new AnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null) : animationOptions, (i & 2) != 0 ? new AnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null) : animationOptions2, (i & 4) != 0 ? new SharedElements() : sharedElements2, (i & 8) != 0 ? new ElementTransitions() : elementTransitions2);
    }

    public final AnimationOptions getEnter() {
        return this.enter;
    }

    public final AnimationOptions getExit() {
        return this.exit;
    }

    public SharedElements getSharedElements() {
        return this.sharedElements;
    }

    public void setSharedElements(SharedElements sharedElements2) {
        Intrinsics.checkNotNullParameter(sharedElements2, "<set-?>");
        this.sharedElements = sharedElements2;
    }

    public ElementTransitions getElementTransitions() {
        return this.elementTransitions;
    }

    public void setElementTransitions(ElementTransitions elementTransitions2) {
        Intrinsics.checkNotNullParameter(elementTransitions2, "<set-?>");
        this.elementTransitions = elementTransitions2;
    }

    public boolean hasValue() {
        return this.enter.hasValue() || this.exit.hasValue() || getSharedElements().hasValue() || getElementTransitions().hasValue();
    }

    public void mergeWith(TransitionAnimationOptions transitionAnimationOptions) {
        Intrinsics.checkNotNullParameter(transitionAnimationOptions, "other");
        this.enter.mergeWith(transitionAnimationOptions.enter);
        this.exit.mergeWith(transitionAnimationOptions.exit);
        getSharedElements().mergeWith(transitionAnimationOptions.getSharedElements());
        getElementTransitions().mergeWith(transitionAnimationOptions.getElementTransitions());
    }

    public void mergeWithDefault(TransitionAnimationOptions transitionAnimationOptions) {
        Intrinsics.checkNotNullParameter(transitionAnimationOptions, "other");
        if (!this.enter.hasValue()) {
            this.enter.mergeWithDefault(transitionAnimationOptions.enter);
        }
        if (!this.exit.hasValue()) {
            this.exit.mergeWithDefault(transitionAnimationOptions.exit);
        }
        if (!getSharedElements().hasValue()) {
            getSharedElements().mergeWithDefault(transitionAnimationOptions.getSharedElements());
        }
        if (!getElementTransitions().hasValue()) {
            getElementTransitions().mergeWithDefault(transitionAnimationOptions.getElementTransitions());
        }
    }

    public boolean hasElementTransitions() {
        return getSharedElements().hasValue() || getElementTransitions().hasValue();
    }

    public final void setWaitForRender(Bool bool) {
        Intrinsics.checkNotNullParameter(bool, "waitForRender");
        this.enter.waitForRender = bool;
        this.exit.waitForRender = bool;
    }

    public final void toggle(Bool bool) {
        Intrinsics.checkNotNullParameter(bool, "enabled");
        this.enter.enabled = bool;
        this.exit.enabled = bool;
    }
}
