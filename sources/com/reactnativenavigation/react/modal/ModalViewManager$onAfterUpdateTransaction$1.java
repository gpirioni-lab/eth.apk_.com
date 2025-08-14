package com.reactnativenavigation.react.modal;

import com.reactnativenavigation.react.CommandListener;

/* compiled from: ModalViewManager.kt */
public final class ModalViewManager$onAfterUpdateTransaction$1 implements CommandListener {
    final /* synthetic */ ModalHostLayout $modal;

    public void onError(String str) {
    }

    ModalViewManager$onAfterUpdateTransaction$1(ModalHostLayout modalHostLayout) {
        this.$modal = modalHostLayout;
    }

    public void onSuccess(String str) {
        this.$modal.getViewController().sendShowEvent();
    }
}
