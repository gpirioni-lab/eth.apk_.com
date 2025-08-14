package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.signature.ObjectKey;

public class UnitModelLoader implements ModelLoader {
    private static final UnitModelLoader INSTANCE = new UnitModelLoader();

    public boolean handles(Object obj) {
        return true;
    }

    public static UnitModelLoader getInstance() {
        return INSTANCE;
    }

    public ModelLoader.LoadData buildLoadData(Object obj, int i, int i2, Options options) {
        return new ModelLoader.LoadData(new ObjectKey(obj), new UnitFetcher(obj));
    }

    private static class UnitFetcher implements DataFetcher {
        private final Object resource;

        public void cancel() {
        }

        public void cleanup() {
        }

        UnitFetcher(Object obj) {
            this.resource = obj;
        }

        public void loadData(Priority priority, DataFetcher.DataCallback dataCallback) {
            dataCallback.onDataReady(this.resource);
        }

        public Class getDataClass() {
            return this.resource.getClass();
        }

        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public static class Factory implements ModelLoaderFactory {
        private static final Factory FACTORY = new Factory();

        public void teardown() {
        }

        public static Factory getInstance() {
            return FACTORY;
        }

        public ModelLoader build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return UnitModelLoader.getInstance();
        }
    }
}
