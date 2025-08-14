package kotlin.coroutines.jvm.internal;

/* compiled from: boxing.kt */
public abstract class Boxing {
    public static final Boolean boxBoolean(boolean z) {
        return Boolean.valueOf(z);
    }

    public static final Integer boxInt(int i) {
        return new Integer(i);
    }

    public static final Double boxDouble(double d) {
        return new Double(d);
    }

    public static final Character boxChar(char c) {
        return new Character(c);
    }
}
