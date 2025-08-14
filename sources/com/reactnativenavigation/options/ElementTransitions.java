package com.reactnativenavigation.options;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ElementTransitions.kt */
public final class ElementTransitions {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private ArrayList<ElementTransitionOptions> transitions = new ArrayList<>();

    public final ArrayList<ElementTransitionOptions> getTransitions() {
        return this.transitions;
    }

    public final void setTransitions(ArrayList<ElementTransitionOptions> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.transitions = arrayList;
    }

    /* compiled from: ElementTransitions.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ElementTransitions parse(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            ElementTransitions elementTransitions = new ElementTransitions();
            JSONArray optJSONArray = jSONObject.optJSONArray("elementTransitions");
            if (!(optJSONArray == null || optJSONArray.length() == 0)) {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    ArrayList<ElementTransitionOptions> transitions = elementTransitions.getTransitions();
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                    transitions.add(new ElementTransitionOptions(jSONObject2));
                }
            }
            return elementTransitions;
        }
    }

    public final void mergeWith(ElementTransitions elementTransitions) {
        Intrinsics.checkNotNullParameter(elementTransitions, "other");
        if (elementTransitions.hasValue()) {
            this.transitions = elementTransitions.transitions;
        }
    }

    public final void mergeWithDefault(ElementTransitions elementTransitions) {
        Intrinsics.checkNotNullParameter(elementTransitions, "defaultOptions");
        if (!hasValue()) {
            this.transitions = elementTransitions.transitions;
        }
    }

    public final boolean hasValue() {
        return !this.transitions.isEmpty();
    }
}
