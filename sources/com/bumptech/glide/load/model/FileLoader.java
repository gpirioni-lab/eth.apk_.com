package com.bumptech.glide.load.model;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.signature.ObjectKey;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class FileLoader implements ModelLoader {
    private final FileOpener fileOpener;

    public interface FileOpener {
        void close(Object obj);

        Class getDataClass();

        Object open(File file);
    }

    public boolean handles(File file) {
        return true;
    }

    public FileLoader(FileOpener fileOpener2) {
        this.fileOpener = fileOpener2;
    }

    public ModelLoader.LoadData buildLoadData(File file, int i, int i2, Options options) {
        return new ModelLoader.LoadData(new ObjectKey(file), new FileFetcher(file, this.fileOpener));
    }

    private static final class FileFetcher implements DataFetcher {
        private Object data;
        private final File file;
        private final FileOpener opener;

        public void cancel() {
        }

        FileFetcher(File file2, FileOpener fileOpener) {
            this.file = file2;
            this.opener = fileOpener;
        }

        public void loadData(Priority priority, DataFetcher.DataCallback dataCallback) {
            try {
                Object open = this.opener.open(this.file);
                this.data = open;
                dataCallback.onDataReady(open);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                dataCallback.onLoadFailed(e);
            }
        }

        public void cleanup() {
            Object obj = this.data;
            if (obj != null) {
                try {
                    this.opener.close(obj);
                } catch (IOException unused) {
                }
            }
        }

        public Class getDataClass() {
            return this.opener.getDataClass();
        }

        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public static class Factory implements ModelLoaderFactory {
        private final FileOpener opener;

        public final void teardown() {
        }

        public Factory(FileOpener fileOpener) {
            this.opener = fileOpener;
        }

        public final ModelLoader build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new FileLoader(this.opener);
        }
    }

    public static class StreamFactory extends Factory {
        public StreamFactory() {
            super(new FileOpener() {
                public InputStream open(File file) {
                    return new FileInputStream(file);
                }

                public void close(InputStream inputStream) {
                    inputStream.close();
                }

                public Class getDataClass() {
                    return InputStream.class;
                }
            });
        }
    }

    public static class FileDescriptorFactory extends Factory {
        public FileDescriptorFactory() {
            super(new FileOpener() {
                public ParcelFileDescriptor open(File file) {
                    return ParcelFileDescriptor.open(file, 268435456);
                }

                public void close(ParcelFileDescriptor parcelFileDescriptor) {
                    parcelFileDescriptor.close();
                }

                public Class getDataClass() {
                    return ParcelFileDescriptor.class;
                }
            });
        }
    }
}
