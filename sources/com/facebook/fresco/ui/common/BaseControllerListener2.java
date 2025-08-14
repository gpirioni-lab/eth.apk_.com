package com.facebook.fresco.ui.common;

import com.facebook.fresco.ui.common.ControllerListener2;

public class BaseControllerListener2 implements ControllerListener2 {
    private static final ControllerListener2 NO_OP_LISTENER = new BaseControllerListener2();

    public void onFailure(String str, Throwable th, ControllerListener2.Extras extras) {
    }

    public void onFinalImageSet(String str, Object obj, ControllerListener2.Extras extras) {
    }

    public void onIntermediateImageFailed(String str) {
    }

    public void onIntermediateImageSet(String str, Object obj) {
    }

    public void onRelease(String str, ControllerListener2.Extras extras) {
    }

    public void onSubmit(String str, Object obj, ControllerListener2.Extras extras) {
    }
}
