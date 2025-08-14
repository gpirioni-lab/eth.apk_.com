package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;

public class MultiTransformation implements Transformation {
    private final Collection transformations;

    public MultiTransformation(Transformation... transformationArr) {
        if (transformationArr.length != 0) {
            this.transformations = Arrays.asList(transformationArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    public Resource transform(Context context, Resource resource, int i, int i2) {
        Resource resource2 = resource;
        for (Transformation transform : this.transformations) {
            Resource transform2 = transform.transform(context, resource2, i, i2);
            if (resource2 != null && !resource2.equals(resource) && !resource2.equals(transform2)) {
                resource2.recycle();
            }
            resource2 = transform2;
        }
        return resource2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof MultiTransformation) {
            return this.transformations.equals(((MultiTransformation) obj).transformations);
        }
        return false;
    }

    public int hashCode() {
        return this.transformations.hashCode();
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (Transformation updateDiskCacheKey : this.transformations) {
            updateDiskCacheKey.updateDiskCacheKey(messageDigest);
        }
    }
}
