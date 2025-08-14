package cl.json.social;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

public class GooglePlusShare extends SingleShareIntent {
    /* access modifiers changed from: protected */
    public String getDefaultWebLink() {
        return "https://plus.google.com/share?url={url}";
    }

    /* access modifiers changed from: protected */
    public String getPackage() {
        return "com.google.android.apps.plus";
    }

    /* access modifiers changed from: protected */
    public String getPlayStoreLink() {
        return "market://details?id=com.google.android.apps.plus";
    }

    public GooglePlusShare(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public void open(ReadableMap readableMap) {
        super.open(readableMap);
        openIntentChooser();
    }
}
