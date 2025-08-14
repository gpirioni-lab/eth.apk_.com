package com.reactnativenavigation.options;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.reactnativenavigation.options.params.FloatParam;
import com.reactnativenavigation.options.params.NullFloatParam;
import com.reactnativenavigation.options.params.NullNumber;
import com.reactnativenavigation.options.params.Number;
import com.reactnativenavigation.options.parsers.FloatParser;
import com.reactnativenavigation.options.parsers.InterpolationParser;
import com.reactnativenavigation.options.parsers.NumberParser;
import com.reactnativenavigation.utils.UiUtils;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ValueAnimationOptions.kt */
public final class ValueAnimationOptions {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public Property<View, Float> animProp;
    /* access modifiers changed from: private */
    public Integer animPropType;
    /* access modifiers changed from: private */
    public Function1 animationValueAccessor;
    private Number duration;
    /* access modifiers changed from: private */
    public FloatParam from = new NullFloatParam();
    private FloatParam fromDelta;
    /* access modifiers changed from: private */
    public TimeInterpolator interpolator;
    /* access modifiers changed from: private */
    public Number startDelay;
    /* access modifiers changed from: private */
    public FloatParam to;
    private FloatParam toDelta;

    public ValueAnimationOptions() {
        Float valueOf = Float.valueOf(0.0f);
        this.fromDelta = new FloatParam(valueOf);
        this.to = new NullFloatParam();
        this.toDelta = new FloatParam(valueOf);
        this.duration = new NullNumber();
        this.startDelay = new NullNumber();
        this.interpolator = new LinearInterpolator();
    }

    public final FloatParam getFrom() {
        return this.from;
    }

    public final FloatParam getTo() {
        return this.to;
    }

    public final Number getDuration() {
        return this.duration;
    }

    public final void setDuration(Number number) {
        Intrinsics.checkNotNullParameter(number, "<set-?>");
        this.duration = number;
    }

    public final void setFromDelta(float f) {
        this.fromDelta = new FloatParam(Float.valueOf(f));
    }

    public final void setToDelta(float f) {
        this.toDelta = new FloatParam(Float.valueOf(f));
    }

    public final Animator getAnimation(View view) {
        Float f;
        Float f2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.from.hasValue() || this.to.hasValue()) {
            Float f3 = (Float) this.fromDelta.get();
            Float f4 = (Float) this.toDelta.get();
            Integer num = this.animPropType;
            if (num != null && num.intValue() == 1) {
                float floatValue = f3.floatValue();
                Context context = view.getContext();
                FloatParam floatParam = this.from;
                Function1 function1 = this.animationValueAccessor;
                Intrinsics.checkNotNull(function1);
                Object obj = floatParam.get(function1.invoke(view));
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                f2 = Float.valueOf(floatValue + UiUtils.dpToPx(context, ((Number) obj).floatValue()));
                float floatValue2 = f4.floatValue();
                Context context2 = view.getContext();
                FloatParam floatParam2 = this.to;
                Function1 function12 = this.animationValueAccessor;
                Intrinsics.checkNotNull(function12);
                Object obj2 = floatParam2.get(function12.invoke(view));
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                f = Float.valueOf(floatValue2 + UiUtils.dpToPx(context2, ((Number) obj2).floatValue()));
            } else {
                float floatValue3 = f3.floatValue();
                FloatParam floatParam3 = this.from;
                Function1 function13 = this.animationValueAccessor;
                Intrinsics.checkNotNull(function13);
                Object obj3 = floatParam3.get(function13.invoke(view));
                Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                f2 = Float.valueOf(floatValue3 + ((Number) obj3).floatValue());
                float floatValue4 = f4.floatValue();
                FloatParam floatParam4 = this.to;
                Function1 function14 = this.animationValueAccessor;
                Intrinsics.checkNotNull(function14);
                Object obj4 = floatParam4.get(function14.invoke(view));
                Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                f = Float.valueOf(floatValue4 + ((Number) obj4).floatValue());
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.animProp, new float[]{f2.floatValue(), f.floatValue()});
            ofFloat.setInterpolator(this.interpolator);
            if (this.duration.hasValue()) {
                ofFloat.setDuration((long) ((Number) this.duration.get()).intValue());
            }
            if (this.startDelay.hasValue()) {
                ofFloat.setStartDelay((long) ((Number) this.startDelay.get()).intValue());
            }
            Intrinsics.checkNotNull(ofFloat);
            return ofFloat;
        }
        throw new IllegalArgumentException("Params 'from' and 'to' are mandatory".toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(ValueAnimationOptions.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.animProp, ((ValueAnimationOptions) obj).animProp);
    }

    public final boolean equals(Property<View, Float> property) {
        Intrinsics.checkNotNullParameter(property, "animationProperty");
        Property<View, Float> property2 = this.animProp;
        Intrinsics.checkNotNull(property2);
        return Intrinsics.areEqual(property2.getName(), property.getName());
    }

    public int hashCode() {
        Property<View, Float> property = this.animProp;
        if (property != null) {
            return property.hashCode();
        }
        return 0;
    }

    public final boolean isAlpha() {
        return Intrinsics.areEqual(this.animProp, View.ALPHA);
    }

    /* compiled from: ValueAnimationOptions.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ValueAnimationOptions parse(JSONObject jSONObject, Triple triple) {
            Intrinsics.checkNotNullParameter(triple, "property");
            ValueAnimationOptions valueAnimationOptions = new ValueAnimationOptions();
            valueAnimationOptions.animProp = (Property) triple.getFirst();
            valueAnimationOptions.animPropType = (Integer) triple.getSecond();
            valueAnimationOptions.animationValueAccessor = (Function1) triple.getThird();
            FloatParam parse = FloatParser.parse(jSONObject, "from");
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            valueAnimationOptions.from = parse;
            FloatParam parse2 = FloatParser.parse(jSONObject, "to");
            Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
            valueAnimationOptions.to = parse2;
            Number parse3 = NumberParser.parse(jSONObject, "duration");
            Intrinsics.checkNotNullExpressionValue(parse3, "parse(...)");
            valueAnimationOptions.setDuration(parse3);
            Number parse4 = NumberParser.parse(jSONObject, "startDelay");
            Intrinsics.checkNotNullExpressionValue(parse4, "parse(...)");
            valueAnimationOptions.startDelay = parse4;
            TimeInterpolator parse5 = InterpolationParser.parse(jSONObject);
            Intrinsics.checkNotNullExpressionValue(parse5, "parse(...)");
            valueAnimationOptions.interpolator = parse5;
            return valueAnimationOptions;
        }
    }
}
