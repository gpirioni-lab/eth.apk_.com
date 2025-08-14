package androidx.camera.camera2.impl;

import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0;
import androidx.camera.core.impl.MultiValueSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public final class CameraEventCallbacks extends MultiValueSet {
    public CameraEventCallbacks(CameraEventCallback... cameraEventCallbackArr) {
        addAll(Arrays.asList(cameraEventCallbackArr));
    }

    public ComboCameraEventCallback createComboCallback() {
        return new ComboCameraEventCallback(getAllItems());
    }

    public static CameraEventCallbacks createEmptyCallback() {
        return new CameraEventCallbacks(new CameraEventCallback[0]);
    }

    public MultiValueSet clone() {
        CameraEventCallbacks createEmptyCallback = createEmptyCallback();
        createEmptyCallback.addAll(getAllItems());
        return createEmptyCallback;
    }

    public static final class ComboCameraEventCallback {
        private final List mCallbacks = new ArrayList();

        ComboCameraEventCallback(List list) {
            for (Object m : list) {
                MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(m);
                this.mCallbacks.add((Object) null);
            }
        }

        public List onPresetSession() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.mCallbacks.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }

        public List onEnableSession() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.mCallbacks.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }

        public List onRepeating() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.mCallbacks.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }

        public List onDisableSession() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.mCallbacks.iterator();
            if (!it.hasNext()) {
                return arrayList;
            }
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }
}
