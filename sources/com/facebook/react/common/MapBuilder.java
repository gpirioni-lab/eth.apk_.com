package com.facebook.react.common;

import java.util.HashMap;
import java.util.Map;

public abstract class MapBuilder {
    public static HashMap newHashMap() {
        return new HashMap();
    }

    public static Map of() {
        return newHashMap();
    }

    public static Map of(Object obj, Object obj2) {
        Map of = of();
        of.put(obj, obj2);
        return of;
    }

    public static Map of(Object obj, Object obj2, Object obj3, Object obj4) {
        Map of = of();
        of.put(obj, obj2);
        of.put(obj3, obj4);
        return of;
    }

    public static Map of(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Map of = of();
        of.put(obj, obj2);
        of.put(obj3, obj4);
        of.put(obj5, obj6);
        return of;
    }

    public static Map of(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        Map of = of();
        of.put(obj, obj2);
        of.put(obj3, obj4);
        of.put(obj5, obj6);
        of.put(obj7, obj8);
        return of;
    }

    public static Map of(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        Map of = of();
        of.put(obj, obj2);
        of.put(obj3, obj4);
        of.put(obj5, obj6);
        of.put(obj7, obj8);
        of.put(obj9, obj10);
        return of;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Map mMap;
        private boolean mUnderConstruction;

        private Builder() {
            this.mMap = MapBuilder.newHashMap();
            this.mUnderConstruction = true;
        }

        public Builder put(Object obj, Object obj2) {
            if (this.mUnderConstruction) {
                this.mMap.put(obj, obj2);
                return this;
            }
            throw new IllegalStateException("Underlying map has already been built");
        }

        public Map build() {
            if (this.mUnderConstruction) {
                this.mUnderConstruction = false;
                return this.mMap;
            }
            throw new IllegalStateException("Underlying map has already been built");
        }
    }
}
