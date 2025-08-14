package com.reactnativenavigation.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.StrictMode;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import com.reactnativenavigation.R;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageLoader.kt */
public class ImageLoader {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String FILE_SCHEME = "file";

    /* compiled from: ImageLoader.kt */
    public interface ImagesLoadingListener {
        void onComplete(Drawable drawable);

        void onComplete(List<? extends Drawable> list);

        void onError(Throwable th);
    }

    public Drawable getBackButtonIcon(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "context");
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        return ContextCompat.getDrawable(activity, ViewExtensionsKt.isRTL(decorView) ? R.drawable.ic_arrow_back_black_rtl_24dp : R.drawable.ic_arrow_back_black_24dp);
    }

    public Drawable loadIcon(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return null;
        }
        try {
            return getDrawable(context, str);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void loadIcon(Context context, String str, ImagesLoadingListener imagesLoadingListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "uri");
        Intrinsics.checkNotNullParameter(imagesLoadingListener, "listener");
        try {
            imagesLoadingListener.onComplete(getDrawable(context, str));
        } catch (IOException e) {
            imagesLoadingListener.onError(e);
        }
    }

    public void loadIcons(Context context, List<String> list, ImagesLoadingListener imagesLoadingListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "uris");
        Intrinsics.checkNotNullParameter(imagesLoadingListener, "listener");
        try {
            ArrayList arrayList = new ArrayList();
            for (String drawable : list) {
                arrayList.add(getDrawable(context, drawable));
            }
            imagesLoadingListener.onComplete((List<? extends Drawable>) arrayList);
        } catch (IOException e) {
            imagesLoadingListener.onError(e);
        }
    }

    private final Drawable getDrawable(Context context, String str) {
        Drawable drawable;
        Uri parse = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        if (isLocalFile(parse)) {
            drawable = loadFile(context, str);
        } else {
            Drawable access$loadResource = Companion.loadResource(context, str);
            drawable = (access$loadResource != null || !ContextKt.isDebug(context)) ? access$loadResource : readJsDevImage(context, str);
        }
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(mutate, "mutate(...)");
            return mutate;
        }
        throw new RuntimeException("Could not load image " + str);
    }

    private final Drawable readJsDevImage(Context context, String str) {
        StrictMode.ThreadPolicy adjustThreadPolicyDebug = adjustThreadPolicyDebug(context);
        Bitmap decodeStream = BitmapFactory.decodeStream(Companion.openStream(context, str));
        restoreThreadPolicyDebug(context, adjustThreadPolicyDebug);
        return new BitmapDrawable(context.getResources(), decodeStream);
    }

    private final boolean isLocalFile(Uri uri) {
        return Intrinsics.areEqual(FILE_SCHEME, uri.getScheme());
    }

    private final Drawable loadFile(Context context, String str) {
        return new BitmapDrawable(context.getResources(), BitmapFactory.decodeFile(Uri.parse(str).getPath()));
    }

    private final StrictMode.ThreadPolicy adjustThreadPolicyDebug(Context context) {
        if (!ContextKt.isDebug(context)) {
            return null;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitNetwork().build());
        return threadPolicy;
    }

    private final void restoreThreadPolicyDebug(Context context, StrictMode.ThreadPolicy threadPolicy) {
        if (ContextKt.isDebug(context) && threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* compiled from: ImageLoader.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Drawable loadResource(Context context, String str) {
            return ResourceDrawableIdHelper.getInstance().getResourceDrawable(context, str);
        }

        /* access modifiers changed from: private */
        public final InputStream openStream(Context context, String str) {
            return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "http", false, 2, (Object) null) ? remoteUrl(str) : localFile(context, str);
        }

        private final InputStream remoteUrl(String str) {
            InputStream openStream = new URL(str).openStream();
            Intrinsics.checkNotNullExpressionValue(openStream, "openStream(...)");
            return openStream;
        }

        private final InputStream localFile(Context context, String str) {
            return context.getContentResolver().openInputStream(Uri.parse(str));
        }
    }
}
