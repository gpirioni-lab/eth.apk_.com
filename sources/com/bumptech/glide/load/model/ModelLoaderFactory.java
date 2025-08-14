package com.bumptech.glide.load.model;

public interface ModelLoaderFactory {
    ModelLoader build(MultiModelLoaderFactory multiModelLoaderFactory);

    void teardown();
}
