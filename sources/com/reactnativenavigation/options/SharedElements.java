package com.reactnativenavigation.options;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SharedElements.kt */
public final class SharedElements {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private List<SharedElementTransitionOptions> transitions = new ArrayList();

    public static final SharedElements parse(JSONObject jSONObject) {
        return Companion.parse(jSONObject);
    }

    public final List<SharedElementTransitionOptions> get() {
        return this.transitions;
    }

    public final boolean hasValue() {
        return !this.transitions.isEmpty();
    }

    public final void mergeWith(SharedElements sharedElements) {
        Intrinsics.checkNotNullParameter(sharedElements, "other");
        if (sharedElements.hasValue()) {
            this.transitions = sharedElements.transitions;
        }
    }

    public final void mergeWithDefault(SharedElements sharedElements) {
        Intrinsics.checkNotNullParameter(sharedElements, "defaultOptions");
        if (!hasValue()) {
            this.transitions = sharedElements.transitions;
        }
    }

    /* access modifiers changed from: private */
    public final void add(SharedElementTransitionOptions sharedElementTransitionOptions) {
        this.transitions.add(sharedElementTransitionOptions);
    }

    /* compiled from: SharedElements.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SharedElements parse(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            SharedElements sharedElements = new SharedElements();
            JSONArray optJSONArray = jSONObject.optJSONArray("sharedElementTransitions");
            if (!(optJSONArray == null || optJSONArray.length() == 0)) {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    sharedElements.add(SharedElementTransitionOptions.Companion.parse(optJSONArray.getJSONObject(i)));
                }
            }
            return sharedElements;
        }
    }
}
