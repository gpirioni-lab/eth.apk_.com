package com.facebook.react.views.modal;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.reactnativenavigation.react.modal.RequestCloseModalEvent;

class RequestCloseEvent extends Event {
    public String getEventName() {
        return RequestCloseModalEvent.EVENT_NAME;
    }

    protected RequestCloseEvent(int i, int i2) {
        super(i, i2);
    }

    /* access modifiers changed from: protected */
    public WritableMap getEventData() {
        return Arguments.createMap();
    }
}
