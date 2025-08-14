package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.value.Keyframe;

public class PathKeyframe extends Keyframe {
    private Path path;
    private final Keyframe pointKeyFrame;

    public PathKeyframe(LottieComposition lottieComposition, Keyframe keyframe) {
        super(lottieComposition, keyframe.startValue, keyframe.endValue, keyframe.interpolator, keyframe.startFrame, keyframe.endFrame);
        this.pointKeyFrame = keyframe;
        createPath();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r4.startValue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void createPath() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.endValue
            if (r0 == 0) goto L_0x001b
            java.lang.Object r1 = r4.startValue
            if (r1 == 0) goto L_0x001b
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            r2 = r0
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            float r2 = r2.x
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            float r0 = r0.y
            boolean r0 = r1.equals(r2, r0)
            if (r0 == 0) goto L_0x001b
            r0 = 1
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            java.lang.Object r1 = r4.endValue
            if (r1 == 0) goto L_0x0034
            if (r0 != 0) goto L_0x0034
            java.lang.Object r0 = r4.startValue
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            com.airbnb.lottie.value.Keyframe r2 = r4.pointKeyFrame
            android.graphics.PointF r3 = r2.pathCp1
            android.graphics.PointF r2 = r2.pathCp2
            android.graphics.Path r0 = com.airbnb.lottie.utils.Utils.createPath(r0, r1, r3, r2)
            r4.path = r0
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.keyframe.PathKeyframe.createPath():void");
    }

    /* access modifiers changed from: package-private */
    public Path getPath() {
        return this.path;
    }
}
