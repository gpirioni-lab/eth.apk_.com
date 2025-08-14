package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.List;

public class Quirks {
    private final List mQuirks;

    public Quirks(List list) {
        this.mQuirks = new ArrayList(list);
    }

    public Quirk get(Class cls) {
        for (Quirk quirk : this.mQuirks) {
            if (quirk.getClass() == cls) {
                return quirk;
            }
        }
        return null;
    }

    public boolean contains(Class cls) {
        for (Quirk quirk : this.mQuirks) {
            if (cls.isAssignableFrom(quirk.getClass())) {
                return true;
            }
        }
        return false;
    }
}
