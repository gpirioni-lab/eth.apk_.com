package com.reactnativenavigation.options;

import android.animation.Animator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ElementTransitionOptions.kt */
public final class ElementTransitionOptions {
    private final AnimationOptions animation;

    public ElementTransitionOptions(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        this.animation = new AnimationOptions(jSONObject);
    }

    public final String getId() {
        Object obj = this.animation.id.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (String) obj;
    }

    public final Animator getAnimation(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.animation.getAnimation(view);
    }
}
