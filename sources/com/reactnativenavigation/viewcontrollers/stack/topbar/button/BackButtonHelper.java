package com.reactnativenavigation.viewcontrollers.stack.topbar.button;

import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.options.TopBarButtons;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;

public class BackButtonHelper {
    public void clear(ViewController<?> viewController) {
        if (!viewController.options.topBar.buttons.back.hasValue()) {
            viewController.options.topBar.buttons.back.visible = new Bool(Boolean.FALSE);
        }
    }

    public void addToPushedChild(ViewController<?> viewController) {
        TopBarButtons topBarButtons = viewController.options.topBar.buttons;
        if (topBarButtons.left == null && !topBarButtons.back.visible.isFalse()) {
            Options options = new Options();
            options.topBar.buttons.back.setVisible();
            viewController.mergeOptions(options);
        }
    }
}
