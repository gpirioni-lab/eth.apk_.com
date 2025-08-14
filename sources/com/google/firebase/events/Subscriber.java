package com.google.firebase.events;

public interface Subscriber {
    void subscribe(Class cls, EventHandler eventHandler);

    void unsubscribe(Class cls, EventHandler eventHandler);
}
