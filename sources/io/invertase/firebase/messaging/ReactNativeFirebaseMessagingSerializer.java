package io.invertase.firebase.messaging;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.RemoteMessage;
import im.status.ethereum.BuildConfig;
import io.invertase.firebase.common.ReactNativeFirebaseEvent;
import io.invertase.firebase.common.SharedUtils;
import java.util.Map;
import org.bouncycastle.i18n.MessageBundle;

public abstract class ReactNativeFirebaseMessagingSerializer {
    public static ReactNativeFirebaseEvent messagesDeletedToEvent() {
        return new ReactNativeFirebaseEvent("messaging_message_deleted", Arguments.createMap());
    }

    public static ReactNativeFirebaseEvent messageSentToEvent(String str) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("messageId", str);
        return new ReactNativeFirebaseEvent("messaging_message_sent", createMap);
    }

    public static ReactNativeFirebaseEvent messageSendErrorToEvent(String str, Exception exc) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("messageId", str);
        createMap.putMap(BuildConfig.LOG_LEVEL, SharedUtils.getExceptionMap(exc));
        return new ReactNativeFirebaseEvent("messaging_message_send_error", createMap);
    }

    public static ReactNativeFirebaseEvent remoteMessageToEvent(RemoteMessage remoteMessage, Boolean bool) {
        return new ReactNativeFirebaseEvent(bool.booleanValue() ? "messaging_notification_opened" : "messaging_message_received", remoteMessageToWritableMap(remoteMessage));
    }

    public static ReactNativeFirebaseEvent remoteMessageMapToEvent(WritableMap writableMap, Boolean bool) {
        return new ReactNativeFirebaseEvent(bool.booleanValue() ? "messaging_notification_opened" : "messaging_message_received", writableMap);
    }

    public static ReactNativeFirebaseEvent newTokenToTokenEvent(String str) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("token", str);
        return new ReactNativeFirebaseEvent("messaging_token_refresh", createMap);
    }

    static WritableMap remoteMessageToWritableMap(RemoteMessage remoteMessage) {
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        if (remoteMessage.getCollapseKey() != null) {
            createMap.putString("collapseKey", remoteMessage.getCollapseKey());
        }
        if (remoteMessage.getFrom() != null) {
            createMap.putString("from", remoteMessage.getFrom());
        }
        if (remoteMessage.getTo() != null) {
            createMap.putString("to", remoteMessage.getTo());
        }
        if (remoteMessage.getMessageId() != null) {
            createMap.putString("messageId", remoteMessage.getMessageId());
        }
        if (remoteMessage.getMessageType() != null) {
            createMap.putString("messageType", remoteMessage.getMessageType());
        }
        if (remoteMessage.getData().size() > 0) {
            for (Map.Entry entry : remoteMessage.getData().entrySet()) {
                createMap2.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        createMap.putMap("data", createMap2);
        createMap.putDouble("ttl", (double) remoteMessage.getTtl());
        createMap.putDouble("sentTime", (double) remoteMessage.getSentTime());
        createMap.putInt("priority", remoteMessage.getPriority());
        createMap.putInt("originalPriority", remoteMessage.getOriginalPriority());
        if (remoteMessage.getNotification() != null) {
            createMap.putMap("notification", remoteMessageNotificationToWritableMap(remoteMessage.getNotification()));
        }
        return createMap;
    }

    static WritableMap remoteMessageNotificationToWritableMap(RemoteMessage.Notification notification) {
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        if (notification.getTitle() != null) {
            createMap.putString(MessageBundle.TITLE_ENTRY, notification.getTitle());
        }
        if (notification.getTitleLocalizationKey() != null) {
            createMap.putString("titleLocKey", notification.getTitleLocalizationKey());
        }
        if (notification.getTitleLocalizationArgs() != null) {
            createMap.putArray("titleLocArgs", Arguments.fromJavaArgs(notification.getTitleLocalizationArgs()));
        }
        if (notification.getBody() != null) {
            createMap.putString("body", notification.getBody());
        }
        if (notification.getBodyLocalizationKey() != null) {
            createMap.putString("bodyLocKey", notification.getBodyLocalizationKey());
        }
        if (notification.getBodyLocalizationArgs() != null) {
            createMap.putArray("bodyLocArgs", Arguments.fromJavaArgs(notification.getBodyLocalizationArgs()));
        }
        if (notification.getChannelId() != null) {
            createMap2.putString("channelId", notification.getChannelId());
        }
        if (notification.getClickAction() != null) {
            createMap2.putString("clickAction", notification.getClickAction());
        }
        if (notification.getColor() != null) {
            createMap2.putString("color", notification.getColor());
        }
        if (notification.getIcon() != null) {
            createMap2.putString("smallIcon", notification.getIcon());
        }
        if (notification.getImageUrl() != null) {
            createMap2.putString("imageUrl", notification.getImageUrl().toString());
        }
        if (notification.getLink() != null) {
            createMap2.putString("link", notification.getLink().toString());
        }
        if (notification.getNotificationCount() != null) {
            createMap2.putInt("count", notification.getNotificationCount().intValue());
        }
        if (notification.getNotificationPriority() != null) {
            createMap2.putInt("priority", notification.getNotificationPriority().intValue());
        }
        if (notification.getSound() != null) {
            createMap2.putString("sound", notification.getSound());
        }
        if (notification.getTicker() != null) {
            createMap2.putString("ticker", notification.getTicker());
        }
        if (notification.getVisibility() != null) {
            createMap2.putInt("visibility", notification.getVisibility().intValue());
        }
        createMap.putMap("android", createMap2);
        return createMap;
    }

    static RemoteMessage remoteMessageFromReadableMap(ReadableMap readableMap) {
        RemoteMessage.Builder builder = new RemoteMessage.Builder(readableMap.getString("to"));
        if (readableMap.hasKey("ttl")) {
            builder.setTtl(readableMap.getInt("ttl"));
        }
        if (readableMap.hasKey("messageId")) {
            builder.setMessageId(readableMap.getString("messageId"));
        }
        if (readableMap.hasKey("messageType")) {
            builder.setMessageType(readableMap.getString("messageType"));
        }
        if (readableMap.hasKey("collapseKey")) {
            builder.setCollapseKey(readableMap.getString("collapseKey"));
        }
        if (readableMap.hasKey("data")) {
            ReadableMap map = readableMap.getMap("data");
            ReadableMapKeySetIterator keySetIterator = map.keySetIterator();
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                builder.addData(nextKey, map.getString(nextKey));
            }
        }
        return builder.build();
    }
}
