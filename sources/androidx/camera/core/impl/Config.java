package androidx.camera.core.impl;

import java.util.Set;

public interface Config {

    public interface OptionMatcher {
        boolean onOptionMatched(Option option);
    }

    public enum OptionPriority {
        ALWAYS_OVERRIDE,
        REQUIRED,
        OPTIONAL
    }

    boolean containsOption(Option option);

    void findOptions(String str, OptionMatcher optionMatcher);

    OptionPriority getOptionPriority(Option option);

    Set getPriorities(Option option);

    Set listOptions();

    Object retrieveOption(Option option);

    Object retrieveOption(Option option, Object obj);

    Object retrieveOptionWithPriority(Option option, OptionPriority optionPriority);

    public static abstract class Option {
        public abstract String getId();

        public abstract Object getToken();

        public abstract Class getValueClass();

        Option() {
        }

        public static Option create(String str, Class cls) {
            return create(str, cls, (Object) null);
        }

        public static Option create(String str, Class cls, Object obj) {
            return new AutoValue_Config_Option(str, cls, obj);
        }
    }

    static boolean hasConflict(OptionPriority optionPriority, OptionPriority optionPriority2) {
        OptionPriority optionPriority3 = OptionPriority.ALWAYS_OVERRIDE;
        if (optionPriority == optionPriority3 && optionPriority2 == optionPriority3) {
            return true;
        }
        OptionPriority optionPriority4 = OptionPriority.REQUIRED;
        if (optionPriority == optionPriority4 && optionPriority2 == optionPriority4) {
            return true;
        }
        return false;
    }

    static Config mergeConfigs(Config config, Config config2) {
        MutableOptionsBundle mutableOptionsBundle;
        if (config == null && config2 == null) {
            return OptionsBundle.emptyBundle();
        }
        if (config2 != null) {
            mutableOptionsBundle = MutableOptionsBundle.from(config2);
        } else {
            mutableOptionsBundle = MutableOptionsBundle.create();
        }
        if (config != null) {
            for (Option option : config.listOptions()) {
                mutableOptionsBundle.insertOption(option, config.getOptionPriority(option), config.retrieveOption(option));
            }
        }
        return OptionsBundle.from(mutableOptionsBundle);
    }
}
