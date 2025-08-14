package com.swmansion.gesturehandler.react.eventbuilders;

import com.facebook.react.bridge.WritableMap;
import com.swmansion.gesturehandler.core.GestureHandler;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GestureHandlerEventDataBuilder.kt */
public abstract class GestureHandlerEventDataBuilder {
    private final int handlerTag;
    private final int numberOfPointers;
    private final int state;

    public GestureHandlerEventDataBuilder(GestureHandler gestureHandler) {
        Intrinsics.checkNotNullParameter(gestureHandler, "handler");
        this.numberOfPointers = gestureHandler.getNumberOfPointers();
        this.handlerTag = gestureHandler.getTag();
        this.state = gestureHandler.getState();
    }

    public void buildEventData(WritableMap writableMap) {
        Intrinsics.checkNotNullParameter(writableMap, "eventData");
        writableMap.putInt("numberOfPointers", this.numberOfPointers);
        writableMap.putInt("handlerTag", this.handlerTag);
        writableMap.putInt("state", this.state);
    }
}
