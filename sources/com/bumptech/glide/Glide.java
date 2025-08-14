package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.ByteBufferEncoder;
import com.bumptech.glide.load.model.ByteBufferFileLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.MediaStoreFileLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ResourceLoader;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.model.StringLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.model.stream.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.model.stream.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader;
import com.bumptech.glide.load.model.stream.UrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableEncoder;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.ExifInterfaceImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.load.resource.bitmap.InputStreamBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.ParcelFileDescriptorBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ResourceBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.StreamBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.UnitBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bytes.ByteBufferRewinder;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.drawable.UnitDrawableDecoder;
import com.bumptech.glide.load.resource.file.FileDecoder;
import com.bumptech.glide.load.resource.gif.ByteBufferGifDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableEncoder;
import com.bumptech.glide.load.resource.gif.GifFrameResourceDecoder;
import com.bumptech.glide.load.resource.gif.StreamGifDecoder;
import com.bumptech.glide.load.resource.transcode.BitmapBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.BitmapDrawableTranscoder;
import com.bumptech.glide.load.resource.transcode.DrawableBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.GifDrawableBytesTranscoder;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.module.ManifestParser;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Glide implements ComponentCallbacks2 {
    private static volatile Glide glide;
    private static volatile boolean isInitializing;
    private final ArrayPool arrayPool;
    private final BitmapPool bitmapPool;
    private final ConnectivityMonitorFactory connectivityMonitorFactory;
    private final RequestOptionsFactory defaultRequestOptionsFactory;
    private final Engine engine;
    private final GlideContext glideContext;
    private final List managers = new ArrayList();
    private final MemoryCache memoryCache;
    private MemoryCategory memoryCategory = MemoryCategory.NORMAL;
    private final Registry registry;
    private final RequestManagerRetriever requestManagerRetriever;

    public interface RequestOptionsFactory {
        RequestOptions build();
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public static File getPhotoCacheDir(Context context) {
        return getPhotoCacheDir(context, "image_manager_disk_cache");
    }

    public static File getPhotoCacheDir(Context context, String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            File file = new File(cacheDir, str);
            if (file.isDirectory() || file.mkdirs()) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable("Glide", 6)) {
            Log.e("Glide", "default disk cache dir is null");
        }
        return null;
    }

    public static Glide get(Context context) {
        if (glide == null) {
            GeneratedAppGlideModule annotationGeneratedGlideModules = getAnnotationGeneratedGlideModules(context.getApplicationContext());
            synchronized (Glide.class) {
                if (glide == null) {
                    checkAndInitializeGlide(context, annotationGeneratedGlideModules);
                }
            }
        }
        return glide;
    }

    private static void checkAndInitializeGlide(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (!isInitializing) {
            isInitializing = true;
            initializeGlide(context, generatedAppGlideModule);
            isInitializing = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    public static synchronized void init(Glide glide2) {
        synchronized (Glide.class) {
            if (glide != null) {
                tearDown();
            }
            glide = glide2;
        }
    }

    public static void init(Context context, GlideBuilder glideBuilder) {
        GeneratedAppGlideModule annotationGeneratedGlideModules = getAnnotationGeneratedGlideModules(context);
        synchronized (Glide.class) {
            if (glide != null) {
                tearDown();
            }
            initializeGlide(context, glideBuilder, annotationGeneratedGlideModules);
        }
    }

    public static void enableHardwareBitmaps() {
        HardwareConfigState.getInstance().unblockHardwareBitmaps();
    }

    public static void tearDown() {
        synchronized (Glide.class) {
            if (glide != null) {
                glide.getContext().getApplicationContext().unregisterComponentCallbacks(glide);
                glide.engine.shutdown();
            }
            glide = null;
        }
    }

    private static void initializeGlide(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        initializeGlide(context, new GlideBuilder(), generatedAppGlideModule);
    }

    private static void initializeGlide(Context context, GlideBuilder glideBuilder, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<GlideModule> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.isManifestParsingEnabled()) {
            emptyList = new ManifestParser(applicationContext).parse();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.getExcludedModuleClasses().isEmpty()) {
            Set excludedModuleClasses = generatedAppGlideModule.getExcludedModuleClasses();
            Iterator it = emptyList.iterator();
            while (it.hasNext()) {
                GlideModule glideModule = (GlideModule) it.next();
                if (excludedModuleClasses.contains(glideModule.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + glideModule);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            for (GlideModule glideModule2 : emptyList) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + glideModule2.getClass());
            }
        }
        glideBuilder.setRequestManagerFactory(generatedAppGlideModule != null ? generatedAppGlideModule.getRequestManagerFactory() : null);
        for (GlideModule applyOptions : emptyList) {
            applyOptions.applyOptions(applicationContext, glideBuilder);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.applyOptions(applicationContext, glideBuilder);
        }
        Glide build = glideBuilder.build(applicationContext);
        for (GlideModule glideModule3 : emptyList) {
            try {
                glideModule3.registerComponents(applicationContext, build, build.registry);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + glideModule3.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.registerComponents(applicationContext, build, build.registry);
        }
        applicationContext.registerComponentCallbacks(build);
        glide = build;
    }

    private static GeneratedAppGlideModule getAnnotationGeneratedGlideModules(Context context) {
        try {
            return GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(new Class[]{Context.class}).newInstance(new Object[]{context.getApplicationContext()});
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
        } catch (InstantiationException e) {
            throwIncorrectGlideModule(e);
        } catch (IllegalAccessException e2) {
            throwIncorrectGlideModule(e2);
        } catch (NoSuchMethodException e3) {
            throwIncorrectGlideModule(e3);
        } catch (InvocationTargetException e4) {
            throwIncorrectGlideModule(e4);
        }
        return null;
    }

    private static void throwIncorrectGlideModule(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    Glide(Context context, Engine engine2, MemoryCache memoryCache2, BitmapPool bitmapPool2, ArrayPool arrayPool2, RequestManagerRetriever requestManagerRetriever2, ConnectivityMonitorFactory connectivityMonitorFactory2, int i, RequestOptionsFactory requestOptionsFactory, Map map, List list, GlideExperiments glideExperiments) {
        ResourceDecoder resourceDecoder;
        ResourceDecoder resourceDecoder2;
        Registry registry2;
        Context context2 = context;
        BitmapPool bitmapPool3 = bitmapPool2;
        ArrayPool arrayPool3 = arrayPool2;
        this.engine = engine2;
        this.bitmapPool = bitmapPool3;
        this.arrayPool = arrayPool3;
        this.memoryCache = memoryCache2;
        this.requestManagerRetriever = requestManagerRetriever2;
        this.connectivityMonitorFactory = connectivityMonitorFactory2;
        this.defaultRequestOptionsFactory = requestOptionsFactory;
        Resources resources = context.getResources();
        Registry registry3 = new Registry();
        this.registry = registry3;
        registry3.register((ImageHeaderParser) new DefaultImageHeaderParser());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            registry3.register((ImageHeaderParser) new ExifInterfaceImageHeaderParser());
        }
        List imageHeaderParsers = registry3.getImageHeaderParsers();
        ByteBufferGifDecoder byteBufferGifDecoder = new ByteBufferGifDecoder(context2, imageHeaderParsers, bitmapPool3, arrayPool3);
        ResourceDecoder parcel = VideoDecoder.parcel(bitmapPool2);
        Downsampler downsampler = new Downsampler(registry3.getImageHeaderParsers(), resources.getDisplayMetrics(), bitmapPool3, arrayPool3);
        if (!glideExperiments.isEnabled(GlideBuilder.EnableImageDecoderForBitmaps.class) || i2 < 28) {
            resourceDecoder = new ByteBufferBitmapDecoder(downsampler);
            resourceDecoder2 = new StreamBitmapDecoder(downsampler, arrayPool3);
        } else {
            resourceDecoder2 = new InputStreamBitmapImageDecoderResourceDecoder();
            resourceDecoder = new ByteBufferBitmapImageDecoderResourceDecoder();
        }
        ResourceDrawableDecoder resourceDrawableDecoder = new ResourceDrawableDecoder(context2);
        ResourceLoader.StreamFactory streamFactory = new ResourceLoader.StreamFactory(resources);
        ResourceLoader.UriFactory uriFactory = new ResourceLoader.UriFactory(resources);
        ResourceLoader.FileDescriptorFactory fileDescriptorFactory = new ResourceLoader.FileDescriptorFactory(resources);
        int i3 = i2;
        ResourceLoader.AssetFileDescriptorFactory assetFileDescriptorFactory = new ResourceLoader.AssetFileDescriptorFactory(resources);
        BitmapEncoder bitmapEncoder = new BitmapEncoder(arrayPool3);
        ResourceLoader.AssetFileDescriptorFactory assetFileDescriptorFactory2 = assetFileDescriptorFactory;
        BitmapBytesTranscoder bitmapBytesTranscoder = new BitmapBytesTranscoder();
        GifDrawableBytesTranscoder gifDrawableBytesTranscoder = new GifDrawableBytesTranscoder();
        ContentResolver contentResolver = context.getContentResolver();
        ResourceLoader.UriFactory uriFactory2 = uriFactory;
        Class<ByteBuffer> cls = ByteBuffer.class;
        ResourceLoader.FileDescriptorFactory fileDescriptorFactory2 = fileDescriptorFactory;
        ResourceLoader.StreamFactory streamFactory2 = streamFactory;
        Class<InputStream> cls2 = InputStream.class;
        ResourceDrawableDecoder resourceDrawableDecoder2 = resourceDrawableDecoder;
        Class<Bitmap> cls3 = Bitmap.class;
        registry3.append((Class) cls, (Encoder) new ByteBufferEncoder()).append((Class) cls2, (Encoder) new StreamEncoder(arrayPool3)).append("Bitmap", cls, cls3, resourceDecoder).append("Bitmap", cls2, cls3, resourceDecoder2);
        Class<ParcelFileDescriptor> cls4 = ParcelFileDescriptor.class;
        if (ParcelFileDescriptorRewinder.isSupported()) {
            registry3.append("Bitmap", cls4, cls3, new ParcelFileDescriptorBitmapDecoder(downsampler));
        }
        Registry registry4 = registry3;
        Class<AssetFileDescriptor> cls5 = AssetFileDescriptor.class;
        Class<AssetFileDescriptor> cls6 = cls5;
        Class<BitmapDrawable> cls7 = BitmapDrawable.class;
        Registry append = registry3.append("Bitmap", cls4, cls3, parcel).append("Bitmap", cls5, cls3, VideoDecoder.asset(bitmapPool2)).append((Class) cls3, (Class) cls3, (ModelLoaderFactory) UnitModelLoader.Factory.getInstance()).append("Bitmap", cls3, cls3, new UnitBitmapDecoder()).append((Class) cls3, (ResourceEncoder) bitmapEncoder).append("BitmapDrawable", cls, cls7, new BitmapDrawableDecoder(resources, resourceDecoder)).append("BitmapDrawable", cls2, cls7, new BitmapDrawableDecoder(resources, resourceDecoder2)).append("BitmapDrawable", cls4, cls7, new BitmapDrawableDecoder(resources, parcel)).append((Class) cls7, (ResourceEncoder) new BitmapDrawableEncoder(bitmapPool3, bitmapEncoder));
        Class<ParcelFileDescriptor> cls8 = cls4;
        ArrayPool arrayPool4 = arrayPool2;
        Class<GifDrawable> cls9 = GifDrawable.class;
        Class<GifDecoder> cls10 = GifDecoder.class;
        Registry append2 = append.append("Gif", cls2, cls9, new StreamGifDecoder(imageHeaderParsers, byteBufferGifDecoder, arrayPool4)).append("Gif", cls, cls9, byteBufferGifDecoder).append((Class) cls9, (ResourceEncoder) new GifDrawableEncoder()).append((Class) cls10, (Class) cls10, (ModelLoaderFactory) UnitModelLoader.Factory.getInstance()).append("Bitmap", cls10, cls3, new GifFrameResourceDecoder(bitmapPool3));
        Class<Uri> cls11 = Uri.class;
        Class<Drawable> cls12 = Drawable.class;
        ResourceDrawableDecoder resourceDrawableDecoder3 = resourceDrawableDecoder2;
        Class<File> cls13 = File.class;
        append2.append((Class) cls11, (Class) cls12, (ResourceDecoder) resourceDrawableDecoder3).append((Class) cls11, (Class) cls3, (ResourceDecoder) new ResourceBitmapDecoder(resourceDrawableDecoder3, bitmapPool3)).register((DataRewinder.Factory) new ByteBufferRewinder.Factory()).append((Class) cls13, (Class) cls, (ModelLoaderFactory) new ByteBufferFileLoader.Factory()).append((Class) cls13, (Class) cls2, (ModelLoaderFactory) new FileLoader.StreamFactory()).append((Class) cls13, (Class) cls13, (ResourceDecoder) new FileDecoder()).append((Class) cls13, (Class) cls8, (ModelLoaderFactory) new FileLoader.FileDescriptorFactory()).append((Class) cls13, (Class) cls13, (ModelLoaderFactory) UnitModelLoader.Factory.getInstance()).register((DataRewinder.Factory) new InputStreamRewinder.Factory(arrayPool4));
        if (ParcelFileDescriptorRewinder.isSupported()) {
            registry2 = registry4;
            registry2.register((DataRewinder.Factory) new ParcelFileDescriptorRewinder.Factory());
        } else {
            registry2 = registry4;
        }
        Class cls14 = Integer.TYPE;
        ResourceLoader.StreamFactory streamFactory3 = streamFactory2;
        ResourceLoader.FileDescriptorFactory fileDescriptorFactory3 = fileDescriptorFactory2;
        Class<GifDrawable> cls15 = cls9;
        Class<Integer> cls16 = Integer.class;
        Registry append3 = registry2.append(cls14, (Class) cls2, (ModelLoaderFactory) streamFactory3).append(cls14, (Class) cls8, (ModelLoaderFactory) fileDescriptorFactory3).append((Class) cls16, (Class) cls2, (ModelLoaderFactory) streamFactory3).append((Class) cls16, (Class) cls8, (ModelLoaderFactory) fileDescriptorFactory3);
        ResourceLoader.UriFactory uriFactory3 = uriFactory2;
        ResourceLoader.AssetFileDescriptorFactory assetFileDescriptorFactory3 = assetFileDescriptorFactory2;
        Class<AssetFileDescriptor> cls17 = cls6;
        Class<String> cls18 = String.class;
        Context context3 = context;
        append3.append((Class) cls16, (Class) cls11, (ModelLoaderFactory) uriFactory3).append(cls14, (Class) cls17, (ModelLoaderFactory) assetFileDescriptorFactory3).append((Class) cls16, (Class) cls17, (ModelLoaderFactory) assetFileDescriptorFactory3).append(cls14, (Class) cls11, (ModelLoaderFactory) uriFactory3).append((Class) cls18, (Class) cls2, (ModelLoaderFactory) new DataUrlLoader.StreamFactory()).append((Class) cls11, (Class) cls2, (ModelLoaderFactory) new DataUrlLoader.StreamFactory()).append((Class) cls18, (Class) cls2, (ModelLoaderFactory) new StringLoader.StreamFactory()).append((Class) cls18, (Class) cls8, (ModelLoaderFactory) new StringLoader.FileDescriptorFactory()).append((Class) cls18, (Class) cls17, (ModelLoaderFactory) new StringLoader.AssetFileDescriptorFactory()).append((Class) cls11, (Class) cls2, (ModelLoaderFactory) new AssetUriLoader.StreamFactory(context.getAssets())).append((Class) cls11, (Class) cls8, (ModelLoaderFactory) new AssetUriLoader.FileDescriptorFactory(context.getAssets())).append((Class) cls11, (Class) cls2, (ModelLoaderFactory) new MediaStoreImageThumbLoader.Factory(context3)).append((Class) cls11, (Class) cls2, (ModelLoaderFactory) new MediaStoreVideoThumbLoader.Factory(context3));
        if (i3 >= 29) {
            registry2.append((Class) cls11, (Class) cls2, (ModelLoaderFactory) new QMediaStoreUriLoader.InputStreamFactory(context3));
            registry2.append((Class) cls11, (Class) cls8, (ModelLoaderFactory) new QMediaStoreUriLoader.FileDescriptorFactory(context3));
        }
        ContentResolver contentResolver2 = contentResolver;
        Class<GlideUrl> cls19 = GlideUrl.class;
        Class<byte[]> cls20 = byte[].class;
        Registry register = registry2.append((Class) cls11, (Class) cls2, (ModelLoaderFactory) new UriLoader.StreamFactory(contentResolver2)).append((Class) cls11, (Class) cls8, (ModelLoaderFactory) new UriLoader.FileDescriptorFactory(contentResolver2)).append((Class) cls11, (Class) cls17, (ModelLoaderFactory) new UriLoader.AssetFileDescriptorFactory(contentResolver2)).append((Class) cls11, (Class) cls2, (ModelLoaderFactory) new UrlUriLoader.StreamFactory()).append(URL.class, (Class) cls2, (ModelLoaderFactory) new UrlLoader.StreamFactory()).append((Class) cls11, (Class) cls13, (ModelLoaderFactory) new MediaStoreFileLoader.Factory(context3)).append((Class) cls19, (Class) cls2, (ModelLoaderFactory) new HttpGlideUrlLoader.Factory()).append((Class) cls20, (Class) cls, (ModelLoaderFactory) new ByteArrayLoader.ByteBufferFactory()).append((Class) cls20, (Class) cls2, (ModelLoaderFactory) new ByteArrayLoader.StreamFactory()).append((Class) cls11, (Class) cls11, (ModelLoaderFactory) UnitModelLoader.Factory.getInstance()).append((Class) cls12, (Class) cls12, (ModelLoaderFactory) UnitModelLoader.Factory.getInstance()).append((Class) cls12, (Class) cls12, (ResourceDecoder) new UnitDrawableDecoder()).register(cls3, cls7, new BitmapDrawableTranscoder(resources));
        BitmapBytesTranscoder bitmapBytesTranscoder2 = bitmapBytesTranscoder;
        GifDrawableBytesTranscoder gifDrawableBytesTranscoder2 = gifDrawableBytesTranscoder;
        register.register(cls3, cls20, bitmapBytesTranscoder2).register(cls12, cls20, new DrawableBytesTranscoder(bitmapPool2, bitmapBytesTranscoder2, gifDrawableBytesTranscoder2)).register(cls15, cls20, gifDrawableBytesTranscoder2);
        ResourceDecoder byteBuffer = VideoDecoder.byteBuffer(bitmapPool2);
        registry2.append((Class) cls, (Class) cls3, byteBuffer);
        registry2.append((Class) cls, (Class) cls7, (ResourceDecoder) new BitmapDrawableDecoder(resources, byteBuffer));
        this.glideContext = new GlideContext(context, arrayPool2, registry2, new ImageViewTargetFactory(), requestOptionsFactory, map, list, engine2, glideExperiments, i);
    }

    public BitmapPool getBitmapPool() {
        return this.bitmapPool;
    }

    public ArrayPool getArrayPool() {
        return this.arrayPool;
    }

    public Context getContext() {
        return this.glideContext.getBaseContext();
    }

    /* access modifiers changed from: package-private */
    public ConnectivityMonitorFactory getConnectivityMonitorFactory() {
        return this.connectivityMonitorFactory;
    }

    /* access modifiers changed from: package-private */
    public GlideContext getGlideContext() {
        return this.glideContext;
    }

    public void clearMemory() {
        Util.assertMainThread();
        this.memoryCache.clearMemory();
        this.bitmapPool.clearMemory();
        this.arrayPool.clearMemory();
    }

    public void trimMemory(int i) {
        Util.assertMainThread();
        synchronized (this.managers) {
            for (RequestManager onTrimMemory : this.managers) {
                onTrimMemory.onTrimMemory(i);
            }
        }
        this.memoryCache.trimMemory(i);
        this.bitmapPool.trimMemory(i);
        this.arrayPool.trimMemory(i);
    }

    public void clearDiskCache() {
        Util.assertBackgroundThread();
        this.engine.clearDiskCache();
    }

    public RequestManagerRetriever getRequestManagerRetriever() {
        return this.requestManagerRetriever;
    }

    private static RequestManagerRetriever getRetriever(Context context) {
        Preconditions.checkNotNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return get(context).getRequestManagerRetriever();
    }

    public static RequestManager with(Context context) {
        return getRetriever(context).get(context);
    }

    public static RequestManager with(Activity activity) {
        return getRetriever(activity).get(activity);
    }

    public static RequestManager with(FragmentActivity fragmentActivity) {
        return getRetriever(fragmentActivity).get(fragmentActivity);
    }

    public static RequestManager with(Fragment fragment) {
        return getRetriever(fragment.getContext()).get(fragment);
    }

    public static RequestManager with(android.app.Fragment fragment) {
        return getRetriever(fragment.getActivity()).get(fragment);
    }

    public static RequestManager with(View view) {
        return getRetriever(view.getContext()).get(view);
    }

    public Registry getRegistry() {
        return this.registry;
    }

    /* access modifiers changed from: package-private */
    public boolean removeFromManagers(Target target) {
        synchronized (this.managers) {
            for (RequestManager untrack : this.managers) {
                if (untrack.untrack(target)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public void registerRequestManager(RequestManager requestManager) {
        synchronized (this.managers) {
            if (!this.managers.contains(requestManager)) {
                this.managers.add(requestManager);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void unregisterRequestManager(RequestManager requestManager) {
        synchronized (this.managers) {
            if (this.managers.contains(requestManager)) {
                this.managers.remove(requestManager);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    public void onTrimMemory(int i) {
        trimMemory(i);
    }

    public void onLowMemory() {
        clearMemory();
    }
}
