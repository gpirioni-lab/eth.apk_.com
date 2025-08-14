package cl.json.social;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

public class ViberShare extends SingleShareIntent {
    /* access modifiers changed from: protected */
    public String getDefaultWebLink() {
        return null;
    }

    /* access modifiers changed from: protected */
    public String getPackage() {
        return "com.viber.voip";
    }

    /* access modifiers changed from: protected */
    public String getPlayStoreLink() {
        return "market://details?id=com.viber.voip";
    }

    public ViberShare(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public void open(ReadableMap readableMap) {
        super.open(readableMap);
        openIntentChooser();
    }
}
