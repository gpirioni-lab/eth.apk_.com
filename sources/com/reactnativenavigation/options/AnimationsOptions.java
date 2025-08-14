package com.reactnativenavigation.options;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AnimationsOptions.kt */
public final class AnimationsOptions {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public TransitionAnimationOptions dismissModal = new TransitionAnimationOptions((AnimationOptions) null, (AnimationOptions) null, (SharedElements) null, (ElementTransitions) null, 15, (DefaultConstructorMarker) null);
    public StackAnimationOptions pop = new StackAnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
    public StackAnimationOptions push = new StackAnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
    public TransitionAnimationOptions setRoot = new TransitionAnimationOptions((AnimationOptions) null, (AnimationOptions) null, (SharedElements) null, (ElementTransitions) null, 15, (DefaultConstructorMarker) null);
    public StackAnimationOptions setStackRoot = new StackAnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
    public TransitionAnimationOptions showModal = new TransitionAnimationOptions((AnimationOptions) null, (AnimationOptions) null, (SharedElements) null, (ElementTransitions) null, 15, (DefaultConstructorMarker) null);

    public static final AnimationsOptions parse(JSONObject jSONObject) {
        return Companion.parse(jSONObject);
    }

    public AnimationsOptions() {
    }

    public final void mergeWith(AnimationsOptions animationsOptions) {
        Intrinsics.checkNotNullParameter(animationsOptions, "other");
        this.push.mergeWith(animationsOptions.push);
        this.pop.mergeWith(animationsOptions.pop);
        this.setRoot.mergeWith(animationsOptions.setRoot);
        this.setStackRoot.mergeWith(animationsOptions.setStackRoot);
        this.showModal.mergeWith(animationsOptions.showModal);
        this.dismissModal.mergeWith(animationsOptions.dismissModal);
    }

    public final void mergeWithDefault(AnimationsOptions animationsOptions) {
        Intrinsics.checkNotNullParameter(animationsOptions, "defaultOptions");
        this.push.mergeWithDefault(animationsOptions.push);
        this.pop.mergeWithDefault(animationsOptions.pop);
        this.setStackRoot.mergeWithDefault(animationsOptions.setStackRoot);
        this.setRoot.mergeWithDefault(animationsOptions.setRoot);
        this.showModal.mergeWithDefault(animationsOptions.showModal);
        this.dismissModal.mergeWithDefault(animationsOptions.dismissModal);
    }

    /* compiled from: AnimationsOptions.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AnimationsOptions parse(JSONObject jSONObject) {
            AnimationsOptions animationsOptions = new AnimationsOptions();
            if (jSONObject == null) {
                return animationsOptions;
            }
            animationsOptions.push = new StackAnimationOptions(jSONObject.optJSONObject("push"));
            animationsOptions.pop = new StackAnimationOptions(jSONObject.optJSONObject("pop"));
            animationsOptions.setStackRoot = new StackAnimationOptions(jSONObject.optJSONObject("setStackRoot"));
            JSONObject optJSONObject = jSONObject.optJSONObject("setRoot");
            if (optJSONObject != null) {
                animationsOptions.setRoot = TransitionAnimationOptionsKt.parseTransitionAnimationOptions(optJSONObject);
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("showModal");
            if (optJSONObject2 != null) {
                animationsOptions.showModal = TransitionAnimationOptionsKt.parseTransitionAnimationOptions(optJSONObject2);
            }
            JSONObject optJSONObject3 = jSONObject.optJSONObject("dismissModal");
            if (optJSONObject3 != null) {
                animationsOptions.dismissModal = TransitionAnimationOptionsKt.parseTransitionAnimationOptions(optJSONObject3);
            }
            return animationsOptions;
        }
    }
}
