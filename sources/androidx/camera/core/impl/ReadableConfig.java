package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.Set;

public interface ReadableConfig extends Config {
    Config getConfig();

    boolean containsOption(Config.Option option) {
        return getConfig().containsOption(option);
    }

    Object retrieveOption(Config.Option option) {
        return getConfig().retrieveOption(option);
    }

    Object retrieveOption(Config.Option option, Object obj) {
        return getConfig().retrieveOption(option, obj);
    }

    void findOptions(String str, Config.OptionMatcher optionMatcher) {
        getConfig().findOptions(str, optionMatcher);
    }

    Set listOptions() {
        return getConfig().listOptions();
    }

    Object retrieveOptionWithPriority(Config.Option option, Config.OptionPriority optionPriority) {
        return getConfig().retrieveOptionWithPriority(option, optionPriority);
    }

    Config.OptionPriority getOptionPriority(Config.Option option) {
        return getConfig().getOptionPriority(option);
    }

    Set getPriorities(Config.Option option) {
        return getConfig().getPriorities(option);
    }
}
