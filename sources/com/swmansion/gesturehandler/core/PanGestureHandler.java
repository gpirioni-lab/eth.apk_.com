package com.swmansion.gesturehandler.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PanGestureHandler.kt */
public final class PanGestureHandler extends GestureHandler {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private long activateAfterLongPress;
    private final Runnable activateDelayed = new PanGestureHandler$$ExternalSyntheticLambda0(this);
    private float activeOffsetXEnd = Float.MIN_VALUE;
    private float activeOffsetXStart = Float.MAX_VALUE;
    private float activeOffsetYEnd = Float.MIN_VALUE;
    private float activeOffsetYStart = Float.MAX_VALUE;
    private boolean averageTouches;
    private final float defaultMinDistSq;
    private float failOffsetXEnd = Float.MAX_VALUE;
    private float failOffsetXStart = Float.MIN_VALUE;
    private float failOffsetYEnd = Float.MAX_VALUE;
    private float failOffsetYStart = Float.MIN_VALUE;
    private Handler handler;
    private float lastX;
    private float lastY;
    private int maxPointers = 10;
    private float minDistSq = Float.MIN_VALUE;
    private int minPointers = 1;
    private float minVelocitySq = Float.MAX_VALUE;
    private float minVelocityX = Float.MAX_VALUE;
    private float minVelocityY = Float.MAX_VALUE;
    private float offsetX;
    private float offsetY;
    private float startX;
    private float startY;
    private VelocityTracker velocityTracker;
    private float velocityX;
    private float velocityY;

    public PanGestureHandler(Context context) {
        Intrinsics.checkNotNull(context);
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        float f = (float) (scaledTouchSlop * scaledTouchSlop);
        this.defaultMinDistSq = f;
        this.minDistSq = f;
    }

    public final float getVelocityX() {
        return this.velocityX;
    }

    public final float getVelocityY() {
        return this.velocityY;
    }

    public final float getTranslationX() {
        return (this.lastX - this.startX) + this.offsetX;
    }

    public final float getTranslationY() {
        return (this.lastY - this.startY) + this.offsetY;
    }

    /* access modifiers changed from: private */
    public static final void activateDelayed$lambda$0(PanGestureHandler panGestureHandler) {
        Intrinsics.checkNotNullParameter(panGestureHandler, "this$0");
        panGestureHandler.activate();
    }

    public void resetConfig() {
        super.resetConfig();
        this.activeOffsetXStart = Float.MAX_VALUE;
        this.activeOffsetXEnd = Float.MIN_VALUE;
        this.failOffsetXStart = Float.MIN_VALUE;
        this.failOffsetXEnd = Float.MAX_VALUE;
        this.activeOffsetYStart = Float.MAX_VALUE;
        this.activeOffsetYEnd = Float.MIN_VALUE;
        this.failOffsetYStart = Float.MIN_VALUE;
        this.failOffsetYEnd = Float.MAX_VALUE;
        this.minVelocityX = Float.MAX_VALUE;
        this.minVelocityY = Float.MAX_VALUE;
        this.minVelocitySq = Float.MAX_VALUE;
        this.minDistSq = this.defaultMinDistSq;
        this.minPointers = 1;
        this.maxPointers = 10;
        this.activateAfterLongPress = 0;
        this.averageTouches = false;
    }

    public final PanGestureHandler setActiveOffsetXStart(float f) {
        this.activeOffsetXStart = f;
        return this;
    }

    public final PanGestureHandler setActiveOffsetXEnd(float f) {
        this.activeOffsetXEnd = f;
        return this;
    }

    public final PanGestureHandler setFailOffsetXStart(float f) {
        this.failOffsetXStart = f;
        return this;
    }

    public final PanGestureHandler setFailOffsetXEnd(float f) {
        this.failOffsetXEnd = f;
        return this;
    }

    public final PanGestureHandler setActiveOffsetYStart(float f) {
        this.activeOffsetYStart = f;
        return this;
    }

    public final PanGestureHandler setActiveOffsetYEnd(float f) {
        this.activeOffsetYEnd = f;
        return this;
    }

    public final PanGestureHandler setFailOffsetYStart(float f) {
        this.failOffsetYStart = f;
        return this;
    }

    public final PanGestureHandler setFailOffsetYEnd(float f) {
        this.failOffsetYEnd = f;
        return this;
    }

    public final PanGestureHandler setMinDist(float f) {
        this.minDistSq = f * f;
        return this;
    }

    public final PanGestureHandler setMinPointers(int i) {
        this.minPointers = i;
        return this;
    }

    public final PanGestureHandler setMaxPointers(int i) {
        this.maxPointers = i;
        return this;
    }

    public final PanGestureHandler setAverageTouches(boolean z) {
        this.averageTouches = z;
        return this;
    }

