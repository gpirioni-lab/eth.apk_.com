package io.invertase.firebase.common;

import com.facebook.react.bridge.WritableMap;
import io.invertase.firebase.interfaces.NativeEvent;

public class ReactNativeFirebaseEvent implements NativeEvent {
    private WritableMap eventBody;
    private String eventName;

    public ReactNativeFirebaseEvent(String str, WritableMap writableMap) {
        this.eventName = str;
        this.eventBody = writableMap;
    }

    public String getEventName() {
        return this.eventName;
    }

    public WritableMap getEventBody() {
        return this.eventBody;
    }
}
