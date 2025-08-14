package io.invertase.firebase.messaging;

import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.concurrent.Callable;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class ReactNativeFirebaseMessagingModule$$ExternalSyntheticLambda12 implements Callable {
    public final /* synthetic */ ReadableMap f$0;

    public /* synthetic */ ReactNativeFirebaseMessagingModule$$ExternalSyntheticLambda12(ReadableMap readableMap) {
        this.f$0 = readableMap;
    }

    public final Object call() {
        return FirebaseMessaging.getInstance().send(ReactNativeFirebaseMessagingSerializer.remoteMessageFromReadableMap(this.f$0));
    }
}
