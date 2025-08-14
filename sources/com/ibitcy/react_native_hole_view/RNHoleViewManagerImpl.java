package com.ibitcy.react_native_hole_view;

import android.content.res.Resources;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.ibitcy.react_native_hole_view.RNHoleView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNHoleViewManagerImpl.kt */
public final class RNHoleViewManagerImpl {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final ReactApplicationContext reactContext;

    /* compiled from: RNHoleViewManagerImpl.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RNHoleViewManagerImpl(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    public final void setAnimation(RNHoleView rNHoleView, ReadableMap readableMap) {
        RNHoleView.EAnimationTimingFunction eAnimationTimingFunction;
        Intrinsics.checkNotNullParameter(rNHoleView, "view");
        if (readableMap != null) {
            long j = readableMap.hasKey("duration") ? (long) readableMap.getDouble("duration") : 1000;
            if (readableMap.hasKey("timingFunction")) {
                String string = readableMap.getString("timingFunction");
                Intrinsics.checkNotNull(string);
                eAnimationTimingFunction = RNHoleView.EAnimationTimingFunction.valueOf(string);
            } else {
                eAnimationTimingFunction = null;
            }
            if (eAnimationTimingFunction != null) {
                rNHoleView.setAnimation(new RNHoleView.Animation(j, eAnimationTimingFunction));
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0081 A[Catch:{ Exception -> 0x007f }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0090 A[Catch:{ Exception -> 0x008e }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00a1 A[SYNTHETIC, Splitter:B:44:0x00a1] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00b6 A[SYNTHETIC, Splitter:B:54:0x00b6] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00d1 A[SYNTHETIC, Splitter:B:68:0x00d1] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00e8 A[Catch:{ Exception -> 0x00ef }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00ea A[Catch:{ Exception -> 0x00ef }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x00fd A[Catch:{ Exception -> 0x0104 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x00fe A[Catch:{ Exception -> 0x0104 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0120  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setHoles(com.ibitcy.react_native_hole_view.RNHoleView r23, com.facebook.react.bridge.ReadableArray r24) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            java.lang.String r3 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            if (r2 == 0) goto L_0x013d
            int r3 = r24.size()
            if (r3 != 0) goto L_0x0016
            goto L_0x013d
        L_0x0016:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r24.size()
            r6 = 0
        L_0x0020:
            if (r6 >= r4) goto L_0x013a
            com.facebook.react.bridge.ReadableMap r7 = r2.getMap(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.String r8 = "x"
            int r8 = r7.getInt(r8)
            int r10 = r0.dpToPx(r8)
            java.lang.String r8 = "y"
            int r8 = r7.getInt(r8)
            int r11 = r0.dpToPx(r8)
            java.lang.String r8 = "width"
            int r8 = r7.getInt(r8)
            int r12 = r0.dpToPx(r8)
            java.lang.String r8 = "height"
            int r8 = r7.getInt(r8)
            int r13 = r0.dpToPx(r8)
            java.lang.String r8 = "isRTL"
            boolean r8 = r7.getBoolean(r8)     // Catch:{ Exception -> 0x005b }
            goto L_0x005c
        L_0x005b:
            r8 = 0
        L_0x005c:
            java.lang.String r9 = "borderRadius"
            int r9 = r7.getInt(r9)     // Catch:{ Exception -> 0x0067 }
            int r9 = r0.dpToPx(r9)     // Catch:{ Exception -> 0x0067 }
            goto L_0x0068
        L_0x0067:
            r9 = 0
        L_0x0068:
            r14 = -1
            java.lang.String r15 = "borderTopLeftRadius"
            int r15 = r7.getInt(r15)     // Catch:{ Exception -> 0x0071 }
            if (r15 != r14) goto L_0x0073
        L_0x0071:
            r15 = r9
            goto L_0x0077
        L_0x0073:
            int r15 = r0.dpToPx(r15)     // Catch:{ Exception -> 0x0071 }
        L_0x0077:
            java.lang.String r5 = "borderTopRightRadius"
            int r5 = r7.getInt(r5)     // Catch:{ Exception -> 0x007f }
            if (r5 != r14) goto L_0x0081
        L_0x007f:
            r5 = r9
            goto L_0x0085
        L_0x0081:
            int r5 = r0.dpToPx(r5)     // Catch:{ Exception -> 0x007f }
        L_0x0085:
            java.lang.String r14 = "borderBottomLeftRadius"
            int r14 = r7.getInt(r14)     // Catch:{ Exception -> 0x008e }
            r2 = -1
            if (r14 != r2) goto L_0x0090
        L_0x008e:
            r2 = r9
            goto L_0x0094
        L_0x0090:
            int r2 = r0.dpToPx(r14)     // Catch:{ Exception -> 0x008e }
        L_0x0094:
            java.lang.String r14 = "borderBottomRightRadius"
            int r14 = r7.getInt(r14)     // Catch:{ Exception -> 0x00a6 }
            r17 = r2
            r2 = -1
            if (r14 != r2) goto L_0x00a1
        L_0x009f:
            r2 = r9
            goto L_0x00a9
        L_0x00a1:
            int r2 = r0.dpToPx(r14)     // Catch:{ Exception -> 0x009f }
            goto L_0x00a9
        L_0x00a6:
            r17 = r2
            goto L_0x009f
        L_0x00a9:
            java.lang.String r14 = "borderBottomStartRadius"
            int r14 = r7.getInt(r14)     // Catch:{ Exception -> 0x00bb }
            r18 = r2
            r2 = -1
            if (r14 != r2) goto L_0x00b6
            r2 = r9
            goto L_0x00c4
        L_0x00b6:
            int r2 = r0.dpToPx(r14)     // Catch:{ Exception -> 0x00bd }
            goto L_0x00c4
        L_0x00bb:
            r18 = r2
        L_0x00bd:
            if (r8 == 0) goto L_0x00c2
            r2 = r18
            goto L_0x00c4
        L_0x00c2:
            r2 = r17
        L_0x00c4:
            java.lang.String r14 = "borderBottomEndRadius"
            int r14 = r7.getInt(r14)     // Catch:{ Exception -> 0x00d8 }
            r21 = r4
            r4 = -1
            if (r14 != r4) goto L_0x00d1
            r4 = r9
            goto L_0x00d5
        L_0x00d1:
            int r4 = r0.dpToPx(r14)     // Catch:{ Exception -> 0x00da }
        L_0x00d5:
            r17 = r4
            goto L_0x00df
        L_0x00d8:
            r21 = r4
        L_0x00da:
            if (r8 == 0) goto L_0x00dd
            goto L_0x00df
        L_0x00dd:
            r17 = r18
        L_0x00df:
            java.lang.String r4 = "borderTopStartRadius"
            int r4 = r7.getInt(r4)     // Catch:{ Exception -> 0x00ef }
            r14 = -1
            if (r4 != r14) goto L_0x00ea
            r4 = r9
            goto L_0x00f4
        L_0x00ea:
            int r4 = r0.dpToPx(r4)     // Catch:{ Exception -> 0x00ef }
            goto L_0x00f4
        L_0x00ef:
            if (r8 == 0) goto L_0x00f3
            r4 = r5
            goto L_0x00f4
        L_0x00f3:
            r4 = r15
        L_0x00f4:
            java.lang.String r14 = "borderTopEndRadius"
            int r7 = r7.getInt(r14)     // Catch:{ Exception -> 0x0104 }
            r14 = -1
            if (r7 != r14) goto L_0x00fe
            goto L_0x0102
        L_0x00fe:
            int r9 = r0.dpToPx(r7)     // Catch:{ Exception -> 0x0104 }
        L_0x0102:
            r15 = r9
            goto L_0x0108
        L_0x0104:
            if (r8 == 0) goto L_0x0107
            goto L_0x0108
        L_0x0107:
            r15 = r5
        L_0x0108:
            if (r8 == 0) goto L_0x0120
            com.ibitcy.react_native_hole_view.RNHoleView$Hole r5 = new com.ibitcy.react_native_hole_view.RNHoleView$Hole
            r18 = 0
            r19 = 256(0x100, float:3.59E-43)
            r20 = 0
            r9 = r5
            r14 = r15
            r15 = r4
            r16 = r17
            r17 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3.add(r5)
            goto L_0x0132
        L_0x0120:
            com.ibitcy.react_native_hole_view.RNHoleView$Hole r5 = new com.ibitcy.react_native_hole_view.RNHoleView$Hole
            r18 = 0
            r19 = 256(0x100, float:3.59E-43)
            r20 = 0
            r9 = r5
            r14 = r4
            r16 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3.add(r5)
        L_0x0132:
            int r6 = r6 + 1
            r2 = r24
            r4 = r21
            goto L_0x0020
        L_0x013a:
            r1.setHoles(r3)
        L_0x013d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibitcy.react_native_hole_view.RNHoleViewManagerImpl.setHoles(com.ibitcy.react_native_hole_view.RNHoleView, com.facebook.react.bridge.ReadableArray):void");
    }

    private final int dpToPx(int i) {
        return MathKt__MathJVMKt.roundToInt(((float) i) * (((float) Resources.getSystem().getDisplayMetrics().densityDpi) / 160.0f));
    }
}
