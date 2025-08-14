package com.reactnativecommunity.rctaudiotoolkit;

import android.annotation.TargetApi;
import android.content.ContextWrapper;
import android.media.MediaRecorder;
import android.net.Uri;
import android.util.Log;
import android.webkit.URLUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import im.status.ethereum.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

public class AudioRecorderModule extends ReactContextBaseJavaModule implements MediaRecorder.OnInfoListener, MediaRecorder.OnErrorListener {
    private static final String LOG_TAG = "AudioRecorderModule";
    private ReactApplicationContext context;
    /* access modifiers changed from: private */
    public int meteringFrameId = 0;
    private int meteringInterval = 0;
    /* access modifiers changed from: private */
    public MediaRecorder meteringRecorder = null;
    /* access modifiers changed from: private */
    public Integer meteringRecorderId = null;
    private Timer meteringUpdateTimer;
    Map<Integer, Boolean> recorderAutoDestroy = new HashMap();
    Map<Integer, Boolean> recorderPaused = new HashMap();
    Map<Integer, MediaRecorder> recorderPool = new HashMap();

    public String getName() {
        return "RCTAudioRecorder";
    }

    public AudioRecorderModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = reactApplicationContext;
    }

    /* access modifiers changed from: private */
    public void emitEvent(Integer num, String str, WritableMap writableMap) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("event", str);
        writableNativeMap.putMap("data", writableMap);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.context.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RCTAudioRecorderEvent:" + num, writableNativeMap);
    }

    private WritableMap errObj(String str, String str2) {
        String str3;
        WritableMap createMap = Arguments.createMap();
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int length = stackTrace.length;
            str3 = "";
            for (int i = 0; i < length; i++) {
                StackTraceElement stackTraceElement = stackTrace[i];
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append(stackTraceElement != null ? stackTraceElement.toString() : "null");
                sb.append("\n");
                str3 = sb.toString();
            }
        } catch (Exception unused) {
            str3 = "Exception occurred while parsing stack trace";
        }
        createMap.putString("err", str);
        createMap.putString("message", str2);
        createMap.putString("stackTrace", str3);
        Log.e(LOG_TAG, str2);
        Log.d(LOG_TAG, str3);
        return createMap;
    }

    private int formatFromName(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 96323:
                if (str.equals("aac")) {
                    c = 0;
                    break;
                }
                break;
            case 96710:
                if (str.equals("amr")) {
                    c = 1;
                    break;
                }
                break;
            case 108273:
                if (str.equals("mp4")) {
                    c = 2;
                    break;
                }
                break;
            case 109967:
                if (str.equals("ogg")) {
                    c = 3;
                    break;
                }
                break;
            case 3645337:
                if (str.equals("webm")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 6;
            case 1:
                return 4;
            case 2:
                return 2;
            case 3:
            case 4:
                return 9;
            default:
                Log.e(LOG_TAG, "Format with name " + str + " not found.");
                return 0;
        }
    }

    private int formatFromPath(String str) {
        return formatFromName(str.substring(str.lastIndexOf(46) + 1));
    }

    private int encoderFromName(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 96323:
                if (str.equals("aac")) {
                    c = 0;
                    break;
                }
                break;
            case 96710:
                if (str.equals("amr")) {
                    c = 1;
                    break;
                }
                break;
            case 108273:
                if (str.equals("mp4")) {
                    c = 2;
                    break;
                }
                break;
            case 109967:
                if (str.equals("ogg")) {
                    c = 3;
                    break;
                }
                break;
            case 3645337:
                if (str.equals("webm")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 3;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
            case 4:
                return 6;
            default:
                Log.e(LOG_TAG, "Encoder with name " + str + " not found.");
                return 0;
        }
    }

    private int encoderFromPath(String str) {
        return encoderFromName(str.substring(str.lastIndexOf(46) + 1));
    }

    private Uri uriFromPath(String str) {
        if (URLUtil.isValidUrl(str)) {
            return Uri.parse(str);
        }
        return Uri.fromFile(new File(new ContextWrapper(this.context).getFilesDir() + "/" + str));
    }

    private void startMeteringTimer(int i) {
        Timer timer = new Timer();
        this.meteringUpdateTimer = timer;
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                if (AudioRecorderModule.this.meteringRecorderId != null && AudioRecorderModule.this.meteringRecorder != null) {
                    WritableMap createMap = Arguments.createMap();
                    AudioRecorderModule audioRecorderModule = AudioRecorderModule.this;
                    int r2 = audioRecorderModule.meteringFrameId;
                    audioRecorderModule.meteringFrameId = r2 + 1;
                    createMap.putDouble("id", (double) r2);
                    int maxAmplitude = AudioRecorderModule.this.meteringRecorder.getMaxAmplitude();
                    if (maxAmplitude == 0) {
                        createMap.putInt("value", -160);
                        createMap.putInt("rawValue", 0);
                    } else {
                        createMap.putInt("rawValue", maxAmplitude);
                        createMap.putInt("value", (int) (Math.log10(((double) maxAmplitude) / 32767.0d) * 20.0d));
                    }
                    AudioRecorderModule audioRecorderModule2 = AudioRecorderModule.this;
                    audioRecorderModule2.emitEvent(audioRecorderModule2.meteringRecorderId, "meter", createMap);
                }
            }
        }, 0, (long) i);
    }

    private void stopMeteringTimer() {
        Timer timer = this.meteringUpdateTimer;
        if (timer != null) {
            timer.cancel();
            this.meteringUpdateTimer.purge();
            this.meteringUpdateTimer = null;
            this.meteringFrameId = 0;
        }
    }

    @ReactMethod
    public void destroy(Integer num, Callback callback) {
        MediaRecorder mediaRecorder = this.recorderPool.get(num);
        if (mediaRecorder != null) {
            mediaRecorder.release();
            this.recorderPool.remove(num);
            this.recorderAutoDestroy.remove(num);
            if (num == this.meteringRecorderId) {
                this.meteringRecorderId = null;
                this.meteringRecorder = null;
            }
            this.recorderPaused.remove(num);
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("message", "Destroyed recorder");
            emitEvent(num, "info", writableNativeMap);
        }
        if (callback != null) {
            callback.invoke(new Object[0]);
        }
    }

    private void destroy(Integer num) {
        destroy(num, (Callback) null);
    }

    @ReactMethod
    public void prepare(Integer num, String str, ReadableMap readableMap, Callback callback) {
        if (str == null || str.isEmpty()) {
            callback.invoke(errObj("invalidpath", "Provided path was empty"));
            return;
        }
        Log.d(LOG_TAG, "Releasing old recorder...");
        destroy(num);
        Uri uriFromPath = uriFromPath(str);
        Log.d(LOG_TAG, uriFromPath.getPath());
        MediaRecorder mediaRecorder = new MediaRecorder();
        mediaRecorder.setAudioSource(1);
        int formatFromPath = formatFromPath(str);
        int encoderFromPath = encoderFromPath(str);
        if (readableMap.hasKey("format")) {
            formatFromPath = formatFromName(readableMap.getString("format"));
        }
        if (readableMap.hasKey("encoder")) {
            encoderFromPath = encoderFromName(readableMap.getString("encoder"));
        }
        int i = readableMap.hasKey("bitrate") ? readableMap.getInt("bitrate") : 128000;
        int i2 = readableMap.hasKey("channels") ? readableMap.getInt("channels") : 2;
        int i3 = readableMap.hasKey("sampleRate") ? readableMap.getInt("sampleRate") : 44100;
        mediaRecorder.setOutputFormat(formatFromPath);
        mediaRecorder.setAudioEncoder(encoderFromPath);
        mediaRecorder.setAudioEncodingBitRate(i);
        mediaRecorder.setAudioChannels(i2);
        mediaRecorder.setAudioSamplingRate(i3);
        Log.d(LOG_TAG, "Recorder using options: (format: " + formatFromPath + ") (encoder: " + encoderFromPath + ") (bitrate: " + i + ") (channels: " + i2 + ") (sampleRate: " + i3 + ")");
        mediaRecorder.setOutputFile(uriFromPath.getPath());
        mediaRecorder.setOnErrorListener(this);
        mediaRecorder.setOnInfoListener(this);
        this.recorderPool.put(num, mediaRecorder);
        this.recorderAutoDestroy.put(num, Boolean.valueOf(readableMap.hasKey("autoDestroy") ? readableMap.getBoolean("autoDestroy") : true));
        this.recorderPaused.put(num, Boolean.FALSE);
        try {
            mediaRecorder.prepare();
            callback.invoke(null, uriFromPath.getPath());
        } catch (IOException e) {
            callback.invoke(errObj("preparefail", e.toString()));
        }
        if (readableMap.hasKey("meteringInterval")) {
            int i4 = readableMap.getInt("meteringInterval");
            if (this.meteringRecorderId != null) {
                Log.i(LOG_TAG, "multiple recorder metering are not currently supporter. Metering will be active on the last recorder.");
            }
            if (i4 <= 0) {
                Log.w(LOG_TAG, "metering interval must be grater then 0. Ignoring metering");
                return;
            }
            this.meteringRecorder = mediaRecorder;
            this.meteringRecorderId = num;
            this.meteringInterval = i4;
        }
    }

    @ReactMethod
    public void record(Integer num, Callback callback) {
        MediaRecorder mediaRecorder = this.recorderPool.get(num);
        if (mediaRecorder == null) {
            callback.invoke(errObj("notfound", "recorderId " + num + "not found."));
            return;
        }
        try {
            if (num == this.meteringRecorderId) {
                startMeteringTimer(this.meteringInterval);
            }
            if (this.recorderPaused.get(num).booleanValue()) {
                mediaRecorder.resume();
                this.recorderPaused.put(num, Boolean.FALSE);
            } else {
                mediaRecorder.start();
            }
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(errObj("startfail", e.toString()));
        }
    }

    @ReactMethod
    public void stop(Integer num, Callback callback) {
        MediaRecorder mediaRecorder = this.recorderPool.get(num);
        if (mediaRecorder == null) {
            callback.invoke(errObj("notfound", "recorderId " + num + "not found."));
            return;
        }
        try {
            if (num == this.meteringRecorderId) {
                stopMeteringTimer();
            }
            mediaRecorder.stop();
            if (this.recorderAutoDestroy.get(num).booleanValue()) {
                Log.d(LOG_TAG, "Autodestroying recorder...");
                destroy(num);
            }
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(errObj("stopfail", e.toString()));
        }
    }

    @ReactMethod
    public void pause(Integer num, Callback callback) {
        pause24(num, callback);
    }

    @TargetApi(24)
    private void pause24(Integer num, Callback callback) {
        MediaRecorder mediaRecorder = this.recorderPool.get(num);
        if (mediaRecorder == null) {
            callback.invoke(errObj("notfound", "recorderId " + num + "not found."));
            return;
        }
        try {
            if (num == this.meteringRecorderId) {
                stopMeteringTimer();
            }
            mediaRecorder.pause();
            this.recorderPaused.put(num, Boolean.TRUE);
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(errObj("stopfail", e.toString()));
        }
    }

    private Integer getRecorderId(MediaRecorder mediaRecorder) {
        for (Map.Entry next : this.recorderPool.entrySet()) {
            if (Objects.equals(mediaRecorder, next.getValue())) {
                return (Integer) next.getKey();
            }
        }
        return null;
    }

    public void onError(MediaRecorder mediaRecorder, int i, int i2) {
        Integer recorderId = getRecorderId(mediaRecorder);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("what", i);
        writableNativeMap.putInt("extra", i2);
        WritableNativeMap writableNativeMap2 = new WritableNativeMap();
        writableNativeMap2.putMap("err", writableNativeMap);
        writableNativeMap2.putString("message", "Android MediaRecorder error");
        emitEvent(recorderId, BuildConfig.LOG_LEVEL, writableNativeMap2);
        destroy(recorderId);
    }

    public void onInfo(MediaRecorder mediaRecorder, int i, int i2) {
        Integer recorderId = getRecorderId(mediaRecorder);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("what", i);
        writableNativeMap.putInt("extra", i2);
        WritableNativeMap writableNativeMap2 = new WritableNativeMap();
        writableNativeMap2.putMap("info", writableNativeMap);
        writableNativeMap2.putString("message", "Android MediaRecorder info");
        emitEvent(recorderId, "info", writableNativeMap2);
    }
}
