package com.facebook.fresco.ui.common;

import com.facebook.fresco.ui.common.ControllerListener2;

public class ImagePerfData {
    private final Object mCallerContext;
    private final long mControllerCancelTimeMs;
    private final long mControllerFailureTimeMs;
    private final long mControllerFinalImageSetTimeMs;
    private final String mControllerId;
    private final long mControllerIntermediateImageSetTimeMs;
    private final long mControllerSubmitTimeMs;
    private final Throwable mErrorThrowable;
    private ControllerListener2.Extras mExtraData;
    private final long mImageDrawTimeMs;
    private final Object mImageInfo;
    private final Object mImageRequest;
    private final long mImageRequestEndTimeMs;
    private final long mImageRequestStartTimeMs;
    private final long mInvisibilityEventTimeMs;
    private final boolean mIsPrefetch;
    private final int mOnScreenHeightPx;
    private final int mOnScreenWidthPx;
    private final String mRequestId;
    private final long mVisibilityEventTimeMs;
    private final VisibilityState mVisibilityState;

    public ImagePerfData(String str, String str2, Object obj, Object obj2, Object obj3, long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, int i, int i2, Throwable th, VisibilityState visibilityState, long j8, long j9, long j10, DimensionsInfo dimensionsInfo, ControllerListener2.Extras extras) {
        this.mControllerId = str;
        this.mRequestId = str2;
        this.mImageRequest = obj;
        this.mCallerContext = obj2;
        this.mImageInfo = obj3;
        this.mControllerSubmitTimeMs = j;
        this.mControllerIntermediateImageSetTimeMs = j2;
        this.mControllerFinalImageSetTimeMs = j3;
        this.mControllerFailureTimeMs = j4;
        this.mControllerCancelTimeMs = j5;
        this.mImageRequestStartTimeMs = j6;
        this.mImageRequestEndTimeMs = j7;
        this.mIsPrefetch = z;
        this.mOnScreenWidthPx = i;
        this.mOnScreenHeightPx = i2;
        this.mErrorThrowable = th;
        this.mVisibilityState = visibilityState;
        this.mVisibilityEventTimeMs = j8;
        this.mInvisibilityEventTimeMs = j9;
        this.mImageDrawTimeMs = j10;
        this.mExtraData = extras;
    }
}
