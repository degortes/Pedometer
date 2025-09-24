package com.capacitor.arestep;

import android.content.Context;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "arestep")
public class arestepPlugin extends Plugin implements arestep.StepListener {
      private arestep pedometer;

      @Override
      protected void handleOnStart() {
          super.handleOnStart();
          requestPermission();
      }

      private void requestPermission() {
          if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
              if (getContext().checkSelfPermission(android.Manifest.permission.ACTIVITY_RECOGNITION)
                      != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                  getActivity().requestPermissions(
                          new String[]{android.Manifest.permission.ACTIVITY_RECOGNITION}, 0);
              }
          }
      }
      // Avvia il pedometro
      @PluginMethod
      public void start(PluginCall call) {
          Context context = getContext();
          pedometer = new arestep(context, this);
          pedometer.start();
          call.resolve();
      }

      // Ferma il pedometro
      @PluginMethod
      public void stop(PluginCall call) {
          if (pedometer != null) pedometer.stop();
          call.resolve();
      }

      @PluginMethod
      public void getTotal(PluginCall call) {
          if (pedometer == null) {
              // Non è stato fatto start: ritorna zero
              JSObject ret = new JSObject();
              ret.put("steps", 0);
              call.resolve(ret);
          } else {
              // Il valore currentSteps lo ottieni dal pedometro
              int total = pedometer.getCurrentSteps();
              JSObject ret = new JSObject();
              ret.put("steps", total);
              call.resolve(ret);
          }
      }

      // Callback dal contapassi → notifica a JS
      @Override
      public void onStepChanged(int steps) {
          JSObject ret = new JSObject();
          ret.put("steps", steps);
          notifyListeners("stepUpdate", ret);
      }
    }
