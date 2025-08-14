package com.bumptech.glide.load.resource;

import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

public abstract class SimpleResource implements Resource {
    protected final Object data;

    public final int getSize() {
        return 1;
    }

    public void recycle() {
    }

    public SimpleResource(Object obj) {
        this.data = Preconditions.checkNotNull(obj);
    }

    public Class getResourceClass() {
        return this.data.getClass();
    }

    public final Object get() {
        return this.data;
    }
}
