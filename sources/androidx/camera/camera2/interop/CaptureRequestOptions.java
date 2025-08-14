package androidx.camera.camera2.interop;

import androidx.camera.core.ExtendableBuilder;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.ReadableConfig;

public class CaptureRequestOptions implements ReadableConfig {
    private final Config mConfig;

    public CaptureRequestOptions(Config config) {
        this.mConfig = config;
    }

    public Config getConfig() {
        return this.mConfig;
    }

    public static final class Builder implements ExtendableBuilder {
        private final MutableOptionsBundle mMutableOptionsBundle = MutableOptionsBundle.create();

        public static Builder from(Config config) {
            Builder builder = new Builder();
            config.findOptions("camera2.captureRequest.option.", new CaptureRequestOptions$Builder$$ExternalSyntheticLambda0(builder, config));
            return builder;
        }

        public MutableConfig getMutableConfig() {
            return this.mMutableOptionsBundle;
        }

        public CaptureRequestOptions build() {
            return new CaptureRequestOptions(OptionsBundle.from(this.mMutableOptionsBundle));
        }
    }
}
