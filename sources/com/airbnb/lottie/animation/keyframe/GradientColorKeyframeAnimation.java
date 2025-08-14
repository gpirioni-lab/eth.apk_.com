package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class GradientColorKeyframeAnimation extends KeyframeAnimation {
    private final GradientColor gradientColor;

    public GradientColorKeyframeAnimation(List list) {
        super(list);
        int i = 0;
        GradientColor gradientColor2 = (GradientColor) ((Keyframe) list.get(0)).startValue;
        i = gradientColor2 != null ? gradientColor2.getSize() : i;
        this.gradientColor = new GradientColor(new float[i], new int[i]);
    }

    /* access modifiers changed from: package-private */
    public GradientColor getValue(Keyframe keyframe, float f) {
        this.gradientColor.lerp((GradientColor) keyframe.startValue, (GradientColor) keyframe.endValue, f);
        return this.gradientColor;
    }
}
