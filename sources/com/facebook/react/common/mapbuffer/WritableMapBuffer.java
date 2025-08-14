package com.facebook.react.common.mapbuffer;

import android.util.SparseArray;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.common.mapbuffer.MapBuffer;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@DoNotStrip
/* compiled from: WritableMapBuffer.kt */
public final class WritableMapBuffer implements MapBuffer {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public final SparseArray values = new SparseArray();

    /* compiled from: WritableMapBuffer.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public int getCount() {
        return this.values.size();
    }

    public boolean contains(int i) {
        return this.values.get(i) != null;
    }

    public boolean getBoolean(int i) {
        Object obj = this.values.get(i);
        if (!(obj != null)) {
            throw new IllegalArgumentException(("Key not found: " + i).toString());
        } else if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        } else {
            Class<?> cls = obj.getClass();
            throw new IllegalStateException(("Expected " + Boolean.class + " for key: " + i + ", found " + cls + " instead.").toString());
        }
    }

    public int getInt(int i) {
        Object obj = this.values.get(i);
        if (!(obj != null)) {
            throw new IllegalArgumentException(("Key not found: " + i).toString());
        } else if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        } else {
            Class<?> cls = obj.getClass();
            throw new IllegalStateException(("Expected " + Integer.class + " for key: " + i + ", found " + cls + " instead.").toString());
        }
    }

    public double getDouble(int i) {
        Object obj = this.values.get(i);
        if (!(obj != null)) {
            throw new IllegalArgumentException(("Key not found: " + i).toString());
        } else if (obj instanceof Double) {
            return ((Number) obj).doubleValue();
        } else {
            Class<?> cls = obj.getClass();
            throw new IllegalStateException(("Expected " + Double.class + " for key: " + i + ", found " + cls + " instead.").toString());
        }
    }

    public String getString(int i) {
        Object obj = this.values.get(i);
        if (!(obj != null)) {
            throw new IllegalArgumentException(("Key not found: " + i).toString());
        } else if (obj instanceof String) {
            return (String) obj;
        } else {
            Class<?> cls = obj.getClass();
            throw new IllegalStateException(("Expected " + String.class + " for key: " + i + ", found " + cls + " instead.").toString());
        }
    }

    public MapBuffer getMapBuffer(int i) {
        Object obj = this.values.get(i);
        if (!(obj != null)) {
            throw new IllegalArgumentException(("Key not found: " + i).toString());
        } else if (obj instanceof MapBuffer) {
            return (MapBuffer) obj;
        } else {
            Class<?> cls = obj.getClass();
            throw new IllegalStateException(("Expected " + MapBuffer.class + " for key: " + i + ", found " + cls + " instead.").toString());
        }
    }

    /* access modifiers changed from: private */
    public final MapBuffer.DataType dataType(Object obj, int i) {
        if (obj instanceof Boolean) {
            return MapBuffer.DataType.BOOL;
        }
        if (obj instanceof Integer) {
            return MapBuffer.DataType.INT;
        }
        if (obj instanceof Double) {
            return MapBuffer.DataType.DOUBLE;
        }
        if (obj instanceof String) {
            return MapBuffer.DataType.STRING;
        }
        if (obj instanceof MapBuffer) {
            return MapBuffer.DataType.MAP;
        }
        Class<?> cls = obj.getClass();
        throw new IllegalStateException("Key " + i + " has value of unknown type: " + cls);
    }

    public Iterator iterator() {
        return new WritableMapBuffer$iterator$1(this);
    }

    /* compiled from: WritableMapBuffer.kt */
    private final class MapBufferEntry implements MapBuffer.Entry {
        private final int index;
        private final int key;
        private final MapBuffer.DataType type;

        public MapBufferEntry(int i) {
            this.index = i;
            this.key = WritableMapBuffer.this.values.keyAt(i);
            Object valueAt = WritableMapBuffer.this.values.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(valueAt, "values.valueAt(index)");
            this.type = WritableMapBuffer.this.dataType(valueAt, getKey());
        }

        public int getKey() {
            return this.key;
        }

        public MapBuffer.DataType getType() {
            return this.type;
        }

        public boolean getBooleanValue() {
            int key2 = getKey();
            Object valueAt = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(valueAt != null)) {
                throw new IllegalArgumentException(("Key not found: " + key2).toString());
            } else if (valueAt instanceof Boolean) {
                return ((Boolean) valueAt).booleanValue();
            } else {
                Class<?> cls = valueAt.getClass();
                throw new IllegalStateException(("Expected " + Boolean.class + " for key: " + key2 + ", found " + cls + " instead.").toString());
            }
        }

        public int getIntValue() {
            int key2 = getKey();
            Object valueAt = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(valueAt != null)) {
                throw new IllegalArgumentException(("Key not found: " + key2).toString());
            } else if (valueAt instanceof Integer) {
                return ((Number) valueAt).intValue();
            } else {
                Class<?> cls = valueAt.getClass();
                throw new IllegalStateException(("Expected " + Integer.class + " for key: " + key2 + ", found " + cls + " instead.").toString());
            }
        }

        public double getDoubleValue() {
            int key2 = getKey();
            Object valueAt = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(valueAt != null)) {
                throw new IllegalArgumentException(("Key not found: " + key2).toString());
            } else if (valueAt instanceof Double) {
                return ((Number) valueAt).doubleValue();
            } else {
                Class<?> cls = valueAt.getClass();
                throw new IllegalStateException(("Expected " + Double.class + " for key: " + key2 + ", found " + cls + " instead.").toString());
            }
        }

        public String getStringValue() {
            int key2 = getKey();
            Object valueAt = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(valueAt != null)) {
                throw new IllegalArgumentException(("Key not found: " + key2).toString());
            } else if (valueAt instanceof String) {
                return (String) valueAt;
            } else {
                Class<?> cls = valueAt.getClass();
                throw new IllegalStateException(("Expected " + String.class + " for key: " + key2 + ", found " + cls + " instead.").toString());
            }
        }

        public MapBuffer getMapBufferValue() {
            int key2 = getKey();
            Object valueAt = WritableMapBuffer.this.values.valueAt(this.index);
            if (!(valueAt != null)) {
                throw new IllegalArgumentException(("Key not found: " + key2).toString());
            } else if (valueAt instanceof MapBuffer) {
                return (MapBuffer) valueAt;
            } else {
                Class<?> cls = valueAt.getClass();
                throw new IllegalStateException(("Expected " + MapBuffer.class + " for key: " + key2 + ", found " + cls + " instead.").toString());
            }
        }
    }

    @DoNotStrip
    private final int[] getKeys() {
        int size = this.values.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.values.keyAt(i);
        }
        return iArr;
    }

    @DoNotStrip
    private final Object[] getValues() {
        int size = this.values.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            Object valueAt = this.values.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(valueAt, "values.valueAt(it)");
            objArr[i] = valueAt;
        }
        return objArr;
    }

    static {
        MapBufferSoLoader.staticInit();
    }
}
