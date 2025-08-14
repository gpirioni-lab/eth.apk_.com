package com.bumptech.glide.load.model;

import android.util.Base64;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.signature.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class DataUrlLoader implements ModelLoader {
    private final DataDecoder dataDecoder;

    public interface DataDecoder {
        void close(Object obj);

        Object decode(String str);

        Class getDataClass();
    }

    public DataUrlLoader(DataDecoder dataDecoder2) {
        this.dataDecoder = dataDecoder2;
    }

    public ModelLoader.LoadData buildLoadData(Object obj, int i, int i2, Options options) {
        return new ModelLoader.LoadData(new ObjectKey(obj), new DataUriFetcher(obj.toString(), this.dataDecoder));
    }

    public boolean handles(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    private static final class DataUriFetcher implements DataFetcher {
        private Object data;
        private final String dataUri;
        private final DataDecoder reader;

        public void cancel() {
        }

        DataUriFetcher(String str, DataDecoder dataDecoder) {
            this.dataUri = str;
            this.reader = dataDecoder;
        }

        public void loadData(Priority priority, DataFetcher.DataCallback dataCallback) {
            try {
                Object decode = this.reader.decode(this.dataUri);
                this.data = decode;
                dataCallback.onDataReady(decode);
            } catch (IllegalArgumentException e) {
                dataCallback.onLoadFailed(e);
            }
        }

        public void cleanup() {
            try {
                this.reader.close(this.data);
            } catch (IOException unused) {
            }
        }

        public Class getDataClass() {
            return this.reader.getDataClass();
        }

        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public static final class StreamFactory implements ModelLoaderFactory {
        private final DataDecoder opener = new DataDecoder() {
            public InputStream decode(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(";base64")) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }

            public void close(InputStream inputStream) {
                inputStream.close();
            }

            public Class getDataClass() {
                return InputStream.class;
            }
        };

        public void teardown() {
        }

        public ModelLoader build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new DataUrlLoader(this.opener);
        }
    }
}
