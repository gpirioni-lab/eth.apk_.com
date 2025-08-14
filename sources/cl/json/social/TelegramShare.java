package cl.json.social;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

public class TelegramShare extends SingleShareIntent {
    /* access modifiers changed from: protected */
    public String getDefaultWebLink() {
        return null;
    }

    /* access modifiers changed from: protected */
    public String getPackage() {
        return "org.telegram.messenger";
    }

    /* access modifiers changed from: protected */
    public String getPlayStoreLink() {
        return "market://details?id=org.telegram.messenger";
    }

    public TelegramShare(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public void open(ReadableMap readableMap) {
        super.open(readableMap);
        openIntentChooser();
    }
}
