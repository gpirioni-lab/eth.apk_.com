package cl.json.social;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

public class LinkedinShare extends SingleShareIntent {
    /* access modifiers changed from: protected */
    public String getDefaultWebLink() {
        return null;
    }

    /* access modifiers changed from: protected */
    public String getPackage() {
        return "com.linkedin.android";
    }

    /* access modifiers changed from: protected */
    public String getPlayStoreLink() {
        return "market://details?id=com.linkedin.android";
    }

    public LinkedinShare(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public void open(ReadableMap readableMap) {
        super.open(readableMap);
        openIntentChooser();
    }
}
