package com.ibitcy.react_native_hole_view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.TouchEvent;
import com.facebook.react.uimanager.events.TouchEventCoalescingKeyHelper;
import com.facebook.react.uimanager.events.TouchEventType;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNHoleView.kt */
public final class RNHoleView extends ReactViewGroup {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final RectEvaluator sRectEvaluator = new RectEvaluator();
    private Animation animation;
    private final ArrayList mHoles = new ArrayList();
    private final Paint mHolesPaint;
    private Path mHolesPath;
    private Function0 onAnimationFinished;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RNHoleView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayerType(2, (Paint) null);
        Paint paint = new Paint();
        this.mHolesPaint = paint;
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* compiled from: RNHoleView.kt */
    public static final class Companion {

        /* compiled from: RNHoleView.kt */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            static {
                /*
                    com.ibitcy.react_native_hole_view.RNHoleView$EAnimationTimingFunction[] r0 = com.ibitcy.react_native_hole_view.RNHoleView.EAnimationTimingFunction.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.ibitcy.react_native_hole_view.RNHoleView$EAnimationTimingFunction r1 = com.ibitcy.react_native_hole_view.RNHoleView.EAnimationTimingFunction.LINEAR     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.ibitcy.react_native_hole_view.RNHoleView$EAnimationTimingFunction r1 = com.ibitcy.react_native_hole_view.RNHoleView.EAnimationTimingFunction.EASE_IN     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.ibitcy.react_native_hole_view.RNHoleView$EAnimationTimingFunction r1 = com.ibitcy.react_native_hole_view.RNHoleView.EAnimationTimingFunction.EASE_OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.ibitcy.react_native_hole_view.RNHoleView$EAnimationTimingFunction r1 = com.ibitcy.react_native_hole_view.RNHoleView.EAnimationTimingFunction.EASE_IN_OUT     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    $EnumSwitchMapping$0 = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ibitcy.react_native_hole_view.RNHoleView.Companion.WhenMappings.<clinit>():void");
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Interpolator getAnimationInterpolator(EAnimationTimingFunction eAnimationTimingFunction) {
            int i = WhenMappings.$EnumSwitchMapping$0[eAnimationTimingFunction.ordinal()];
            if (i == 1) {
                return new LinearInterpolator();
            }
            if (i == 2) {
                return new AccelerateInterpolator();
            }
            if (i == 3) {
                return new DecelerateInterpolator();
            }
            if (i == 4) {
                return new AccelerateDecelerateInterpolator();
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: RNHoleView.kt */
    public static final class Hole {
        private int borderBottomLeftRadius;
        private int borderBottomRightRadius;
        private int borderTopLeftRadius;
        private int borderTopRightRadius;
        private int height;
        private Rect rect;
        private int width;
        private int x;
        private int y;

        public Hole(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Rect rect2) {
            this.x = i;
            this.y = i2;
            this.width = i3;
            this.height = i4;
            this.borderTopLeftRadius = i5;
            this.borderTopRightRadius = i6;
            this.borderBottomLeftRadius = i7;
            this.borderBottomRightRadius = i8;
            this.rect = rect2;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ Hole(int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21, android.graphics.Rect r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
            /*
                r13 = this;
                r0 = r23
                r1 = r0 & 16
                r2 = 0
                if (r1 == 0) goto L_0x0009
                r8 = r2
                goto L_0x000b
            L_0x0009:
                r8 = r18
            L_0x000b:
                r1 = r0 & 32
                if (r1 == 0) goto L_0x0011
                r9 = r2
                goto L_0x0013
            L_0x0011:
                r9 = r19
            L_0x0013:
                r1 = r0 & 64
                if (r1 == 0) goto L_0x0019
                r10 = r2
                goto L_0x001b
            L_0x0019:
                r10 = r20
            L_0x001b:
                r1 = r0 & 128(0x80, float:1.794E-43)
                if (r1 == 0) goto L_0x0021
                r11 = r2
                goto L_0x0023
            L_0x0021:
                r11 = r21
            L_0x0023:
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L_0x002a
                r0 = 0
                r12 = r0
                goto L_0x002c
            L_0x002a:
                r12 = r22
            L_0x002c:
                r3 = r13
                r4 = r14
                r5 = r15
                r6 = r16
                r7 = r17
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ibitcy.react_native_hole_view.RNHoleView.Hole.<init>(int, int, int, int, int, int, int, int, android.graphics.Rect, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getBorderTopLeftRadius() {
            return this.borderTopLeftRadius;
        }

        public final int getBorderTopRightRadius() {
            return this.borderTopRightRadius;
        }

        public final int getBorderBottomLeftRadius() {
            return this.borderBottomLeftRadius;
        }

        public final int getBorderBottomRightRadius() {
            return this.borderBottomRightRadius;
        }

        public final void setRect(Rect rect2) {
            this.rect = rect2;
        }
    }

    /* compiled from: RNHoleView.kt */
    public static final class Animation {
        private long duration;
        private EAnimationTimingFunction timingFunction;

        public Animation(long j, EAnimationTimingFunction eAnimationTimingFunction) {
            Intrinsics.checkNotNullParameter(eAnimationTimingFunction, "timingFunction");
            this.duration = j;
            this.timingFunction = eAnimationTimingFunction;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final EAnimationTimingFunction getTimingFunction() {
            return this.timingFunction;
        }
    }

    /* compiled from: RNHoleView.kt */
    public enum EAnimationTimingFunction {
        LINEAR("LINEAR"),
        EASE_IN("EASE_IN"),
        EASE_OUT("EASE_OUT"),
        EASE_IN_OUT("EASE_IN_OUT");
        
        private final String type;

        private EAnimationTimingFunction(String str) {
            this.type = str;
        }

        static {
            EAnimationTimingFunction[] $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final Animation getAnimation() {
        return this.animation;
    }

    public final void setAnimation(Animation animation2) {
        this.animation = animation2;
    }

    public final Function0 getOnAnimationFinished() {
        return this.onAnimationFinished;
    }

    public final void setOnAnimationFinished(Function0 function0) {
        this.onAnimationFinished = function0;
    }

    public final void setHoles(List<Hole> list) {
        List<Hole> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "holes");
        this.mHolesPath = new Path();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T next : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Hole hole = (Hole) next;
            float[] fArr = {(float) hole.getBorderTopLeftRadius(), (float) hole.getBorderTopLeftRadius(), (float) hole.getBorderTopRightRadius(), (float) hole.getBorderTopRightRadius(), (float) hole.getBorderBottomRightRadius(), (float) hole.getBorderBottomRightRadius(), (float) hole.getBorderBottomLeftRadius(), (float) hole.getBorderBottomLeftRadius()};
            Rect rect = new Rect(hole.getX(), hole.getY(), hole.getWidth() + hole.getX(), hole.getHeight() + hole.getY());
            if (!(true ^ this.mHoles.isEmpty()) || this.animation == null) {
                Path path = this.mHolesPath;
                Intrinsics.checkNotNull(path);
                path.addRoundRect(new RectF((float) hole.getX(), (float) hole.getY(), ((float) hole.getWidth()) + ((float) hole.getX()), ((float) hole.getHeight()) + ((float) hole.getY())), fArr, Path.Direction.CW);
                postInvalidate();
            } else {
                Rect rect2 = null;
                Hole hole2 = i < this.mHoles.size() ? (Hole) this.mHoles.get(i) : null;
                if (hole2 != null) {
                    rect2 = new Rect(hole2.getX(), hole2.getY(), hole2.getWidth() + hole2.getX(), hole2.getHeight() + hole2.getY());
                }
                if (rect2 != null) {
                    hole.setRect(rect2);
                    ObjectAnimator ofObject = ObjectAnimator.ofObject(hole, "rect", sRectEvaluator, new Object[]{rect2, rect});
                    Intrinsics.checkNotNullExpressionValue(ofObject, "ofObject(...)");
                    Companion companion = Companion;
                    Animation animation2 = this.animation;
                    Intrinsics.checkNotNull(animation2);
                    ofObject.setInterpolator(companion.getAnimationInterpolator(animation2.getTimingFunction()));
                    ofObject.addUpdateListener(new RNHoleView$$ExternalSyntheticLambda0(i, this, fArr));
                    arrayList.add(ofObject);
                } else {
                    Path path2 = this.mHolesPath;
                    Intrinsics.checkNotNull(path2);
                    path2.addRoundRect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, fArr, Path.Direction.CW);
                    postInvalidate();
                }
            }
            i = i2;
        }
        if (!arrayList.isEmpty()) {
            AnimatorSet animatorSet = new AnimatorSet();
            Animation animation3 = this.animation;
            Intrinsics.checkNotNull(animation3);
            animatorSet.setDuration(animation3.getDuration());
            animatorSet.playTogether(arrayList);
            animatorSet.addListener(new RNHoleView$setHoles$2(this));
            animatorSet.start();
        }
        this.mHoles.clear();
        this.mHoles.addAll(list2);
    }

    /* access modifiers changed from: private */
    public static final void setHoles$lambda$1$lambda$0(int i, RNHoleView rNHoleView, float[] fArr, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(rNHoleView, "this$0");
        Intrinsics.checkNotNullParameter(fArr, "$radii");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Rect");
        Rect rect = (Rect) animatedValue;
        if (i == 0) {
            rNHoleView.mHolesPath = new Path();
        }
        Path path = rNHoleView.mHolesPath;
        Intrinsics.checkNotNull(path);
        path.addRoundRect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, fArr, Path.Direction.CW);
        rNHoleView.postInvalidate();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Path path = this.mHolesPath;
        if (path != null) {
            Intrinsics.checkNotNull(path);
            canvas.drawPath(path, this.mHolesPaint);
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        Path path = this.mHolesPath;
        if (path != null) {
            Intrinsics.checkNotNull(path);
            canvas.drawPath(path, this.mHolesPaint);
        }
    }

    private final boolean isTouchInsideHole(int i, int i2) {
        if (this.mHolesPath == null) {
            return false;
        }
        Region region = new Region();
        RectF rectF = new RectF();
        Path path = this.mHolesPath;
        Intrinsics.checkNotNull(path);
        path.computeBounds(rectF, true);
        Rect rect = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        Path path2 = this.mHolesPath;
        Intrinsics.checkNotNull(path2);
        region.setPath(path2, new Region(rect));
        return region.contains(i, i2);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        boolean isTouchInsideHole = isTouchInsideHole((int) motionEvent.getX(), (int) motionEvent.getY());
        if (isTouchInsideHole) {
            return false;
        }
        return !isTouchInsideHole;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        super.onInterceptTouchEvent(motionEvent);
        return isTouchInsideHole((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        boolean isTouchInsideHole = isTouchInsideHole((int) motionEvent.getX(), (int) motionEvent.getY());
        if (isTouchInsideHole) {
            passTouchEventToViewAndChildren(getRoot(), motionEvent);
        }
        return !isTouchInsideHole;
    }

    private final ViewGroup getRoot() {
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) parent;
    }

    private final void passTouchEventToViewAndChildren(ViewGroup viewGroup, MotionEvent motionEvent) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getId() > 0) {
                Intrinsics.checkNotNull(childAt);
                if (isViewInsideTouch(motionEvent, childAt) && childAt.getVisibility() == 0) {
                    try {
                        Context context = getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, childAt.getId());
                        Intrinsics.checkNotNull(eventDispatcherForReactTag);
                        eventDispatcherForReactTag.dispatchEvent(TouchEvent.obtain(UIManagerHelper.getSurfaceId(childAt), childAt.getId(), TouchEventType.START, motionEvent, motionEvent.getEventTime(), motionEvent.getX(), motionEvent.getY(), new TouchEventCoalescingKeyHelper()));
                    } catch (Exception unused) {
                    }
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) childAt;
                        if (viewGroup2.getChildCount() > 0) {
                            passTouchEventToViewAndChildren(viewGroup2, motionEvent);
                        }
                    }
                }
            }
        }
    }

    private final boolean isViewInsideTouch(MotionEvent motionEvent, View view) {
        Region region = new Region();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        region.set(new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
        return region.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }
}
