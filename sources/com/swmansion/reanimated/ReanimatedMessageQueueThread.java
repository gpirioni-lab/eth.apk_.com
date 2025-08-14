package com.swmansion.reanimated;

import com.facebook.proguard.annotations.DoNotStrip;

@DoNotStrip
public class ReanimatedMessageQueueThread extends ReanimatedMessageQueueThreadBase {
    public boolean runOnQueue(Runnable runnable) {
        return this.messageQueueThread.runOnQueue(runnable);
    }

    public boolean isIdle() {
        return this.messageQueueThread.isIdle();
    }
}
