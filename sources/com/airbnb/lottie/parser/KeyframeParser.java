package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.lang.ref.WeakReference;

abstract class KeyframeParser {
    private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    static JsonReader.Options NAMES = JsonReader.Options.of("t", "s", "e", "o", "i", "h", "to", "ti");
    private static SparseArrayCompat pathInterpolatorCache;

    private static SparseArrayCompat pathInterpolatorCache() {
        if (pathInterpolatorCache == null) {
            pathInterpolatorCache = new SparseArrayCompat();
        }
        return pathInterpolatorCache;
    }

    private static WeakReference getInterpolator(int i) {
        WeakReference weakReference;
        synchronized (KeyframeParser.class) {
            weakReference = (WeakReference) pathInterpolatorCache().get(i);
        }
        return weakReference;
    }

    private static void putInterpolator(int i, WeakReference weakReference) {
        synchronized (KeyframeParser.class) {
            pathInterpolatorCache.put(i, weakReference);
        }
    }

    static Keyframe parse(JsonReader jsonReader, LottieComposition lottieComposition, float f, ValueParser valueParser, boolean z) {
        if (z) {
            return parseKeyframe(lottieComposition, jsonReader, f, valueParser);
        }
        return parseStaticValue(jsonReader, f, valueParser);
    }

    private static Keyframe parseKeyframe(LottieComposition lottieComposition, JsonReader jsonReader, float f, ValueParser valueParser) {
        Interpolator interpolator;
        Object obj;
        Interpolator interpolator2;
        JsonReader jsonReader2 = jsonReader;
        float f2 = f;
        ValueParser valueParser2 = valueParser;
        jsonReader.beginObject();
        Interpolator interpolator3 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        Object obj2 = null;
        Object obj3 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        float f3 = 0.0f;
        while (true) {
            boolean z = false;
            while (true) {
                if (jsonReader.hasNext()) {
                    switch (jsonReader2.selectName(NAMES)) {
                        case 0:
                            f3 = (float) jsonReader.nextDouble();
                            break;
                        case 1:
                            obj3 = valueParser2.parse(jsonReader2, f2);
                            break;
                        case 2:
                            obj2 = valueParser2.parse(jsonReader2, f2);
                            break;
                        case 3:
                            pointF = JsonUtils.jsonToPoint(jsonReader, f);
                            break;
                        case 4:
                            pointF2 = JsonUtils.jsonToPoint(jsonReader, f);
                            break;
                        case 5:
                            if (jsonReader.nextInt() == 1) {
                                z = true;
                                break;
                            }
                        case 6:
                            pointF4 = JsonUtils.jsonToPoint(jsonReader, f);
                            break;
                        case 7:
                            pointF3 = JsonUtils.jsonToPoint(jsonReader, f);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                } else {
                    jsonReader.endObject();
                    if (z) {
                        interpolator = LINEAR_INTERPOLATOR;
                        obj = obj3;
                    } else {
                        if (pointF == null || pointF2 == null) {
                            interpolator = LINEAR_INTERPOLATOR;
                        } else {
                            float f4 = -f2;
                            pointF.x = MiscUtils.clamp(pointF.x, f4, f2);
                            pointF.y = MiscUtils.clamp(pointF.y, -100.0f, 100.0f);
                            pointF2.x = MiscUtils.clamp(pointF2.x, f4, f2);
                            float clamp = MiscUtils.clamp(pointF2.y, -100.0f, 100.0f);
                            pointF2.y = clamp;
                            int hashFor = Utils.hashFor(pointF.x, pointF.y, pointF2.x, clamp);
                            WeakReference interpolator4 = getInterpolator(hashFor);
                            if (interpolator4 != null) {
                                interpolator3 = (Interpolator) interpolator4.get();
                            }
                            if (interpolator4 == null || interpolator3 == null) {
                                pointF.x /= f2;
                                pointF.y /= f2;
                                float f5 = pointF2.x / f2;
                                pointF2.x = f5;
                                float f6 = pointF2.y / f2;
                                pointF2.y = f6;
                                try {
                                    interpolator2 = PathInterpolatorCompat.create(pointF.x, pointF.y, f5, f6);
                                } catch (IllegalArgumentException e) {
                                    if (e.getMessage().equals("The Path cannot loop back on itself.")) {
                                        interpolator2 = PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                                    } else {
                                        interpolator2 = new LinearInterpolator();
                                    }
                                }
                                interpolator3 = interpolator2;
                                try {
                                    putInterpolator(hashFor, new WeakReference(interpolator3));
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                }
                            }
                            interpolator = interpolator3;
                        }
                        obj = obj2;
                    }
                    Keyframe keyframe = new Keyframe(lottieComposition, obj3, obj, interpolator, f3, (Float) null);
                    keyframe.pathCp1 = pointF4;
                    keyframe.pathCp2 = pointF3;
                    return keyframe;
                }
            }
        }
    }

    private static Keyframe parseStaticValue(JsonReader jsonReader, float f, ValueParser valueParser) {
        return new Keyframe(valueParser.parse(jsonReader, f));
    }
}
