package com.facebook.react.runtime;

import android.app.Activity;
import android.content.Context;
import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.JSEngineResolutionAlgorithm;
import com.facebook.react.MemoryPressureRouter;
import com.facebook.react.ReactHost;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.devsupport.DisabledDevSupportManager;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.interfaces.TaskInterface;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.runtime.internal.bolts.Task;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

public class ReactHostImpl implements ReactHost {
    private static final AtomicInteger mCounter = new AtomicInteger(0);
    private final AtomicReference mActivity;
    private final boolean mAllowPackagerServerAccess;
    private final Set mAttachedSurfaces;
    private final Executor mBGExecutor;
    private final Set mBeforeDestroyListeners;
    private final BridgelessAtomicRef mBridgelessReactContextRef;
    private final BridgelessReactStateTracker mBridgelessReactStateTracker;
    private final ComponentFactory mComponentFactory;
    private final Context mContext;
    private Task mDestroyTask;
    private final DevSupportManager mDevSupportManager;
    private final int mId;
    private JSEngineResolutionAlgorithm mJSEngineResolutionAlgorithm;
    private final AtomicReference mLastUsedActivity;
    private MemoryPressureListener mMemoryPressureListener;
    private final MemoryPressureRouter mMemoryPressureRouter;
    private final QueueThreadExceptionHandler mQueueThreadExceptionHandler;
    private final ReactHostDelegate mReactHostDelegate;
    private final Collection mReactInstanceEventListeners;
    private final BridgelessAtomicRef mReactInstanceTaskRef;
    private final ReactJsExceptionHandler mReactJsExceptionHandler;
    private final ReactLifecycleStateManager mReactLifecycleStateManager;
    private Task mReloadTask;
    private Task mStartTask;
    private final Executor mUIExecutor;
    private final boolean mUseDevSupport;

    private interface ReactInstanceTaskUnwrapper {
        ReactInstance unwrap(Task task, String str);
    }

    interface VeniceThenable {
    }

