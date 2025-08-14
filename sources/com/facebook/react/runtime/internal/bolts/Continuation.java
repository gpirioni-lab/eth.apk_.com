package com.facebook.react.runtime.internal.bolts;

public interface Continuation {
    Object then(Task task);
}
