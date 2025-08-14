package com.clipsub.RNShake;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.facebook.infer.annotation.Assertions;
import java.util.concurrent.TimeUnit;

public class CustomShakeDetector implements SensorEventListener {
    private static final long MIN_TIME_BETWEEN_SAMPLES_NS;
    private static final float SHAKING_WINDOW_NS;
    private static final long VISIBLE_TIME_RANGE_NS;
    private int mCurrentIndex;
    private long mLastShakeTimestamp;
    private long mLastTimestamp;
    private double[] mMagnitudes;
    private int mMinNumShakes;
    private int mNumShakes;
    private SensorManager mSensorManager;
    private final ShakeListener mShakeListener;
    private long[] mTimestamps;

    public interface ShakeListener {
        void onShake();
    }

    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    static {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        MIN_TIME_BETWEEN_SAMPLES_NS = timeUnit.convert(20, timeUnit2);
        VISIBLE_TIME_RANGE_NS = timeUnit.convert(250, timeUnit2);
        SHAKING_WINDOW_NS = (float) timeUnit.convert(3, TimeUnit.SECONDS);
    }

    public CustomShakeDetector(ShakeListener shakeListener, int i) {
        this.mShakeListener = shakeListener;
        this.mMinNumShakes = i;
    }

    public void start(SensorManager sensorManager) {
        Assertions.assertNotNull(sensorManager);
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        if (defaultSensor != null) {
            this.mSensorManager = sensorManager;
            this.mLastTimestamp = -1;
            this.mCurrentIndex = 0;
            this.mMagnitudes = new double[40];
            this.mTimestamps = new long[40];
            sensorManager.registerListener(this, defaultSensor, 2);
            this.mNumShakes = 0;
            this.mLastShakeTimestamp = 0;
        }
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.timestamp - this.mLastTimestamp >= MIN_TIME_BETWEEN_SAMPLES_NS) {
            Assertions.assertNotNull(this.mTimestamps);
            Assertions.assertNotNull(this.mMagnitudes);
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            long j = sensorEvent.timestamp;
            this.mLastTimestamp = j;
            long[] jArr = this.mTimestamps;
            int i = this.mCurrentIndex;
            jArr[i] = j;
            this.mMagnitudes[i] = Math.sqrt((double) ((f * f) + (f2 * f2) + (f3 * f3)));
            maybeDispatchShake(sensorEvent.timestamp);
            this.mCurrentIndex = (this.mCurrentIndex + 1) % 40;
        }
    }

    private void maybeDispatchShake(long j) {
        Assertions.assertNotNull(this.mTimestamps);
        Assertions.assertNotNull(this.mMagnitudes);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 40; i3++) {
            int i4 = ((this.mCurrentIndex - i3) + 40) % 40;
            if (j - this.mTimestamps[i4] < VISIBLE_TIME_RANGE_NS) {
                i2++;
                if (this.mMagnitudes[i4] >= 25.0d) {
                    i++;
                }
            }
        }
        if (((double) i) / ((double) i2) > 0.6d) {
            if (j - this.mLastShakeTimestamp >= VISIBLE_TIME_RANGE_NS) {
                this.mNumShakes++;
            }
            this.mLastShakeTimestamp = j;
            if (this.mNumShakes >= this.mMinNumShakes) {
                this.mNumShakes = 0;
                this.mLastShakeTimestamp = 0;
                this.mShakeListener.onShake();
            }
        }
        if (((float) (j - this.mLastShakeTimestamp)) > SHAKING_WINDOW_NS) {
            this.mNumShakes = 0;
            this.mLastShakeTimestamp = 0;
        }
    }
}
