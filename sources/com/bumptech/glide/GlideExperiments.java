package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GlideExperiments {
    private final Map experiments;

    GlideExperiments(Builder builder) {
        this.experiments = Collections.unmodifiableMap(new HashMap(builder.experiments));
    }

    public boolean isEnabled(Class cls) {
        return this.experiments.containsKey(cls);
    }

    static final class Builder {
        /* access modifiers changed from: private */
        public final Map experiments = new HashMap();

        Builder() {
        }

        /* access modifiers changed from: package-private */
        public GlideExperiments build() {
            return new GlideExperiments(this);
        }
    }
}
