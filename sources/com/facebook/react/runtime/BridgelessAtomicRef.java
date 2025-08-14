package com.facebook.react.runtime;

import com.facebook.infer.annotation.Assertions;

class BridgelessAtomicRef {
    private volatile String failureMessage;
    Object mInitialValue;
    volatile Object mValue;
    private volatile State state;

    enum State {
        Init,
        Creating,
        Success,
        Failure
    }

    public BridgelessAtomicRef(Object obj) {
        this.mValue = obj;
        this.mInitialValue = obj;
        this.state = State.Init;
        this.failureMessage = "";
    }

    public BridgelessAtomicRef() {
        this((Object) null);
    }

    public synchronized void reset() {
        this.mValue = this.mInitialValue;
        this.state = State.Init;
        this.failureMessage = "";
    }

    public synchronized Object get() {
        return Assertions.assertNotNull(this.mValue);
    }

    public synchronized Object getNullable() {
        return this.mValue;
    }
}
