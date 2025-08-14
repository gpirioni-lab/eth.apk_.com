package androidx.camera.core.impl;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

public interface ImageProxyBundle {
    List getCaptureIds();

    ListenableFuture getImageProxy(int i);
}
