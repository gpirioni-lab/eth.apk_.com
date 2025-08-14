package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.common.ViewUtil;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.facebook.react.views.view.ReactViewGroup;
import java.lang.ref.WeakReference;

public class MaintainVisibleScrollPositionHelper implements UIManagerListener {
    private Config mConfig;
    private WeakReference mFirstVisibleView = null;
    private final boolean mHorizontal;
    private boolean mListening = false;
    private Rect mPrevFirstVisibleFrame = null;
    private final ViewGroup mScrollView;

    public void didDispatchMountItems(UIManager uIManager) {
    }

    public void didScheduleMountItems(UIManager uIManager) {
    }

    public static class Config {
        public final Integer autoScrollToTopThreshold;
        public final int minIndexForVisible;

        Config(int i, Integer num) {
            this.minIndexForVisible = i;
            this.autoScrollToTopThreshold = num;
        }

        static Config fromReadableMap(ReadableMap readableMap) {
            return new Config(readableMap.getInt("minIndexForVisible"), readableMap.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(readableMap.getInt("autoscrollToTopThreshold")) : null);
        }
    }

    public MaintainVisibleScrollPositionHelper(ViewGroup viewGroup, boolean z) {
        this.mScrollView = viewGroup;
        this.mHorizontal = z;
    }

    public void setConfig(Config config) {
        this.mConfig = config;
    }

    public void start() {
        if (!this.mListening) {
            this.mListening = true;
            getUIManagerModule().addUIManagerEventListener(this);
        }
    }

    public void stop() {
        if (this.mListening) {
            this.mListening = false;
            getUIManagerModule().removeUIManagerEventListener(this);
        }
    }

    public void updateScrollPosition() {
        if (ViewUtil.getUIManagerType(this.mScrollView.getId()) != 2) {
            updateScrollPositionInternal();
        }
    }

    private void updateScrollPositionInternal() {
        WeakReference weakReference;
        View view;
        if (this.mConfig != null && (weakReference = this.mFirstVisibleView) != null && this.mPrevFirstVisibleFrame != null && (view = (View) weakReference.get()) != null) {
            Rect rect = new Rect();
            view.getHitRect(rect);
            if (this.mHorizontal) {
                int i = rect.left - this.mPrevFirstVisibleFrame.left;
                if (i != 0) {
                    int scrollX = this.mScrollView.getScrollX();
                    ViewGroup viewGroup = this.mScrollView;
                    viewGroup.scrollTo(i + scrollX, viewGroup.getScrollY());
                    this.mPrevFirstVisibleFrame = rect;
                    Integer num = this.mConfig.autoScrollToTopThreshold;
                    if (num != null && scrollX <= num.intValue()) {
                        ViewGroup viewGroup2 = this.mScrollView;
                        ((ReactScrollViewHelper.HasSmoothScroll) viewGroup2).reactSmoothScrollTo(0, viewGroup2.getScrollY());
                        return;
                    }
                    return;
                }
                return;
            }
            int i2 = rect.top - this.mPrevFirstVisibleFrame.top;
            if (i2 != 0) {
                int scrollY = this.mScrollView.getScrollY();
                ViewGroup viewGroup3 = this.mScrollView;
                viewGroup3.scrollTo(viewGroup3.getScrollX(), i2 + scrollY);
                this.mPrevFirstVisibleFrame = rect;
                Integer num2 = this.mConfig.autoScrollToTopThreshold;
                if (num2 != null && scrollY <= num2.intValue()) {
                    ViewGroup viewGroup4 = this.mScrollView;
                    ((ReactScrollViewHelper.HasSmoothScroll) viewGroup4).reactSmoothScrollTo(viewGroup4.getScrollX(), 0);
                }
            }
        }
    }

    private ReactViewGroup getContentView() {
        return (ReactViewGroup) this.mScrollView.getChildAt(0);
    }

    private UIManager getUIManagerModule() {
        return (UIManager) Assertions.assertNotNull(UIManagerHelper.getUIManager((ReactContext) this.mScrollView.getContext(), ViewUtil.getUIManagerType(this.mScrollView.getId())));
    }

    /* access modifiers changed from: private */
    public void computeTargetView() {
        ReactViewGroup contentView;
        if (this.mConfig != null && (contentView = getContentView()) != null) {
            int scrollX = this.mHorizontal ? this.mScrollView.getScrollX() : this.mScrollView.getScrollY();
            for (int i = this.mConfig.minIndexForVisible; i < contentView.getChildCount(); i++) {
                View childAt = contentView.getChildAt(i);
                if ((this.mHorizontal ? childAt.getX() : childAt.getY()) > ((float) scrollX) || i == contentView.getChildCount() - 1) {
                    this.mFirstVisibleView = new WeakReference(childAt);
                    Rect rect = new Rect();
                    childAt.getHitRect(rect);
                    this.mPrevFirstVisibleFrame = rect;
                    return;
                }
            }
        }
    }

    public void willDispatchViewUpdates(UIManager uIManager) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            public void run() {
                MaintainVisibleScrollPositionHelper.this.computeTargetView();
            }
        });
    }

    public void willMountItems(UIManager uIManager) {
        computeTargetView();
    }

    public void didMountItems(UIManager uIManager) {
        updateScrollPositionInternal();
    }
}
