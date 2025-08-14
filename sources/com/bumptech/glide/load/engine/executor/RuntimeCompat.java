package com.bumptech.glide.load.engine.executor;

abstract class RuntimeCompat {
    static int availableProcessors() {
        return Runtime.getRuntime().availableProcessors();
    }
}
