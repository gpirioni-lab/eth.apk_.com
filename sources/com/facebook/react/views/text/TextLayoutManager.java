package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.LruCache;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.yoga.YogaConstants;
import com.facebook.yoga.YogaMeasureMode;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public abstract class TextLayoutManager {
    private static final String TAG = "TextLayoutManager";
    private static final LruCache sSpannableCache = new LruCache(100);
    private static final Object sSpannableCacheLock = new Object();
    private static final ConcurrentHashMap sTagToSpannableCache = new ConcurrentHashMap();
    private static final TextPaint sTextPaintInstance = new TextPaint(1);

    public static boolean isRTL(ReadableMap readableMap) {
        ReadableMap map;
        ReadableArray array = readableMap.getArray("fragments");
        if (array == null || array.size() <= 0 || (map = array.getMap(0).getMap("textAttributes")) == null || TextAttributeProps.getLayoutDirection(map.getString("layoutDirection")) != 1) {
            return false;
        }
        return true;
    }

    public static void setCachedSpannabledForTag(int i, Spannable spannable) {
        sTagToSpannableCache.put(Integer.valueOf(i), spannable);
    }

    public static void deleteCachedSpannableForTag(int i) {
        sTagToSpannableCache.remove(Integer.valueOf(i));
    }

    private static void buildSpannableFromFragment(Context context, ReadableArray readableArray, SpannableStringBuilder spannableStringBuilder, List list) {
        ReactAccessibilityDelegate.Role role;
        List list2 = list;
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            int length = spannableStringBuilder.length();
            TextAttributeProps fromReadableMap = TextAttributeProps.fromReadableMap(new ReactStylesDiffMap(map.getMap("textAttributes")));
            spannableStringBuilder.append(TextTransform.apply(map.getString("string"), fromReadableMap.mTextTransform));
            int length2 = spannableStringBuilder.length();
            int i2 = map.hasKey("reactTag") ? map.getInt("reactTag") : -1;
            boolean z = true;
            if (map.hasKey("isAttachment") && map.getBoolean("isAttachment")) {
                list2.add(new SetSpanOperation(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new TextInlineViewPlaceholderSpan(i2, (int) PixelUtil.toPixelFromSP(map.getDouble(Snapshot.WIDTH)), (int) PixelUtil.toPixelFromSP(map.getDouble(Snapshot.HEIGHT)))));
            } else if (length2 >= length) {
                if ((role = fromReadableMap.mRole) == null ? fromReadableMap.mAccessibilityRole != ReactAccessibilityDelegate.AccessibilityRole.LINK : role != ReactAccessibilityDelegate.Role.LINK) {
                    z = false;
                }
                if (z) {
                    list2.add(new SetSpanOperation(length, length2, new ReactClickableSpan(i2)));
                }
                if (fromReadableMap.mIsColorSet) {
                    list2.add(new SetSpanOperation(length, length2, new ReactForegroundColorSpan(fromReadableMap.mColor)));
                }
                if (fromReadableMap.mIsBackgroundColorSet) {
                    list2.add(new SetSpanOperation(length, length2, new ReactBackgroundColorSpan(fromReadableMap.mBackgroundColor)));
                }
                if (!Float.isNaN(fromReadableMap.getLetterSpacing())) {
                    list2.add(new SetSpanOperation(length, length2, new CustomLetterSpacingSpan(fromReadableMap.getLetterSpacing())));
                }
                list2.add(new SetSpanOperation(length, length2, new ReactAbsoluteSizeSpan(fromReadableMap.mFontSize)));
                if (!(fromReadableMap.mFontStyle == -1 && fromReadableMap.mFontWeight == -1 && fromReadableMap.mFontFamily == null)) {
                    CustomStyleSpan customStyleSpan = r11;
                    CustomStyleSpan customStyleSpan2 = new CustomStyleSpan(fromReadableMap.mFontStyle, fromReadableMap.mFontWeight, fromReadableMap.mFontFeatureSettings, fromReadableMap.mFontFamily, context.getAssets());
                    list2.add(new SetSpanOperation(length, length2, customStyleSpan));
                }
                if (fromReadableMap.mIsUnderlineTextDecorationSet) {
                    list2.add(new SetSpanOperation(length, length2, new ReactUnderlineSpan()));
                }
                if (fromReadableMap.mIsLineThroughTextDecorationSet) {
                    list2.add(new SetSpanOperation(length, length2, new ReactStrikethroughSpan()));
                }
                if (!((fromReadableMap.mTextShadowOffsetDx == 0.0f && fromReadableMap.mTextShadowOffsetDy == 0.0f && fromReadableMap.mTextShadowRadius == 0.0f) || Color.alpha(fromReadableMap.mTextShadowColor) == 0)) {
                    list2.add(new SetSpanOperation(length, length2, new ShadowStyleSpan(fromReadableMap.mTextShadowOffsetDx, fromReadableMap.mTextShadowOffsetDy, fromReadableMap.mTextShadowRadius, fromReadableMap.mTextShadowColor)));
                }
                if (!Float.isNaN(fromReadableMap.getEffectiveLineHeight())) {
                    list2.add(new SetSpanOperation(length, length2, new CustomLineHeightSpan(fromReadableMap.getEffectiveLineHeight())));
                }
                list2.add(new SetSpanOperation(length, length2, new ReactTagSpan(i2)));
            }
        }
    }

    public static Spannable getOrCreateSpannableForText(Context context, ReadableMap readableMap, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        return createSpannableFromAttributedString(context, readableMap, reactTextViewManagerCallback);
    }

    private static Spannable createSpannableFromAttributedString(Context context, ReadableMap readableMap, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        buildSpannableFromFragment(context, readableMap.getArray("fragments"), spannableStringBuilder, arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            ((SetSpanOperation) arrayList.get((arrayList.size() - i) - 1)).execute(spannableStringBuilder, i);
        }
        if (reactTextViewManagerCallback != null) {
            reactTextViewManagerCallback.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    private static Layout createLayout(Spannable spannable, BoringLayout.Metrics metrics, float f, YogaMeasureMode yogaMeasureMode, boolean z, int i, int i2) {
        int i3;
        Spannable spannable2 = spannable;
        BoringLayout.Metrics metrics2 = metrics;
        float f2 = f;
        boolean z2 = z;
        int i4 = i;
        int i5 = i2;
        int length = spannable.length();
        boolean z3 = yogaMeasureMode == YogaMeasureMode.UNDEFINED || f2 < 0.0f;
        float desiredWidth = metrics2 == null ? Layout.getDesiredWidth(spannable, sTextPaintInstance) : Float.NaN;
        if (metrics2 == null && (z3 || (!YogaConstants.isUndefined(desiredWidth) && desiredWidth <= f2))) {
            return StaticLayout.Builder.obtain(spannable, 0, length, sTextPaintInstance, (int) Math.ceil((double) desiredWidth)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(z2).setBreakStrategy(i4).setHyphenationFrequency(i5).build();
        } else if (metrics2 == null || (!z3 && ((float) metrics2.width) > f2)) {
            int i6 = Build.VERSION.SDK_INT;
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, length, sTextPaintInstance, (int) f2).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(z2).setBreakStrategy(i4).setHyphenationFrequency(i5);
            if (i6 >= 28) {
                StaticLayout.Builder unused = hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
            }
            return hyphenationFrequency.build();
        } else {
            int i7 = metrics2.width;
            if (i7 < 0) {
                String str = TAG;
                ReactSoftExceptionLogger.logSoftException(str, new ReactNoCrashSoftException("Text width is invalid: " + metrics2.width));
                i3 = 0;
            } else {
                i3 = i7;
            }
            return BoringLayout.make(spannable, sTextPaintInstance, i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, metrics, z);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00c4, code lost:
        if (r3 > r21) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e4, code lost:
        if (r1 > r23) goto L_0x00e6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x017e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long measureText(android.content.Context r18, com.facebook.react.bridge.ReadableMap r19, com.facebook.react.bridge.ReadableMap r20, float r21, com.facebook.yoga.YogaMeasureMode r22, float r23, com.facebook.yoga.YogaMeasureMode r24, com.facebook.react.views.text.ReactTextViewManagerCallback r25, float[] r26) {
        /*
            r0 = r19
            r1 = r20
            r9 = r22
            r10 = r24
            java.lang.String r2 = "cacheId"
            boolean r3 = r0.hasKey(r2)
            if (r3 == 0) goto L_0x002e
            int r0 = r0.getInt(r2)
            java.util.concurrent.ConcurrentHashMap r2 = sTagToSpannableCache
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r3 = r2.containsKey(r3)
            if (r3 == 0) goto L_0x002b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r2.get(r0)
            android.text.Spannable r0 = (android.text.Spannable) r0
            goto L_0x0036
        L_0x002b:
            r0 = 0
            return r0
        L_0x002e:
            r2 = r18
            r3 = r25
            android.text.Spannable r0 = getOrCreateSpannableForText(r2, r0, r3)
        L_0x0036:
            java.lang.String r2 = "textBreakStrategy"
            java.lang.String r2 = r1.getString(r2)
            int r7 = com.facebook.react.views.text.TextAttributeProps.getTextBreakStrategy(r2)
            java.lang.String r2 = "includeFontPadding"
            boolean r3 = r1.hasKey(r2)
            r11 = 1
            if (r3 == 0) goto L_0x004f
            boolean r2 = r1.getBoolean(r2)
            r6 = r2
            goto L_0x0050
        L_0x004f:
            r6 = r11
        L_0x0050:
            java.lang.String r2 = "android_hyphenationFrequency"
            java.lang.String r2 = r1.getString(r2)
            int r8 = com.facebook.react.views.text.TextAttributeProps.getHyphenationFrequency(r2)
            if (r0 == 0) goto L_0x01d8
            android.text.TextPaint r2 = sTextPaintInstance
            android.text.BoringLayout$Metrics r3 = android.text.BoringLayout.isBoring(r0, r2)
            r2 = r0
            r4 = r21
            r5 = r22
            android.text.Layout r2 = createLayout(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r3 = "maximumNumberOfLines"
            boolean r4 = r1.hasKey(r3)
            r5 = -1
            if (r4 == 0) goto L_0x0079
            int r1 = r1.getInt(r3)
            goto L_0x007a
        L_0x0079:
            r1 = r5
        L_0x007a:
            if (r1 == r5) goto L_0x0088
            if (r1 != 0) goto L_0x007f
            goto L_0x0088
        L_0x007f:
            int r3 = r2.getLineCount()
            int r1 = java.lang.Math.min(r1, r3)
            goto L_0x008c
        L_0x0088:
            int r1 = r2.getLineCount()
        L_0x008c:
            com.facebook.yoga.YogaMeasureMode r3 = com.facebook.yoga.YogaMeasureMode.EXACTLY
            r4 = 10
            if (r9 != r3) goto L_0x0093
            goto L_0x00c6
        L_0x0093:
            r3 = 0
            r7 = 0
        L_0x0095:
            if (r7 >= r1) goto L_0x00be
            int r8 = r0.length()
            if (r8 <= 0) goto L_0x00aa
            int r8 = r2.getLineEnd(r7)
            int r8 = r8 - r11
            char r8 = r0.charAt(r8)
            if (r8 != r4) goto L_0x00aa
            r8 = r11
            goto L_0x00ab
        L_0x00aa:
            r8 = 0
        L_0x00ab:
            if (r8 == 0) goto L_0x00b2
            float r8 = r2.getLineMax(r7)
            goto L_0x00b6
        L_0x00b2:
            float r8 = r2.getLineWidth(r7)
        L_0x00b6:
            int r12 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r12 <= 0) goto L_0x00bb
            r3 = r8
        L_0x00bb:
            int r7 = r7 + 1
            goto L_0x0095
        L_0x00be:
            com.facebook.yoga.YogaMeasureMode r7 = com.facebook.yoga.YogaMeasureMode.AT_MOST
            if (r9 != r7) goto L_0x00c8
            int r7 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r7 <= 0) goto L_0x00c8
        L_0x00c6:
            r3 = r21
        L_0x00c8:
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 29
            if (r7 <= r8) goto L_0x00d4
            double r7 = (double) r3
            double r7 = java.lang.Math.ceil(r7)
            float r3 = (float) r7
        L_0x00d4:
            com.facebook.yoga.YogaMeasureMode r7 = com.facebook.yoga.YogaMeasureMode.EXACTLY
            if (r10 == r7) goto L_0x00e6
            int r1 = r1 - r11
            int r1 = r2.getLineBottom(r1)
            float r1 = (float) r1
            com.facebook.yoga.YogaMeasureMode r7 = com.facebook.yoga.YogaMeasureMode.AT_MOST
            if (r10 != r7) goto L_0x00e8
            int r7 = (r1 > r23 ? 1 : (r1 == r23 ? 0 : -1))
            if (r7 <= 0) goto L_0x00e8
        L_0x00e6:
            r1 = r23
        L_0x00e8:
            r7 = 0
            r8 = 0
        L_0x00ea:
            int r9 = r0.length()
            if (r7 >= r9) goto L_0x01cb
            int r9 = r0.length()
            java.lang.Class<com.facebook.react.views.text.TextInlineViewPlaceholderSpan> r10 = com.facebook.react.views.text.TextInlineViewPlaceholderSpan.class
            int r9 = r0.nextSpanTransition(r7, r9, r10)
            java.lang.Object[] r7 = r0.getSpans(r7, r9, r10)
            com.facebook.react.views.text.TextInlineViewPlaceholderSpan[] r7 = (com.facebook.react.views.text.TextInlineViewPlaceholderSpan[]) r7
            int r10 = r7.length
            r12 = 0
        L_0x0102:
            if (r12 >= r10) goto L_0x01c8
            r13 = r7[r12]
            int r14 = r0.getSpanStart(r13)
            int r15 = r2.getLineForOffset(r14)
            int r16 = r2.getEllipsisCount(r15)
            if (r16 <= 0) goto L_0x0117
            r16 = r11
            goto L_0x0119
        L_0x0117:
            r16 = 0
        L_0x0119:
            if (r16 == 0) goto L_0x0132
            int r16 = r2.getLineStart(r15)
            int r17 = r2.getEllipsisStart(r15)
            int r6 = r16 + r17
            if (r14 < r6) goto L_0x0132
            int r6 = r2.getLineEnd(r15)
            if (r14 < r6) goto L_0x012e
            goto L_0x0132
        L_0x012e:
            r5 = r4
            r6 = r11
            goto L_0x01c1
        L_0x0132:
            int r6 = r13.getWidth()
            float r6 = (float) r6
            int r13 = r13.getHeight()
            float r13 = (float) r13
            boolean r4 = r2.isRtlCharAt(r14)
            int r11 = r2.getParagraphDirection(r15)
            if (r11 != r5) goto L_0x0148
            r11 = 1
            goto L_0x0149
        L_0x0148:
            r11 = 0
        L_0x0149:
            int r16 = r0.length()
            r17 = 1
            int r5 = r16 + -1
            if (r14 != r5) goto L_0x0184
            int r4 = r0.length()
            if (r4 <= 0) goto L_0x016a
            int r4 = r2.getLineEnd(r15)
            int r4 = r4 + -1
            char r4 = r0.charAt(r4)
            r5 = 10
            if (r4 != r5) goto L_0x016c
            r17 = 1
            goto L_0x016e
        L_0x016a:
            r5 = 10
        L_0x016c:
            r17 = 0
        L_0x016e:
            if (r17 == 0) goto L_0x0175
            float r4 = r2.getLineMax(r15)
            goto L_0x0179
        L_0x0175:
            float r4 = r2.getLineWidth(r15)
        L_0x0179:
            if (r11 == 0) goto L_0x017e
            float r4 = r3 - r4
            goto L_0x01a9
        L_0x017e:
            float r4 = r2.getLineRight(r15)
            float r4 = r4 - r6
            goto L_0x01a9
        L_0x0184:
            r5 = 10
            if (r11 != r4) goto L_0x018b
            r17 = 1
            goto L_0x018d
        L_0x018b:
            r17 = 0
        L_0x018d:
            if (r17 == 0) goto L_0x0194
            float r14 = r2.getPrimaryHorizontal(r14)
            goto L_0x0198
        L_0x0194:
            float r14 = r2.getSecondaryHorizontal(r14)
        L_0x0198:
            if (r11 == 0) goto L_0x01a2
            float r11 = r2.getLineRight(r15)
            float r11 = r11 - r14
            float r11 = r3 - r11
            goto L_0x01a3
        L_0x01a2:
            r11 = r14
        L_0x01a3:
            if (r4 == 0) goto L_0x01a8
            float r4 = r11 - r6
            goto L_0x01a9
        L_0x01a8:
            r4 = r11
        L_0x01a9:
            int r6 = r2.getLineBaseline(r15)
            float r6 = (float) r6
            float r6 = r6 - r13
            int r11 = r8 * 2
            float r6 = com.facebook.react.uimanager.PixelUtil.toDIPFromPixel(r6)
            r26[r11] = r6
            r6 = 1
            int r11 = r11 + r6
            float r4 = com.facebook.react.uimanager.PixelUtil.toDIPFromPixel(r4)
            r26[r11] = r4
            int r8 = r8 + 1
        L_0x01c1:
            int r12 = r12 + 1
            r4 = r5
            r11 = r6
            r5 = -1
            goto L_0x0102
        L_0x01c8:
            r7 = r9
            goto L_0x00ea
        L_0x01cb:
            float r0 = com.facebook.react.uimanager.PixelUtil.toDIPFromPixel(r3)
            float r1 = com.facebook.react.uimanager.PixelUtil.toDIPFromPixel(r1)
            long r0 = com.facebook.yoga.YogaMeasureOutput.make((float) r0, (float) r1)
            return r0
        L_0x01d8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Spannable element has not been prepared in onBeforeLayout"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.TextLayoutManager.measureText(android.content.Context, com.facebook.react.bridge.ReadableMap, com.facebook.react.bridge.ReadableMap, float, com.facebook.yoga.YogaMeasureMode, float, com.facebook.yoga.YogaMeasureMode, com.facebook.react.views.text.ReactTextViewManagerCallback, float[]):long");
    }

    public static WritableArray measureLines(Context context, ReadableMap readableMap, ReadableMap readableMap2, float f) {
        Spannable orCreateSpannableForText = getOrCreateSpannableForText(context, readableMap, (ReactTextViewManagerCallback) null);
        TextPaint textPaint = sTextPaintInstance;
        return FontMetricsUtil.getFontMetrics(orCreateSpannableForText, createLayout(orCreateSpannableForText, BoringLayout.isBoring(orCreateSpannableForText, textPaint), f, YogaMeasureMode.EXACTLY, readableMap2.hasKey("includeFontPadding") ? readableMap2.getBoolean("includeFontPadding") : true, TextAttributeProps.getTextBreakStrategy(readableMap2.getString("textBreakStrategy")), TextAttributeProps.getTextBreakStrategy(readableMap2.getString("android_hyphenationFrequency"))), textPaint, context);
    }
}
