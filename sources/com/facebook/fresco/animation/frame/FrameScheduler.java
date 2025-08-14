package com.facebook.fresco.animation.frame;

public interface FrameScheduler {
    int getFrameNumberToRender(long j, long j2);

    long getTargetRenderTimeForNextFrameMs(long j);
}
