package go;

import go.Seq;

public abstract class Universe {
    private Universe() {
    }

    private static native void _init();

    public static void touch() {
    }

    static {
        Seq.touch();
        _init();
    }

    private static final class proxyerror extends Exception implements Seq.Proxy, error {
        private final int refnum;

        public native String error();

        public final int incRefnum() {
            Seq.incGoRef(this.refnum, this);
            return this.refnum;
        }

        proxyerror(int i) {
            this.refnum = i;
            Seq.trackGoRef(i, this);
        }

        public String getMessage() {
            return error();
        }
    }
}
