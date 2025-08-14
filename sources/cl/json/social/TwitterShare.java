package cl.json.social;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

public class TwitterShare extends SingleShareIntent {
    /* access modifiers changed from: protected */
    public String getDefaultWebLink() {
        return "https://twitter.com/intent/tweet?text={message}&url={url}";
    }

    /* access modifiers changed from: protected */
    public String getPackage() {
        return "com.twitter.android";
    }

    /* access modifiers changed from: protected */
    public String getPlayStoreLink() {
        return null;
    }

    public TwitterShare(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public void open(ReadableMap readableMap) {
        super.open(readableMap);
        openIntentChooser();
    }
}
