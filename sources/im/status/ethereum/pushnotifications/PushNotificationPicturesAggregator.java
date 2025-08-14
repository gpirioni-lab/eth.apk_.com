package im.status.ethereum.pushnotifications;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PushNotificationPicturesAggregator.kt */
public final class PushNotificationPicturesAggregator {
    private Bitmap bigPictureImage;
    private final Function2 callback;
    private final AtomicInteger count = new AtomicInteger(0);
    private Bitmap largeIconImage;

    public PushNotificationPicturesAggregator(Function2 function2) {
        Intrinsics.checkNotNullParameter(function2, "callback");
        this.callback = function2;
    }

    public final void setBigPicture(Bitmap bitmap) {
        this.bigPictureImage = bitmap;
        finished();
    }

    public final void setBigPictureUrl(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            setBigPicture((Bitmap) null);
            return;
        }
        try {
            Uri parse = Uri.parse(str);
            Intrinsics.checkNotNull(parse);
            downloadRequest(context, parse, new PushNotificationPicturesAggregator$setBigPictureUrl$1(this));
        } catch (Exception e) {
            Log.e(PushNotification.LOG_TAG, "Failed to parse bigPictureUrl", e);
            setBigPicture((Bitmap) null);
        }
    }

    public final void setLargeIcon(Bitmap bitmap) {
        this.largeIconImage = bitmap;
        finished();
    }

    public final void setLargeIconUrl(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            setLargeIcon((Bitmap) null);
            return;
        }
        try {
            Uri parse = Uri.parse(str);
            Intrinsics.checkNotNull(parse);
            downloadRequest(context, parse, new PushNotificationPicturesAggregator$setLargeIconUrl$1(this));
        } catch (Exception e) {
            Log.e(PushNotification.LOG_TAG, "Failed to parse largeIconUrl", e);
            setLargeIcon((Bitmap) null);
        }
    }

    private final void downloadRequest(Context context, Uri uri, BaseBitmapDataSubscriber baseBitmapDataSubscriber) {
        ImageRequest build = ImageRequestBuilder.newBuilderWithSource(uri).setRequestPriority(Priority.HIGH).setLowestPermittedRequestLevel(ImageRequest.RequestLevel.FULL_FETCH).build();
        if (!Fresco.hasBeenInitialized()) {
            Fresco.initialize(context);
        }
        DataSource fetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(build, context);
        Intrinsics.checkNotNullExpressionValue(fetchDecodedImage, "fetchDecodedImage(...)");
        fetchDecodedImage.subscribe(baseBitmapDataSubscriber, CallerThreadExecutor.getInstance());
    }

    private final void finished() {
        synchronized (this.count) {
            if (this.count.incrementAndGet() >= 2) {
                this.callback.invoke(this.largeIconImage, this.bigPictureImage);
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