    public ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, boolean z, ReactJsExceptionHandler reactJsExceptionHandler, boolean z2) {
        this(context, reactHostDelegate, componentFactory, Executors.newSingleThreadExecutor(), Task.UI_THREAD_EXECUTOR, reactJsExceptionHandler, z, z2);
    }

    public ReactHostImpl(Context context, ReactHostDelegate reactHostDelegate, ComponentFactory componentFactory, Executor executor, Executor executor2, ReactJsExceptionHandler reactJsExceptionHandler, boolean z, boolean z2) {
        this.mAttachedSurfaces = Collections.synchronizedSet(new HashSet());
        this.mReactInstanceEventListeners = Collections.synchronizedList(new ArrayList());
        MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(Assertions.nullsafeFIXME((Object) null, "forResult parameter supports null, but is not annotated as @Nullable"));
        this.mReactInstanceTaskRef = new BridgelessAtomicRef(Task.forResult((Object) null));
        this.mBridgelessReactContextRef = new BridgelessAtomicRef();
        this.mActivity = new AtomicReference();
        this.mLastUsedActivity = new AtomicReference(new WeakReference((Object) null));
        BridgelessReactStateTracker bridgelessReactStateTracker = new BridgelessReactStateTracker(false);
        this.mBridgelessReactStateTracker = bridgelessReactStateTracker;
        this.mReactLifecycleStateManager = new ReactLifecycleStateManager(bridgelessReactStateTracker);
        this.mId = mCounter.getAndIncrement();
        this.mJSEngineResolutionAlgorithm = null;
        this.mBeforeDestroyListeners = Collections.synchronizedSet(new HashSet());
        this.mStartTask = null;
        this.mReloadTask = null;
        this.mDestroyTask = null;
        this.mContext = context;
        this.mReactHostDelegate = reactHostDelegate;
        this.mComponentFactory = componentFactory;
        this.mBGExecutor = executor;
        this.mUIExecutor = executor2;
        this.mReactJsExceptionHandler = reactJsExceptionHandler;
        this.mQueueThreadExceptionHandler = new ReactHostImpl$$ExternalSyntheticLambda0(this);
        this.mMemoryPressureRouter = new MemoryPressureRouter(context);
        this.mMemoryPressureListener = new ReactHostImpl$$ExternalSyntheticLambda1(this);
        this.mAllowPackagerServerAccess = z;
        this.mDevSupportManager = new DisabledDevSupportManager();
        this.mUseDevSupport = z2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(int i) {
        callWithExistingReactInstance("handleMemoryPressure(" + i + ")", new ReactHostImpl$$ExternalSyntheticLambda4(i));
    }

    public TaskInterface destroy(String str, Exception exc) {
        if (ReactFeatureFlags.enableBridgelessArchitectureNewCreateReloadDestroy) {
            return Task.call(new ReactHostImpl$$ExternalSyntheticLambda2(this, str, exc), this.mBGExecutor).continueWithTask(new ReactHostImpl$$ExternalSyntheticLambda3());
        }
        oldDestroy(str, exc);
        return Task.forResult((Void) Assertions.nullsafeFIXME((Object) null, "Empty Destroy Task"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Task lambda$destroy$9(String str, Exception exc) {
        if (this.mReloadTask == null) {
            return newGetOrCreateDestroyTask(str, exc);
        }
        log("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
        return this.mReloadTask.continueWithTask(new ReactHostImpl$$ExternalSyntheticLambda6(this, str, exc), this.mBGExecutor);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Task lambda$destroy$8(String str, Exception exc, Task task) {
        return newGetOrCreateDestroyTask(str, exc);
    }

    private void setCurrentActivity(Activity activity) {
        this.mActivity.set(activity);
        if (activity != null) {
            this.mLastUsedActivity.set(new WeakReference(activity));
        }
    }

    /* access modifiers changed from: package-private */
    public void handleHostException(Exception exc) {
        String str = "handleHostException(message = \"" + exc.getMessage() + "\")";
        log(str);
        destroy(str, exc);
        this.mReactHostDelegate.handleInstanceException(exc);
    }

    private void raiseSoftException(String str, String str2) {
        raiseSoftException(str, str2, (Throwable) null);
    }

    private void raiseSoftException(String str, String str2, Throwable th) {
        log(str, str2);
        if (!ReactFeatureFlags.enableBridgelessArchitectureSoftExceptions) {
            return;
        }
        if (th != null) {
            ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(str + ": " + str2, th));
            return;
        }
        ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(str + ": " + str2));
    }

    private Task callWithExistingReactInstance(String str, VeniceThenable veniceThenable) {
        return ((Task) this.mReactInstanceTaskRef.get()).onSuccess(new ReactHostImpl$$ExternalSyntheticLambda5(this, "callWithExistingReactInstance(" + str + ")", veniceThenable), this.mBGExecutor);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$callWithExistingReactInstance$21(String str, VeniceThenable veniceThenable, Task task) {
        MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(task.getResult());
        raiseSoftException(str, "Execute: ReactInstance null. Dropping work.");
        return Boolean.FALSE;
    }

    private void log(String str, String str2) {
        BridgelessReactStateTracker bridgelessReactStateTracker = this.mBridgelessReactStateTracker;
        bridgelessReactStateTracker.enterState("ReactHost{" + this.mId + "}." + str + ": " + str2);
    }

    private void log(String str) {
        BridgelessReactStateTracker bridgelessReactStateTracker = this.mBridgelessReactStateTracker;
        bridgelessReactStateTracker.enterState("ReactHost{" + this.mId + "}." + str);
    }

    private ReactInstanceTaskUnwrapper createReactInstanceUnwraper(String str, String str2, String str3) {
        return new ReactHostImpl$$ExternalSyntheticLambda13(this, str, str3, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ReactInstance lambda$createReactInstanceUnwraper$38(String str, String str2, String str3, Task task, String str4) {
        MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(task.getResult());
        MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(((Task) this.mReactInstanceTaskRef.get()).getResult());
        String str5 = "Stage: " + str4;
        String str6 = str + " reason: " + str2;
        if (task.isFaulted()) {
            Exception error = task.getError();
            raiseSoftException(str3, str + ": ReactInstance task faulted. " + str5 + ". " + ("Fault reason: " + error.getMessage()) + ". " + str6);
            return null;
        } else if (task.isCancelled()) {
            raiseSoftException(str3, str + ": ReactInstance task cancelled. " + str5 + ". " + str6);
            return null;
        } else {
            raiseSoftException(str3, str + ": ReactInstance task returned null. " + str5 + ". " + str6);
            return null;
        }
    }

    private Task newGetOrCreateDestroyTask(String str, Exception exc) {
        log("newGetOrCreateDestroyTask()");
        raiseSoftException("newGetOrCreateDestroyTask()", str, exc);
        ReactInstanceTaskUnwrapper createReactInstanceUnwraper = createReactInstanceUnwraper("Destroy", "newGetOrCreateDestroyTask()", str);
        if (this.mDestroyTask == null) {
            this.mDestroyTask = ((Task) this.mReactInstanceTaskRef.get()).continueWithTask(new ReactHostImpl$$ExternalSyntheticLambda7(this, createReactInstanceUnwraper, str), this.mUIExecutor).continueWithTask(new ReactHostImpl$$ExternalSyntheticLambda8(this, createReactInstanceUnwraper), this.mBGExecutor).continueWithTask(new ReactHostImpl$$ExternalSyntheticLambda9(this, createReactInstanceUnwraper), this.mUIExecutor).continueWithTask(new ReactHostImpl$$ExternalSyntheticLambda10(this, createReactInstanceUnwraper, str), this.mUIExecutor).continueWithTask(new ReactHostImpl$$ExternalSyntheticLambda11(this, createReactInstanceUnwraper), this.mBGExecutor).continueWith(new ReactHostImpl$$ExternalSyntheticLambda12(this, str));
        }
        return this.mDestroyTask;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Task lambda$newGetOrCreateDestroyTask$46(ReactInstanceTaskUnwrapper reactInstanceTaskUnwrapper, String str, Task task) {
        log("newGetOrCreateDestroyTask()", "Starting React Native destruction");
        reactInstanceTaskUnwrapper.unwrap(task, "1: Starting destroy");
        if (this.mUseDevSupport) {
            log("newGetOrCreateDestroyTask()", "DevSupportManager cleanup");
            this.mDevSupportManager.stopInspector();
        }
        ReactContext reactContext = (ReactContext) this.mBridgelessReactContextRef.getNullable();
        if (reactContext == null) {
            raiseSoftException("newGetOrCreateDestroyTask()", "ReactContext is null. Destroy reason: " + str);
        }
        log("newGetOrCreateDestroyTask()", "Move ReactHost to onHostDestroy()");
        this.mReactLifecycleStateManager.moveToOnHostDestroy(reactContext);
        return Task.forResult((Object) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Task lambda$newGetOrCreateDestroyTask$47(ReactInstanceTaskUnwrapper reactInstanceTaskUnwrapper, Task task) {
        reactInstanceTaskUnwrapper.unwrap(task, "2: Stopping surfaces");
        raiseSoftException("newGetOrCreateDestroyTask()", "Skipping surface shutdown: ReactInstance null");
        return task;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Task lambda$newGetOrCreateDestroyTask$48(ReactInstanceTaskUnwrapper reactInstanceTaskUnwrapper, Task task) {
        HashSet<Function0> hashSet;
        reactInstanceTaskUnwrapper.unwrap(task, "3: Executing Before Destroy Listeners");
        synchronized (this.mBeforeDestroyListeners) {
            hashSet = new HashSet<>(this.mBeforeDestroyListeners);
        }
        for (Function0 invoke : hashSet) {
            invoke.invoke();
        }
        return task;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Task lambda$newGetOrCreateDestroyTask$49(ReactInstanceTaskUnwrapper reactInstanceTaskUnwrapper, String str, Task task) {
        reactInstanceTaskUnwrapper.unwrap(task, "4: Destroying ReactContext");
        ReactContext reactContext = (ReactContext) this.mBridgelessReactContextRef.getNullable();
        if (reactContext == null) {
            raiseSoftException("newGetOrCreateDestroyTask()", "ReactContext is null. Destroy reason: " + str);
        }
        log("newGetOrCreateDestroyTask()", "Destroying MemoryPressureRouter");
        this.mMemoryPressureRouter.destroy(this.mContext);
        if (reactContext != null) {
            log("newGetOrCreateDestroyTask()", "Destroying ReactContext");
            reactContext.destroy();
        }
        setCurrentActivity((Activity) null);
        ResourceDrawableIdHelper.getInstance().clear();
        return task;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Task lambda$newGetOrCreateDestroyTask$50(ReactInstanceTaskUnwrapper reactInstanceTaskUnwrapper, Task task) {
        reactInstanceTaskUnwrapper.unwrap(task, "5: Destroying ReactInstance");
        raiseSoftException("newGetOrCreateDestroyTask()", "Skipping ReactInstance.destroy(): ReactInstance null");
        log("newGetOrCreateDestroyTask()", "Resetting ReactContext ref ");
        this.mBridgelessReactContextRef.reset();
        log("newGetOrCreateDestroyTask()", "Resetting ReactInstance task ref");
        this.mReactInstanceTaskRef.reset();
        log("newGetOrCreateDestroyTask()", "Resetting Preload task ref");
        this.mStartTask = null;
        log("newGetOrCreateDestroyTask()", "Resetting destroy task ref");
        this.mDestroyTask = null;
        return task;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void lambda$newGetOrCreateDestroyTask$51(String str, Task task) {
        if (task.isFaulted()) {
            Exception error = task.getError();
            raiseSoftException("newGetOrCreateDestroyTask()", "React destruction failed. ReactInstance task faulted. Fault reason: " + error.getMessage() + ". Destroy reason: " + str, task.getError());
        }
        if (!task.isCancelled()) {
            return null;
        }
        raiseSoftException("newGetOrCreateDestroyTask()", "React destruction failed. ReactInstance task cancelled. Destroy reason: " + str);
        return null;
    }

    private void oldDestroy(String str, Exception exc) {
        log("oldDestroy()");
        raiseSoftException("oldDestroy()", str, exc);
        synchronized (this.mReactInstanceTaskRef) {
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(((Task) this.mReactInstanceTaskRef.get()).getResult());
        }
    }

    public void setJSEngineResolutionAlgorithm(JSEngineResolutionAlgorithm jSEngineResolutionAlgorithm) {
        this.mJSEngineResolutionAlgorithm = jSEngineResolutionAlgorithm;
    }
}
