package androidx.camera.core.internal;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ReadableConfig;

public interface TargetConfig extends ReadableConfig {
    public static final Config.Option OPTION_TARGET_CLASS = Config.Option.create("camerax.core.target.class", Class.class);
    public static final Config.Option OPTION_TARGET_NAME = Config.Option.create("camerax.core.target.name", String.class);

    String getTargetName(String str) {
        return (String) retrieveOption(OPTION_TARGET_NAME, str);
    }
}
