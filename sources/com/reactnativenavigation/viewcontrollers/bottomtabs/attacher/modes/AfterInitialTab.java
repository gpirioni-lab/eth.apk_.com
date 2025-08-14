package com.reactnativenavigation.viewcontrollers.bottomtabs.attacher.modes;

import android.view.ViewGroup;
import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.utils.CollectionUtils;
import com.reactnativenavigation.viewcontrollers.bottomtabs.BottomTabsPresenter;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import java.util.List;

public class AfterInitialTab extends AttachMode {
    private final Runnable attachOtherTabs = new AfterInitialTab$$ExternalSyntheticLambda2(this);

    public AfterInitialTab(ViewGroup viewGroup, List<ViewController<?>> list, BottomTabsPresenter bottomTabsPresenter, Options options) {
        super(viewGroup, list, bottomTabsPresenter, options);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        CollectionUtils.forEach(otherTabs(), new AfterInitialTab$$ExternalSyntheticLambda1(this));
    }

    public void attach() {
        this.initialTab.addOnAppearedListener(this.attachOtherTabs);
        attach(this.initialTab);
    }

    public void destroy() {
        this.initialTab.removeOnAppearedListener(this.attachOtherTabs);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$otherTabs$1(ViewController viewController) {
        return viewController != this.initialTab;
    }

    private List<ViewController<?>> otherTabs() {
        return CollectionUtils.filter(this.tabs, new AfterInitialTab$$ExternalSyntheticLambda0(this));
    }
}
