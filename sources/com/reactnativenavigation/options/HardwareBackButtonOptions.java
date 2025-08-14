package com.reactnativenavigation.options;

import com.reactnativenavigation.options.HwBackBottomTabsBehaviour;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.options.params.NullBool;
import com.reactnativenavigation.options.parsers.BoolParser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: HardwareBackButtonOptions.kt */
public class HardwareBackButtonOptions {
    private HwBackBottomTabsBehaviour bottomTabOnPress;
    public Bool dismissModalOnPress;
    public Bool popStackOnPress;

    public HardwareBackButtonOptions() {
        this((JSONObject) null, 1, (DefaultConstructorMarker) null);
    }

    public HardwareBackButtonOptions(JSONObject jSONObject) {
        this.dismissModalOnPress = new NullBool();
        this.popStackOnPress = new NullBool();
        this.bottomTabOnPress = HwBackBottomTabsBehaviour.Undefined.INSTANCE;
        parse(jSONObject);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HardwareBackButtonOptions(JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : jSONObject);
    }

    public final HwBackBottomTabsBehaviour getBottomTabOnPress() {
        return this.bottomTabOnPress;
    }

    public final void setBottomTabOnPress(HwBackBottomTabsBehaviour hwBackBottomTabsBehaviour) {
        Intrinsics.checkNotNullParameter(hwBackBottomTabsBehaviour, "<set-?>");
        this.bottomTabOnPress = hwBackBottomTabsBehaviour;
    }

    public final void mergeWith(HardwareBackButtonOptions hardwareBackButtonOptions) {
        Intrinsics.checkNotNullParameter(hardwareBackButtonOptions, "other");
        if (hardwareBackButtonOptions.dismissModalOnPress.hasValue()) {
            this.dismissModalOnPress = hardwareBackButtonOptions.dismissModalOnPress;
        }
        if (hardwareBackButtonOptions.popStackOnPress.hasValue()) {
            this.popStackOnPress = hardwareBackButtonOptions.popStackOnPress;
        }
        if (hardwareBackButtonOptions.bottomTabOnPress.hasValue()) {
            this.bottomTabOnPress = hardwareBackButtonOptions.bottomTabOnPress;
        }
    }

    public final void mergeWithDefault(HardwareBackButtonOptions hardwareBackButtonOptions) {
        Intrinsics.checkNotNullParameter(hardwareBackButtonOptions, "defaultOptions");
        if (!this.dismissModalOnPress.hasValue()) {
            this.dismissModalOnPress = hardwareBackButtonOptions.dismissModalOnPress;
        }
        if (!this.popStackOnPress.hasValue()) {
            this.popStackOnPress = hardwareBackButtonOptions.popStackOnPress;
        }
        if (!this.bottomTabOnPress.hasValue()) {
            this.bottomTabOnPress = hardwareBackButtonOptions.bottomTabOnPress;
        }
    }

    private final void parse(JSONObject jSONObject) {
        if (jSONObject != null) {
            Bool parse = BoolParser.parse(jSONObject, "dismissModalOnPress");
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            this.dismissModalOnPress = parse;
            Bool parse2 = BoolParser.parse(jSONObject, "popStackOnPress");
            Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
            this.popStackOnPress = parse2;
            this.bottomTabOnPress = HwBackBottomTabsBehaviour.Companion.fromString(jSONObject.optString("bottomTabsOnPress"));
        }
    }
}
