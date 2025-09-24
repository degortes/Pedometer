package com.capacitor.arestep;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

public class arestep implements SensorEventListener {

     private SensorManager sensorManager;
        private Sensor stepSensor;
        private int steps = 0;

        public interface StepListener {
            void onStepChanged(int steps);
        }

        private StepListener listener;

        public arestep(Context context, StepListener listener) {
            this.listener = listener;
            sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
            if (sensorManager != null) {
               stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);
               if (stepSensor == null) {
                   stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR);
               }

            }
        }

        public void start() {
            if (stepSensor != null) {
                sensorManager.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_UI);
            }
        }

        public void stop() {
            if (stepSensor != null) {
                sensorManager.unregisterListener(this);
            }
        }

        public int getCurrentSteps() {
            return steps;
        }

        @Override
        public void onSensorChanged(SensorEvent event) {
            steps = (int) event.values[0];
            if (listener != null) {
                listener.onStepChanged(steps);
            }
        }

        @Override
        public void onAccuracyChanged(Sensor sensor, int accuracy) { }

}
