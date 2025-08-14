package com.facebook.react.runtime;

import com.facebook.common.logging.FLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class BridgelessReactStateTracker {
    private final boolean mShouldTrackStates;
    private final List mStates = Collections.synchronizedList(new ArrayList());

    BridgelessReactStateTracker(boolean z) {
        this.mShouldTrackStates = z;
    }

    /* access modifiers changed from: package-private */
    public void enterState(String str) {
        FLog.w("BridgelessReact", str);
        if (this.mShouldTrackStates) {
            this.mStates.add(str);
        }
    }
}
