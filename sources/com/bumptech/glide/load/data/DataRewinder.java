package com.bumptech.glide.load.data;

public interface DataRewinder {

    public interface Factory {
        DataRewinder build(Object obj);

        Class getDataClass();
    }

    void cleanup();

    Object rewindAndGet();
}
