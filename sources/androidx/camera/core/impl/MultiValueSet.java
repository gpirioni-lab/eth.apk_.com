package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class MultiValueSet {
    private Set mSet = new HashSet();

    public abstract MultiValueSet clone();

    public void addAll(List list) {
        this.mSet.addAll(list);
    }

    public List getAllItems() {
        return Collections.unmodifiableList(new ArrayList(this.mSet));
    }
}
