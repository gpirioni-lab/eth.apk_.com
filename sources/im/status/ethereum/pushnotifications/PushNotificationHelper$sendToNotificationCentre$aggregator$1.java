package im.status.ethereum.pushnotifications;

import android.graphics.Bitmap;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: PushNotificationHelper.kt */
final class PushNotificationHelper$sendToNotificationCentre$aggregator$1 extends Lambda implements Function2 {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ PushNotificationHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PushNotificationHelper$sendToNotificationCentre$aggregator$1(PushNotificationHelper pushNotificationHelper, Bundle bundle) {
        super(2);
        this.this$0 = pushNotificationHelper;
        this.$bundle = bundle;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Bitmap) obj, (Bitmap) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, Bitmap bitmap2) {
        this.this$0.sendToNotificationCentreWithPicture(this.$bundle, bitmap, bitmap2);
    }
}
