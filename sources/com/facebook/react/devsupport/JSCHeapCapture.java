package com.facebook.react.devsupport;

import com.facebook.fbreact.specs.NativeJSCHeapCaptureSpec;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.annotations.ReactModule;

@ReactModule(name = "JSCHeapCapture", needsEagerInit = true)
public class JSCHeapCapture extends NativeJSCHeapCaptureSpec {
    private CaptureCallback mCaptureInProgress;

    public interface CaptureCallback {
        void onFailure(CaptureException captureException);
    }

    public interface HeapCapture extends JavaScriptModule {
        void captureHeap(String str);
    }

    public static class CaptureException extends Exception {
        CaptureException(String str) {
            super(str);
        }
    }

    public JSCHeapCapture(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void captureHeap(java.lang.String r3, com.facebook.react.devsupport.JSCHeapCapture.CaptureCallback r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x003f }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x003f }
            r1.<init>()     // Catch:{ all -> 0x003f }
            r1.append(r3)     // Catch:{ all -> 0x003f }
            java.lang.String r3 = "/capture.json"
            r1.append(r3)     // Catch:{ all -> 0x003f }
            java.lang.String r3 = r1.toString()     // Catch:{ all -> 0x003f }
            r0.<init>(r3)     // Catch:{ all -> 0x003f }
            r0.delete()     // Catch:{ all -> 0x003f }
            com.facebook.react.bridge.ReactApplicationContext r3 = r2.getReactApplicationContextIfActiveOrWarn()     // Catch:{ all -> 0x003f }
            if (r3 == 0) goto L_0x003d
            java.lang.Class<com.facebook.react.devsupport.JSCHeapCapture$HeapCapture> r1 = com.facebook.react.devsupport.JSCHeapCapture.HeapCapture.class
            com.facebook.react.bridge.JavaScriptModule r3 = r3.getJSModule(r1)     // Catch:{ all -> 0x003f }
            com.facebook.react.devsupport.JSCHeapCapture$HeapCapture r3 = (com.facebook.react.devsupport.JSCHeapCapture.HeapCapture) r3     // Catch:{ all -> 0x003f }
            if (r3 != 0) goto L_0x0036
            com.facebook.react.devsupport.JSCHeapCapture$CaptureException r3 = new com.facebook.react.devsupport.JSCHeapCapture$CaptureException     // Catch:{ all -> 0x003f }
            java.lang.String r0 = "Heap capture js module not registered."
            r3.<init>(r0)     // Catch:{ all -> 0x003f }
            r4.onFailure(r3)     // Catch:{ all -> 0x003f }
            monitor-exit(r2)
            return
        L_0x0036:
            java.lang.String r4 = r0.getPath()     // Catch:{ all -> 0x003f }
            r3.captureHeap(r4)     // Catch:{ all -> 0x003f }
        L_0x003d:
            monitor-exit(r2)
            return
        L_0x003f:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.devsupport.JSCHeapCapture.captureHeap(java.lang.String, com.facebook.react.devsupport.JSCHeapCapture$CaptureCallback):void");
    }

    public synchronized void captureComplete(String str, String str2) {
    }
}
