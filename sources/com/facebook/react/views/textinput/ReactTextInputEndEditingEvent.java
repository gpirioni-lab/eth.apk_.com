package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import org.bouncycastle.i18n.TextBundle;

class ReactTextInputEndEditingEvent extends Event {
    private String mText;

    public boolean canCoalesce() {
        return false;
    }

    public String getEventName() {
        return "topEndEditing";
    }

    public ReactTextInputEndEditingEvent(int i, int i2, String str) {
        super(i, i2);
        this.mText = str;
    }

    /* access modifiers changed from: protected */
    public WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("target", getViewTag());
        createMap.putString(TextBundle.TEXT_ENTRY, this.mText);
        return createMap;
    }
}
