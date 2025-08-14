package androidx.camera.core.impl;

import android.content.Context;
import android.util.Size;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface CameraDeviceSurfaceManager {

    public interface Provider {
        CameraDeviceSurfaceManager newInstance(Context context, Object obj, Set set);
    }

    Map getSuggestedResolutions(String str, List list, List list2);

    SurfaceConfig transformSurfaceConfig(String str, int i, Size size);
}
