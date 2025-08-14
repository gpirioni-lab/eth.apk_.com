package com.reactnativenavigation.options;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.util.Property;
import android.view.View;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.options.params.NullBool;
import com.reactnativenavigation.options.params.NullText;
import com.reactnativenavigation.options.params.Text;
import com.reactnativenavigation.utils.CollectionUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AnimationOptions.kt */
public class AnimationOptions implements LayoutAnimation {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private ElementTransitions elementTransitions;
    public Bool enabled;
    public Text id;
    private SharedElements sharedElements;
    private HashSet<ValueAnimationOptions> valueOptions;
    public Bool waitForRender;

    public AnimationOptions() {
        this((JSONObject) null, 1, (DefaultConstructorMarker) null);
    }

    public AnimationOptions(JSONObject jSONObject) {
        this.id = new NullText();
        this.enabled = new NullBool();
        this.waitForRender = new NullBool();
        this.sharedElements = new SharedElements();
        this.elementTransitions = new ElementTransitions();
        this.valueOptions = new HashSet<>();
        parse(jSONObject);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AnimationOptions(JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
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

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0073, code lost:
        if (r1.equals("enable") == false) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007c, code lost:
        if (r1.equals("enabled") == false) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007f, code lost:
        r1 = com.reactnativenavigation.options.parsers.BoolParser.parse(r7, r1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "parse(...)");
        r6.enabled = r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void parse(org.json.JSONObject r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L_0x0003
            return
        L_0x0003:
            java.util.Iterator r0 = r7.keys()
        L_0x0007:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00a4
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x008a
            int r2 = r1.hashCode()
            java.lang.String r3 = "parse(...)"
            switch(r2) {
                case -1609594047: goto L_0x0076;
                case -1298848381: goto L_0x006d;
                case -585576158: goto L_0x005a;
                case -236533145: goto L_0x0047;
                case 3355: goto L_0x0034;
                case 1104912842: goto L_0x0020;
                default: goto L_0x001e;
            }
        L_0x001e:
            goto L_0x008a
        L_0x0020:
            java.lang.String r2 = "waitForRender"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x002a
            goto L_0x008a
        L_0x002a:
            com.reactnativenavigation.options.params.Bool r1 = com.reactnativenavigation.options.parsers.BoolParser.parse(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r6.waitForRender = r1
            goto L_0x0007
        L_0x0034:
            java.lang.String r2 = "id"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x003d
            goto L_0x008a
        L_0x003d:
            com.reactnativenavigation.options.params.Text r1 = com.reactnativenavigation.options.parsers.TextParser.parse(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r6.id = r1
            goto L_0x0007
        L_0x0047:
            java.lang.String r2 = "sharedElementTransitions"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0050
            goto L_0x008a
        L_0x0050:
            com.reactnativenavigation.options.SharedElements$Companion r1 = com.reactnativenavigation.options.SharedElements.Companion
            com.reactnativenavigation.options.SharedElements r1 = r1.parse(r7)
            r6.setSharedElements(r1)
            goto L_0x0007
        L_0x005a:
            java.lang.String r2 = "elementTransitions"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0063
            goto L_0x008a
        L_0x0063:
            com.reactnativenavigation.options.ElementTransitions$Companion r1 = com.reactnativenavigation.options.ElementTransitions.Companion
            com.reactnativenavigation.options.ElementTransitions r1 = r1.parse(r7)
            r6.setElementTransitions(r1)
            goto L_0x0007
        L_0x006d:
            java.lang.String r2 = "enable"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x007f
            goto L_0x008a
        L_0x0076:
            java.lang.String r2 = "enabled"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x007f
            goto L_0x008a
        L_0x007f:
            com.reactnativenavigation.options.params.Bool r1 = com.reactnativenavigation.options.parsers.BoolParser.parse(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r6.enabled = r1
            goto L_0x0007
        L_0x008a:
            java.util.HashSet<com.reactnativenavigation.options.ValueAnimationOptions> r2 = r6.valueOptions
            com.reactnativenavigation.options.ValueAnimationOptions$Companion r3 = com.reactnativenavigation.options.ValueAnimationOptions.Companion
            org.json.JSONObject r4 = r7.optJSONObject(r1)
            com.reactnativenavigation.options.AnimationOptions$Companion r5 = Companion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            kotlin.Triple r1 = r5.getAnimProp(r1)
            com.reactnativenavigation.options.ValueAnimationOptions r1 = r3.parse(r4, r1)
            r2.add(r1)
            goto L_0x0007
        L_0x00a4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.options.AnimationOptions.parse(org.json.JSONObject):void");
    }

    public final void mergeWith(AnimationOptions animationOptions) {
        Intrinsics.checkNotNullParameter(animationOptions, "other");
        if (animationOptions.id.hasValue()) {
            this.id = animationOptions.id;
        }
        if (animationOptions.enabled.hasValue()) {
            this.enabled = animationOptions.enabled;
        }
        if (animationOptions.waitForRender.hasValue()) {
            this.waitForRender = animationOptions.waitForRender;
        }
        if (!animationOptions.valueOptions.isEmpty()) {
            this.valueOptions = animationOptions.valueOptions;
        }
        if (animationOptions.getSharedElements().hasValue()) {
            setSharedElements(animationOptions.getSharedElements());
        }
        if (animationOptions.getElementTransitions().hasValue()) {
            setElementTransitions(animationOptions.getElementTransitions());
        }
    }

    public final void mergeWithDefault(AnimationOptions animationOptions) {
        Intrinsics.checkNotNullParameter(animationOptions, "defaultOptions");
        if (!this.id.hasValue()) {
            this.id = animationOptions.id;
        }
        if (!this.enabled.hasValue()) {
            this.enabled = animationOptions.enabled;
        }
        if (!this.waitForRender.hasValue()) {
            this.waitForRender = animationOptions.waitForRender;
        }
        if (this.valueOptions.isEmpty()) {
            this.valueOptions = animationOptions.valueOptions;
        }
        if (!getSharedElements().hasValue()) {
            setSharedElements(animationOptions.getSharedElements());
        }
        if (!getElementTransitions().hasValue()) {
            setElementTransitions(animationOptions.getElementTransitions());
        }
    }

    public final boolean hasValue() {
        if (this.id.hasValue() || this.enabled.hasValue() || this.waitForRender.hasValue() || getSharedElements().hasValue() || getElementTransitions().hasValue() || (!this.valueOptions.isEmpty())) {
            return true;
        }
        return false;
    }

    public final Animator getAnimation(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return getAnimation(view, new AnimatorSet());
    }

    public final Animator getAnimation(View view, Animator animator) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(animator, "defaultAnimation");
        if (!hasAnimation()) {
            return animator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        HashSet<ValueAnimationOptions> hashSet = this.valueOptions;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
        for (ValueAnimationOptions animation : hashSet) {
            arrayList.add(animation.getAnimation(view));
        }
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public final Bool shouldWaitForRender() {
        return new Bool(Boolean.valueOf(this.waitForRender.isTrue() | hasElementTransitions()));
    }

    public final boolean hasElementTransitions() {
        return getSharedElements().hasValue() | getElementTransitions().hasValue();
    }

    /* access modifiers changed from: private */
    public static final Integer _get_duration_$lambda$2(ValueAnimationOptions valueAnimationOptions, int i) {
        Intrinsics.checkNotNullParameter(valueAnimationOptions, "item");
        Object obj = valueAnimationOptions.getDuration().get(Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return Integer.valueOf(Math.max(((Number) obj).intValue(), i));
    }

    public final int getDuration() {
        Object reduce = CollectionUtils.reduce(this.valueOptions, 0, new AnimationOptions$$ExternalSyntheticLambda2());
        Intrinsics.checkNotNullExpressionValue(reduce, "reduce(...)");
        return ((Number) reduce).intValue();
    }

    public boolean hasAnimation() {
        return !this.valueOptions.isEmpty();
    }

    public final boolean isFadeAnimation() {
        T t;
        if (this.valueOptions.size() == 1) {
            Iterator<T> it = this.valueOptions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t = null;
                    break;
                }
                t = it.next();
                if (((ValueAnimationOptions) t).isAlpha()) {
                    break;
                }
            }
            if (t != null) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean setValueDy$lambda$3(Property property, ValueAnimationOptions valueAnimationOptions) {
        Intrinsics.checkNotNullParameter(valueAnimationOptions, "o");
        return valueAnimationOptions.equals((Object) property);
    }

    public final void setValueDy(Property<View, Float> property, float f, float f2) {
        CollectionUtils.first(this.valueOptions, new AnimationOptions$$ExternalSyntheticLambda0(property), new AnimationOptions$$ExternalSyntheticLambda1(f, f2));
    }

    /* access modifiers changed from: private */
    public static final void setValueDy$lambda$4(float f, float f2, ValueAnimationOptions valueAnimationOptions) {
        Intrinsics.checkNotNullParameter(valueAnimationOptions, "param");
        valueAnimationOptions.setFromDelta(f);
        valueAnimationOptions.setToDelta(f2);
    }

    /* compiled from: AnimationOptions.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Triple getAnimProp(String str) {
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        return new Triple(View.ROTATION_X, 0, AnimationOptions$Companion$getAnimProp$8.INSTANCE);
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        return new Triple(View.ROTATION_Y, 0, AnimationOptions$Companion$getAnimProp$9.INSTANCE);
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        return new Triple(View.TRANSLATION_X, 1, AnimationOptions$Companion$getAnimProp$3.INSTANCE);
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        return new Triple(View.TRANSLATION_Y, 1, AnimationOptions$Companion$getAnimProp$4.INSTANCE);
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        return new Triple(View.SCALE_X, 0, AnimationOptions$Companion$getAnimProp$6.INSTANCE);
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        return new Triple(View.SCALE_Y, 0, AnimationOptions$Companion$getAnimProp$7.INSTANCE);
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        return new Triple(View.ROTATION, 0, AnimationOptions$Companion$getAnimProp$10.INSTANCE);
                    }
                    break;
                case 120:
                    if (str.equals("x")) {
                        return new Triple(View.X, 1, AnimationOptions$Companion$getAnimProp$1.INSTANCE);
                    }
                    break;
                case 121:
                    if (str.equals("y")) {
                        return new Triple(View.Y, 1, AnimationOptions$Companion$getAnimProp$2.INSTANCE);
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        return new Triple(View.ALPHA, 0, AnimationOptions$Companion$getAnimProp$5.INSTANCE);
                    }
                    break;
            }
            throw new IllegalArgumentException("This animation is not supported: " + str);
        }
    }
}
