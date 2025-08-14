package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import org.bouncycastle.i18n.TextBundle;

public class ReactTextInputEvent extends Event {
    private String mPreviousText;
    private int mRangeEnd;
    private int mRangeStart;
    private String mText;

    public boolean canCoalesce() {
        return false;
    }

    public String getEventName() {
        return "topTextInput";
    }

    public ReactTextInputEvent(int i, int i2, String str, String str2, int i3, int i4) {
        super(i, i2);
        this.mText = str;
        this.mPreviousText = str2;
        this.mRangeStart = i3;
        this.mRangeEnd = i4;
    }

    /* access modifiers changed from: protected */
    public WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putDouble("start", (double) this.mRangeStart);
        createMap2.putDouble("end", (double) this.mRangeEnd);
        createMap.putString(TextBundle.TEXT_ENTRY, this.mText);
        createMap.putString("previousText", this.mPreviousText);
        createMap.putMap("range", createMap2);
        createMap.putInt("target", getViewTag());
        return createMap;
    }
}
