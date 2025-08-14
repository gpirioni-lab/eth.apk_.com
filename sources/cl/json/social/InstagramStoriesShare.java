package cl.json.social;

import android.app.Activity;
import android.content.Intent;
import cl.json.ShareFile;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.appstate.AppStateModule;
import com.reactnativecommunity.clipboard.ClipboardModule;

public class InstagramStoriesShare extends SingleShareIntent {
    /* access modifiers changed from: protected */
    public String getDefaultWebLink() {
        return null;
    }

    /* access modifiers changed from: protected */
    public String getPackage() {
        return "com.instagram.android";
    }

    /* access modifiers changed from: protected */
    public String getPlayStoreLink() {
        return "https://play.google.com/store/apps/details?id=com.instagram.android";
    }

    public InstagramStoriesShare(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        setIntent(new Intent("com.instagram.share.ADD_TO_STORY"));
    }

    public void open(ReadableMap readableMap) {
        super.open(readableMap);
        shareStory(readableMap);
        openIntentChooser(readableMap);
    }

    private void shareStory(ReadableMap readableMap) {
        String str;
        String str2;
        String str3;
        if (ShareIntent.hasValidKey("backgroundImage", readableMap) || ShareIntent.hasValidKey("backgroundVideo", readableMap) || ShareIntent.hasValidKey("stickerImage", readableMap)) {
            Activity currentActivity = this.reactContext.getCurrentActivity();
            if (currentActivity == null) {
                TargetChosenReceiver.callbackReject("Something went wrong");
                return;
            }
            this.intent.putExtra("source_application", readableMap.getString("appId"));
            this.intent.putExtra("bottom_background_color", "#906df4");
            this.intent.putExtra("top_background_color", "#837DF4");
            if (ShareIntent.hasValidKey("attributionURL", readableMap)) {
                this.intent.putExtra("content_url", readableMap.getString("attributionURL"));
            }
            if (ShareIntent.hasValidKey("backgroundTopColor", readableMap)) {
                this.intent.putExtra("top_background_color", readableMap.getString("backgroundTopColor"));
            }
            if (ShareIntent.hasValidKey("backgroundBottomColor", readableMap)) {
                this.intent.putExtra("bottom_background_color", readableMap.getString("backgroundBottomColor"));
            }
            Boolean bool = Boolean.FALSE;
            if (ShareIntent.hasValidKey("useInternalStorage", readableMap)) {
                bool = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
            }
            Boolean valueOf = Boolean.valueOf(ShareIntent.hasValidKey("backgroundImage", readableMap) || ShareIntent.hasValidKey("backgroundVideo", readableMap));
            if (valueOf.booleanValue()) {
                if (ShareIntent.hasValidKey("backgroundImage", readableMap)) {
                    str3 = readableMap.getString("backgroundImage");
                } else if (ShareIntent.hasValidKey("backgroundVideo", readableMap)) {
                    str2 = readableMap.getString("backgroundVideo");
                    str = "video/*";
                    ShareFile shareFile = new ShareFile(str2, str, AppStateModule.APP_STATE_BACKGROUND, bool, this.reactContext);
                    this.intent.setDataAndType(shareFile.getURI(), shareFile.getType());
                    this.intent.setFlags(1);
                } else {
                    str3 = "";
                }
                str = ClipboardModule.MIMETYPE_JPEG;
                str2 = str3;
                ShareFile shareFile2 = new ShareFile(str2, str, AppStateModule.APP_STATE_BACKGROUND, bool, this.reactContext);
                this.intent.setDataAndType(shareFile2.getURI(), shareFile2.getType());
                this.intent.setFlags(1);
            }
            if (ShareIntent.hasValidKey("stickerImage", readableMap)) {
                ShareFile shareFile3 = new ShareFile(readableMap.getString("stickerImage"), ClipboardModule.MIMETYPE_PNG, "sticker", bool, this.reactContext);
                if (!valueOf.booleanValue()) {
                    this.intent.setType("image/*");
                }
                this.intent.putExtra("interactive_asset_uri", shareFile3.getURI());
                currentActivity.grantUriPermission("com.instagram.android", shareFile3.getURI(), 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid background or sticker assets provided.");
    }
}
