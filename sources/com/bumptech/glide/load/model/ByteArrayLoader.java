package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.signature.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

public class ByteArrayLoader implements ModelLoader {
    private final Converter converter;

    public interface Converter {
        Object convert(byte[] bArr);

        Class getDataClass();
    }

    public boolean handles(byte[] bArr) {
        return true;
    }

    public ByteArrayLoader(Converter converter2) {
        this.converter = converter2;
    }

    public ModelLoader.LoadData buildLoadData(byte[] bArr, int i, int i2, Options options) {
        return new ModelLoader.LoadData(new ObjectKey(bArr), new Fetcher(bArr, this.converter));
    }

    private static class Fetcher implements DataFetcher {
        private final Converter converter;
        private final byte[] model;

        public void cancel() {
        }

        public void cleanup() {
        }

        Fetcher(byte[] bArr, Converter converter2) {
            this.model = bArr;
            this.converter = converter2;
        }

        public void loadData(Priority priority, DataFetcher.DataCallback dataCallback) {
            dataCallback.onDataReady(this.converter.convert(this.model));
        }

        public Class getDataClass() {
            return this.converter.getDataClass();
        }

        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public static class ByteBufferFactory implements ModelLoaderFactory {
        public void teardown() {
        }

        public ModelLoader build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new ByteArrayLoader(new Converter() {
                public ByteBuffer convert(byte[] bArr) {
                    return ByteBuffer.wrap(bArr);
                }

                public Class getDataClass() {
                    return ByteBuffer.class;
                }
            });
        }
    }

    public static class StreamFactory implements ModelLoaderFactory {
        public void teardown() {
        }

        public ModelLoader build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new ByteArrayLoader(new Converter() {
                public InputStream convert(byte[] bArr) {
                    return new ByteArrayInputStream(bArr);
                }

                public Class getDataClass() {
                    return InputStream.class;
                }
            });
        }
    }
}
