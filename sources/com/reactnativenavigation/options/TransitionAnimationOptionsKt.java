package com.reactnativenavigation.options;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* compiled from: TransitionAnimationOptions.kt */
public final class TransitionAnimationOptionsKt {
    public static final TransitionAnimationOptions parseTransitionAnimationOptions(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new TransitionAnimationOptions((AnimationOptions) null, (AnimationOptions) null, (SharedElements) null, (ElementTransitions) null, 15, (DefaultConstructorMarker) null);
        }
        TransitionAnimationOptions transitionAnimationOptions = new TransitionAnimationOptions(new AnimationOptions(jSONObject.optJSONObject("enter")), new AnimationOptions(jSONObject.optJSONObject("exit")), (SharedElements) null, (ElementTransitions) null, 12, (DefaultConstructorMarker) null);
        if (jSONObject.has("sharedElementTransitions")) {
            transitionAnimationOptions.setSharedElements(SharedElements.Companion.parse(jSONObject));
        }
        if (!jSONObject.has("elementTransitions")) {
            return transitionAnimationOptions;
        }
        transitionAnimationOptions.setElementTransitions(ElementTransitions.Companion.parse(jSONObject));
        return transitionAnimationOptions;
    }
}
