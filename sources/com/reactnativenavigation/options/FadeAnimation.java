package com.reactnativenavigation.options;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* compiled from: FadeAnimation.kt */
public final class FadeAnimation extends StackAnimationOptions {
    public static final FadeAnimation INSTANCE;

    private FadeAnimation() {
        super((JSONObject) null, 1, (DefaultConstructorMarker) null);
    }

    static {
        FadeAnimation fadeAnimation = new FadeAnimation();
        INSTANCE = fadeAnimation;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from", 0);
        jSONObject.put("to", 1);
        jSONObject.put("duration", FadeAnimationKt.FADE_DURATION);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("alpha", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("from", 1);
        jSONObject3.put("to", 0);
        jSONObject3.put("duration", FadeAnimationKt.FADE_DURATION);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("alpha", jSONObject3);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("enter", jSONObject2);
        jSONObject5.put("exit", jSONObject4);
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("content", jSONObject5);
        fadeAnimation.mergeWith(new StackAnimationOptions(jSONObject6));
    }
}
