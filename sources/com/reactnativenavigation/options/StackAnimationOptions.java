package com.reactnativenavigation.options;

import com.reactnativenavigation.options.animations.ViewAnimationOptions;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.options.params.NullBool;
import com.reactnativenavigation.options.parsers.BoolParser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: StackAnimationOptions.kt */
public class StackAnimationOptions implements LayoutAnimation {
    public ViewAnimationOptions bottomTabs;
    public ViewAnimationOptions content;
    private ElementTransitions elementTransitions;
    public Bool enabled;
    private SharedElements sharedElements;
    public ViewAnimationOptions topBar;
    public Bool waitForRender;

    public StackAnimationOptions() {
        this((JSONObject) null, 1, (DefaultConstructorMarker) null);
    }

    public StackAnimationOptions(JSONObject jSONObject) {
        this.enabled = new NullBool();
        this.waitForRender = new NullBool();
        this.content = new ViewAnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
        this.bottomTabs = new ViewAnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
        this.topBar = new ViewAnimationOptions((JSONObject) null, 1, (DefaultConstructorMarker) null);
        this.sharedElements = new SharedElements();
        this.elementTransitions = new ElementTransitions();
        parse(jSONObject);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StackAnimationOptions(JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : jSONObject);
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

    public final void mergeWith(StackAnimationOptions stackAnimationOptions) {
        Intrinsics.checkNotNullParameter(stackAnimationOptions, "other");
        this.topBar.mergeWith(stackAnimationOptions.topBar);
        this.content.mergeWith(stackAnimationOptions.content);
        this.bottomTabs.mergeWith(stackAnimationOptions.bottomTabs);
        getSharedElements().mergeWith(stackAnimationOptions.getSharedElements());
        getElementTransitions().mergeWith(stackAnimationOptions.getElementTransitions());
        if (stackAnimationOptions.enabled.hasValue()) {
            this.enabled = stackAnimationOptions.enabled;
        }
        if (stackAnimationOptions.waitForRender.hasValue()) {
            this.waitForRender = stackAnimationOptions.waitForRender;
        }
    }

    public final void mergeWithDefault(StackAnimationOptions stackAnimationOptions) {
        Intrinsics.checkNotNullParameter(stackAnimationOptions, "defaultOptions");
        this.content.mergeWithDefault(stackAnimationOptions.content);
        this.bottomTabs.mergeWithDefault(stackAnimationOptions.bottomTabs);
        this.topBar.mergeWithDefault(stackAnimationOptions.topBar);
        getSharedElements().mergeWithDefault(stackAnimationOptions.getSharedElements());
        getElementTransitions().mergeWithDefault(stackAnimationOptions.getElementTransitions());
        if (!this.enabled.hasValue()) {
            this.enabled = stackAnimationOptions.enabled;
        }
        if (!this.waitForRender.hasValue()) {
            this.waitForRender = stackAnimationOptions.waitForRender;
        }
    }

    public final boolean hasEnterValue() {
        return this.topBar.enter.hasValue() || this.content.enter.hasValue() || this.bottomTabs.enter.hasValue() || this.waitForRender.hasValue();
    }

    public final boolean hasExitValue() {
        return this.topBar.exit.hasValue() || this.content.exit.hasValue() || this.bottomTabs.exit.hasValue() || this.waitForRender.hasValue();
    }

    private final void parse(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.content = new ViewAnimationOptions(jSONObject.optJSONObject("content"));
            this.bottomTabs = new ViewAnimationOptions(jSONObject.optJSONObject("bottomTabs"));
            this.topBar = new ViewAnimationOptions(jSONObject.optJSONObject("topBar"));
            Bool parseFirst = BoolParser.parseFirst(jSONObject, "enabled", "enable");
            Intrinsics.checkNotNullExpressionValue(parseFirst, "parseFirst(...)");
            this.enabled = parseFirst;
            Bool parse = BoolParser.parse(jSONObject, "waitForRender");
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            this.waitForRender = parse;
            setSharedElements(SharedElements.Companion.parse(jSONObject));
            setElementTransitions(ElementTransitions.Companion.parse(jSONObject));
        }
    }
}
