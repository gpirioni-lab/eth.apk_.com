package com.ReactNativeBlobUtil.Response;

import com.ReactNativeBlobUtil.ReactNativeBlobUtilProgressConfig;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilReq;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.FileOutputStream;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;
import okio.Timeout;

public class ReactNativeBlobUtilFileResp extends ResponseBody {
    long bytesDownloaded = 0;
    boolean isEndMarkerReceived;
    String mPath;
    String mTaskId;
    FileOutputStream ofStream;
    ResponseBody originalBody;
    ReactApplicationContext rctContext;

    public ReactNativeBlobUtilFileResp(ReactApplicationContext reactApplicationContext, String str, ResponseBody responseBody, String str2, boolean z) {
        this.rctContext = reactApplicationContext;
        this.mTaskId = str;
        this.originalBody = responseBody;
        this.mPath = str2;
        this.isEndMarkerReceived = false;
        if (str2 != null) {
            boolean z2 = !z;
            String replace = str2.replace("?append=true", "");
            this.mPath = replace;
            File file = new File(replace);
            File parentFile = file.getParentFile();
            if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
                if (!file.exists()) {
                    file.createNewFile();
                }
                this.ofStream = new FileOutputStream(new File(replace), z2);
                return;
            }
            throw new IllegalStateException("Couldn't create dir: " + parentFile);
        }
    }

    public MediaType contentType() {
        return this.originalBody.contentType();
    }

    public long contentLength() {
        return this.originalBody.contentLength();
    }

    public boolean isDownloadComplete() {
        return this.bytesDownloaded == contentLength() || (contentLength() == -1 && this.isEndMarkerReceived);
    }

    public BufferedSource source() {
        return Okio.buffer((Source) new ProgressReportingSource());
    }

    private class ProgressReportingSource implements Source {
        public Timeout timeout() {
            return null;
        }

        private ProgressReportingSource() {
        }

        public long read(Buffer buffer, long j) {
            float f;
            int i = (int) j;
            try {
                byte[] bArr = new byte[i];
                long read = (long) ReactNativeBlobUtilFileResp.this.originalBody.byteStream().read(bArr, 0, i);
                ReactNativeBlobUtilFileResp reactNativeBlobUtilFileResp = ReactNativeBlobUtilFileResp.this;
                int i2 = (read > 0 ? 1 : (read == 0 ? 0 : -1));
                reactNativeBlobUtilFileResp.bytesDownloaded += i2 > 0 ? read : 0;
                if (i2 > 0) {
                    reactNativeBlobUtilFileResp.ofStream.write(bArr, 0, (int) read);
                } else if (reactNativeBlobUtilFileResp.contentLength() == -1 && read == -1) {
                    ReactNativeBlobUtilFileResp.this.isEndMarkerReceived = true;
                }
                ReactNativeBlobUtilProgressConfig reportProgress = ReactNativeBlobUtilReq.getReportProgress(ReactNativeBlobUtilFileResp.this.mTaskId);
                if (ReactNativeBlobUtilFileResp.this.contentLength() != 0) {
                    if (ReactNativeBlobUtilFileResp.this.contentLength() != -1) {
                        ReactNativeBlobUtilFileResp reactNativeBlobUtilFileResp2 = ReactNativeBlobUtilFileResp.this;
                        f = (float) (reactNativeBlobUtilFileResp2.bytesDownloaded / reactNativeBlobUtilFileResp2.contentLength());
                    } else {
                        f = ReactNativeBlobUtilFileResp.this.isEndMarkerReceived ? 1.0f : 0.0f;
                    }
                    if (reportProgress != null && reportProgress.shouldReport(f)) {
                        if (ReactNativeBlobUtilFileResp.this.contentLength() != -1) {
                            ReactNativeBlobUtilFileResp reactNativeBlobUtilFileResp3 = ReactNativeBlobUtilFileResp.this;
                            reportProgress(reactNativeBlobUtilFileResp3.mTaskId, reactNativeBlobUtilFileResp3.bytesDownloaded, reactNativeBlobUtilFileResp3.contentLength());
                        } else {
                            ReactNativeBlobUtilFileResp reactNativeBlobUtilFileResp4 = ReactNativeBlobUtilFileResp.this;
                            if (!reactNativeBlobUtilFileResp4.isEndMarkerReceived) {
                                reportProgress(reactNativeBlobUtilFileResp4.mTaskId, 0, reactNativeBlobUtilFileResp4.contentLength());
                            } else {
                                String str = reactNativeBlobUtilFileResp4.mTaskId;
                                long j2 = reactNativeBlobUtilFileResp4.bytesDownloaded;
                                reportProgress(str, j2, j2);
                            }
                        }
                    }
                }
                return read;
            } catch (Exception unused) {
                return -1;
            }
        }

        private void reportProgress(String str, long j, long j2) {
            WritableMap createMap = Arguments.createMap();
            createMap.putString("taskId", str);
            createMap.putString("written", String.valueOf(j));
            createMap.putString("total", String.valueOf(j2));
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) ReactNativeBlobUtilFileResp.this.rctContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress", createMap);
        }

        public void close() {
            ReactNativeBlobUtilFileResp.this.ofStream.close();
        }
    }
}
