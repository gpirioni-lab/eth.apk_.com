package im.status.ethereum.keycard;

import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;

public class EventEmitter {
    final Handler handler = new Handler(Looper.getMainLooper());
    private ReactContext reactContext;

    public EventEmitter(ReactContext reactContext2) {
        this.reactContext = reactContext2;
    }

    public void emit(String str, WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
    }
}
