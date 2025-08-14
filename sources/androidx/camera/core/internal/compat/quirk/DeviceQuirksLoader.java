package androidx.camera.core.internal.compat.quirk;

import java.util.ArrayList;
import java.util.List;

public abstract class DeviceQuirksLoader {
    static List loadQuirks() {
        ArrayList arrayList = new ArrayList();
        if (ImageCaptureRotationOptionQuirk.load()) {
            arrayList.add(new ImageCaptureRotationOptionQuirk());
        }
        if (SurfaceOrderQuirk.load()) {
            arrayList.add(new SurfaceOrderQuirk());
        }
        return arrayList;
    }
}
