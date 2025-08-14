package com.reactnativenavigation.utils;

/* compiled from: ImageUtils.kt */
public final class Scale {
    private final float x;
    private final float y;

    public static /* synthetic */ Scale copy$default(Scale scale, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = scale.x;
        }
        if ((i & 2) != 0) {
            f2 = scale.y;
        }
        return scale.copy(f, f2);
    }

    public final float component1() {
        return this.x;
    }

    public final float component2() {
        return this.y;
    }

    public final Scale copy(float f, float f2) {
        return new Scale(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scale)) {
            return false;
        }
        Scale scale = (Scale) obj;
        return Float.compare(this.x, scale.x) == 0 && Float.compare(this.y, scale.y) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.x) * 31) + Float.hashCode(this.y);
    }

    public String toString() {
        float f = this.x;
        float f2 = this.y;
        return "Scale(x=" + f + ", y=" + f2 + ")";
    }

    public Scale(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }
}
