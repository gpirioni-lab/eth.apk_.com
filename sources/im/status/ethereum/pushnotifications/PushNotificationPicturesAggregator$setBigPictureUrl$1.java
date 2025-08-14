package im.status.ethereum.pushnotifications;

import android.graphics.Bitmap;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PushNotificationPicturesAggregator.kt */
public final class PushNotificationPicturesAggregator$setBigPictureUrl$1 extends BaseBitmapDataSubscriber {
    final /* synthetic */ PushNotificationPicturesAggregator this$0;

    PushNotificationPicturesAggregator$setBigPictureUrl$1(PushNotificationPicturesAggregator pushNotificationPicturesAggregator) {
        this.this$0 = pushNotificationPicturesAggregator;
    }

    /* access modifiers changed from: protected */
    public void onNewResultImpl(Bitmap bitmap) {
        this.this$0.setBigPicture(bitmap);
    }

    /* access modifiers changed from: protected */
    public void onFailureImpl(DataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.this$0.setBigPicture((Bitmap) null);
    }
}
