package com.bumptech.glide.manager;

class ApplicationLifecycle implements Lifecycle {
    ApplicationLifecycle() {
    }

    public void removeListener(LifecycleListener lifecycleListener) {
    }

    public void addListener(LifecycleListener lifecycleListener) {
        lifecycleListener.onStart();
    }
}
