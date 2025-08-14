package cl.json.social;

import android.content.ComponentName;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

public class WhatsAppBusinessShare extends SingleShareIntent {
    /* access modifiers changed from: protected */
    public String getDefaultWebLink() {
        return null;
    }

    /* access modifiers changed from: protected */
    public String getPackage() {
        return "com.whatsapp.w4b";
    }

    /* access modifiers changed from: protected */
    public String getPlayStoreLink() {
        return "market://details?id=com.whatsapp.w4b";
    }

    public WhatsAppBusinessShare(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public void open(ReadableMap readableMap) {
        super.open(readableMap);
        if (readableMap.hasKey("whatsAppNumber")) {
            try {
                getIntent().setComponent(new ComponentName("com.whatsapp.w4b", "com.whatsapp.Conversation"));
                openIntentChooser();
                Thread.sleep(10);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        getIntent().setComponent((ComponentName) null);
        openIntentChooser();
    }
}
