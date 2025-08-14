package androidx.camera.camera2.internal;

import androidx.camera.core.impl.ImageReaderProxy;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class ZslControlImpl$$ExternalSyntheticLambda1 implements ImageReaderProxy.OnImageAvailableListener {
    public final /* synthetic */ ZslControlImpl f$0;

    public /* synthetic */ ZslControlImpl$$ExternalSyntheticLambda1(ZslControlImpl zslControlImpl) {
        this.f$0 = zslControlImpl;
    }

    public final void onImageAvailable(ImageReaderProxy imageReaderProxy) {
        this.f$0.lambda$addZslConfig$0(imageReaderProxy);
    }
}
