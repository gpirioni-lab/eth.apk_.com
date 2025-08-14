package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

public class TextKeyframeAnimation extends KeyframeAnimation {
    public TextKeyframeAnimation(List list) {
        super(list);
    }

    /* access modifiers changed from: package-private */
    public DocumentData getValue(Keyframe keyframe, float f) {
        return (DocumentData) keyframe.startValue;
    }
}
