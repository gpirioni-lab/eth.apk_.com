package com.reactnativenavigation.options.animations;

import com.reactnativenavigation.options.AnimationOptions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ViewAnimationOptions.kt */
public final class ViewAnimationOptions {
    public AnimationOptions enter;
    public AnimationOptions exit;

    public ViewAnimationOptions() {
        this((JSONObject) null, 1, (DefaultConstructorMarker) null);
    }

    public ViewAnimationOptions(JSONObject jSONObject) {
        this.enter = new AnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
        this.exit = new AnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
        if (jSONObject != null) {
            parse(jSONObject);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewAnimationOptions(JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : jSONObject);
    }

    public final void mergeWith(ViewAnimationOptions viewAnimationOptions) {
        Intrinsics.checkNotNullParameter(viewAnimationOptions, "other");
        this.enter.mergeWith(viewAnimationOptions.enter);
        this.exit.mergeWith(viewAnimationOptions.exit);
    }

    public final void mergeWithDefault(ViewAnimationOptions viewAnimationOptions) {
        Intrinsics.checkNotNullParameter(viewAnimationOptions, "defaultOptions");
        this.enter.mergeWithDefault(viewAnimationOptions.enter);
        this.exit.mergeWithDefault(viewAnimationOptions.exit);
    }

    private final void parse(JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject("enter");
            if (optJSONObject != null) {
                Intrinsics.checkNotNull(optJSONObject);
                this.enter = new AnimationOptions(optJSONObject);
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("exit");
            if (optJSONObject2 != null) {
                Intrinsics.checkNotNull(optJSONObject2);
                this.exit = new AnimationOptions(optJSONObject2);
            }
        }
    }
}
