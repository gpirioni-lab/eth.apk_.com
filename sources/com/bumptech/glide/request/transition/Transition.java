package com.bumptech.glide.request.transition;

public interface Transition {

    public interface ViewAdapter {
    }

    boolean transition(Object obj, ViewAdapter viewAdapter);
}