    public final PanGestureHandler setActivateAfterLongPress(long j) {
        this.activateAfterLongPress = j;
        return this;
    }

    public final PanGestureHandler setMinVelocity(float f) {
        this.minVelocitySq = f * f;
        return this;
    }

    public final PanGestureHandler setMinVelocityX(float f) {
        this.minVelocityX = f;
        return this;
    }

    public final PanGestureHandler setMinVelocityY(float f) {
        this.minVelocityY = f;
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:56:0x008a, code lost:
        if ((0.0f <= r1 && r1 <= r0) != false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00ad, code lost:
        if ((0.0f <= r3 && r3 <= r0) != false) goto L_0x00af;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean shouldActivate() {
        /*
            r8 = this;
            float r0 = r8.lastX
            float r1 = r8.startX
            float r0 = r0 - r1
            float r1 = r8.offsetX
            float r0 = r0 + r1
            float r1 = r8.activeOffsetXStart
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L_0x0015
            r3 = r5
            goto L_0x0016
        L_0x0015:
            r3 = r4
        L_0x0016:
            if (r3 != 0) goto L_0x001d
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x001d
            return r5
        L_0x001d:
            float r1 = r8.activeOffsetXEnd
            r3 = 1
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 != 0) goto L_0x0026
            r6 = r5
            goto L_0x0027
        L_0x0026:
            r6 = r4
        L_0x0027:
            if (r6 != 0) goto L_0x002e
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x002e
            return r5
        L_0x002e:
            float r1 = r8.lastY
            float r6 = r8.startY
            float r1 = r1 - r6
            float r6 = r8.offsetY
            float r1 = r1 + r6
            float r6 = r8.activeOffsetYStart
            int r7 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r7 != 0) goto L_0x003e
            r7 = r5
            goto L_0x003f
        L_0x003e:
            r7 = r4
        L_0x003f:
            if (r7 != 0) goto L_0x0046
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x0046
            return r5
        L_0x0046:
            float r6 = r8.activeOffsetYEnd
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x004e
            r3 = r5
            goto L_0x004f
        L_0x004e:
            r3 = r4
        L_0x004f:
            if (r3 != 0) goto L_0x0056
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 <= 0) goto L_0x0056
            return r5
        L_0x0056:
            float r0 = r0 * r0
            float r1 = r1 * r1
            float r0 = r0 + r1
            float r1 = r8.minDistSq
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 != 0) goto L_0x0061
            r3 = r5
            goto L_0x0062
        L_0x0061:
            r3 = r4
        L_0x0062:
            if (r3 != 0) goto L_0x0069
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L_0x0069
            return r5
        L_0x0069:
            float r0 = r8.velocityX
            float r1 = r8.minVelocityX
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 != 0) goto L_0x0073
            r3 = r5
            goto L_0x0074
        L_0x0073:
            r3 = r4
        L_0x0074:
            r6 = 0
            if (r3 != 0) goto L_0x008d
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 >= 0) goto L_0x007f
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x008c
        L_0x007f:
            int r3 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r3 > 0) goto L_0x0089
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 > 0) goto L_0x0089
            r1 = r5
            goto L_0x008a
        L_0x0089:
            r1 = r4
        L_0x008a:
            if (r1 == 0) goto L_0x008d
        L_0x008c:
            return r5
        L_0x008d:
            float r1 = r8.velocityY
            float r3 = r8.minVelocityY
            int r7 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r7 != 0) goto L_0x0097
            r7 = r5
            goto L_0x0098
        L_0x0097:
            r7 = r4
        L_0x0098:
            if (r7 != 0) goto L_0x00b0
            int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r7 >= 0) goto L_0x00a2
            int r7 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r7 <= 0) goto L_0x00af
        L_0x00a2:
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 > 0) goto L_0x00ac
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 > 0) goto L_0x00ac
            r3 = r5
            goto L_0x00ad
        L_0x00ac:
            r3 = r4
        L_0x00ad:
            if (r3 == 0) goto L_0x00b0
        L_0x00af:
            return r5
        L_0x00b0:
            float r0 = r0 * r0
            float r1 = r1 * r1
            float r0 = r0 + r1
            float r1 = r8.minVelocitySq
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x00bb
            r2 = r5
            goto L_0x00bc
        L_0x00bb:
            r2 = r4
        L_0x00bc:
            if (r2 != 0) goto L_0x00c3
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L_0x00c3
            r4 = r5
        L_0x00c3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.gesturehandler.core.PanGestureHandler.shouldActivate():boolean");
    }

    private final boolean shouldFail() {
        float f = (this.lastX - this.startX) + this.offsetX;
        float f2 = (this.lastY - this.startY) + this.offsetY;
        if (this.activateAfterLongPress <= 0 || (f * f) + (f2 * f2) <= this.defaultMinDistSq) {
            float f3 = this.failOffsetXStart;
            if (!(f3 == Float.MIN_VALUE) && f < f3) {
                return true;
            }
            float f4 = this.failOffsetXEnd;
            if (!(f4 == Float.MAX_VALUE) && f > f4) {
                return true;
            }
            float f5 = this.failOffsetYStart;
            if (!(f5 == Float.MIN_VALUE) && f2 < f5) {
                return true;
            }
            float f6 = this.failOffsetYEnd;
            if ((f6 == Float.MAX_VALUE) || f2 <= f6) {
                return false;
            }
            return true;
        }
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void onHandle(MotionEvent motionEvent, MotionEvent motionEvent2) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        Intrinsics.checkNotNullParameter(motionEvent2, "sourceEvent");
        int state = getState();
        int actionMasked = motionEvent2.getActionMasked();
        if (actionMasked == 5 || actionMasked == 6) {
            this.offsetX += this.lastX - this.startX;
            this.offsetY += this.lastY - this.startY;
            GestureUtils gestureUtils = GestureUtils.INSTANCE;
            this.lastX = gestureUtils.getLastPointerX(motionEvent2, this.averageTouches);
            float lastPointerY = gestureUtils.getLastPointerY(motionEvent2, this.averageTouches);
            this.lastY = lastPointerY;
            this.startX = this.lastX;
            this.startY = lastPointerY;
        } else {
            GestureUtils gestureUtils2 = GestureUtils.INSTANCE;
            this.lastX = gestureUtils2.getLastPointerX(motionEvent2, this.averageTouches);
            this.lastY = gestureUtils2.getLastPointerY(motionEvent2, this.averageTouches);
        }
        if (state != 0 || motionEvent2.getPointerCount() < this.minPointers) {
            VelocityTracker velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                Companion.addVelocityMovement(velocityTracker2, motionEvent2);
                VelocityTracker velocityTracker3 = this.velocityTracker;
                Intrinsics.checkNotNull(velocityTracker3);
                velocityTracker3.computeCurrentVelocity(1000);
                VelocityTracker velocityTracker4 = this.velocityTracker;
                Intrinsics.checkNotNull(velocityTracker4);
                this.velocityX = velocityTracker4.getXVelocity();
                VelocityTracker velocityTracker5 = this.velocityTracker;
                Intrinsics.checkNotNull(velocityTracker5);
                this.velocityY = velocityTracker5.getYVelocity();
            }
        } else {
            resetProgress();
            this.offsetX = 0.0f;
            this.offsetY = 0.0f;
            this.velocityX = 0.0f;
            this.velocityY = 0.0f;
            VelocityTracker obtain = VelocityTracker.obtain();
            this.velocityTracker = obtain;
            Companion.addVelocityMovement(obtain, motionEvent2);
            begin();
            if (this.activateAfterLongPress > 0) {
                if (this.handler == null) {
                    this.handler = new Handler(Looper.getMainLooper());
                }
                Handler handler2 = this.handler;
                Intrinsics.checkNotNull(handler2);
                handler2.postDelayed(this.activateDelayed, this.activateAfterLongPress);
            }
        }
        if (actionMasked == 1) {
            if (state == 4) {
                end();
            } else {
                fail();
            }
        } else if (actionMasked != 5 || motionEvent2.getPointerCount() <= this.maxPointers) {
            if (actionMasked == 6 && state == 4 && motionEvent2.getPointerCount() < this.minPointers) {
                fail();
            } else if (state != 2) {
            } else {
                if (shouldFail()) {
                    fail();
                } else if (shouldActivate()) {
                    activate();
                }
            }
        } else if (state == 4) {
            cancel();
        } else {
            fail();
        }
    }

    public void activate(boolean z) {
        if (getState() != 4) {
            resetProgress();
        }
        super.activate(z);
    }

    /* access modifiers changed from: protected */
    public void onCancel() {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public void onReset() {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
        VelocityTracker velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.velocityTracker = null;
        }
    }

    public void resetProgress() {
        this.startX = this.lastX;
        this.startY = this.lastY;
    }

    /* compiled from: PanGestureHandler.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void addVelocityMovement(VelocityTracker velocityTracker, MotionEvent motionEvent) {
            float rawX = motionEvent.getRawX() - motionEvent.getX();
            float rawY = motionEvent.getRawY() - motionEvent.getY();
            motionEvent.offsetLocation(rawX, rawY);
            Intrinsics.checkNotNull(velocityTracker);
            velocityTracker.addMovement(motionEvent);
            motionEvent.offsetLocation(-rawX, -rawY);
        }
    }
}
