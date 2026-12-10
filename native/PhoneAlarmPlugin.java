package com.myplanner.app;

import android.content.Intent;
import android.provider.AlarmClock;
import com.getcapacitor.JSArray;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.util.ArrayList;

@CapacitorPlugin(name = "PhoneAlarm")
public class PhoneAlarmPlugin extends Plugin {

  @PluginMethod
  public void setAlarm(PluginCall call) {
    try {
      int hour = call.getInt("hour", 7);
      int minutes = call.getInt("minutes", 0);
      String label = call.getString("label", "My Planner");
      Intent i = new Intent(AlarmClock.ACTION_SET_ALARM);
      i.putExtra(AlarmClock.EXTRA_HOUR, hour);
      i.putExtra(AlarmClock.EXTRA_MINUTES, minutes);
      i.putExtra(AlarmClock.EXTRA_MESSAGE, label);
      i.putExtra(AlarmClock.EXTRA_SKIP_UI, true);
      JSArray days = call.getArray("days");
      if (days != null && days.length() > 0) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int k = 0; k < days.length(); k++) {
          list.add(days.getInt(k));
        }
        i.putExtra(AlarmClock.EXTRA_DAYS, list);
      }
      i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
      getContext().startActivity(i);
      call.resolve();
    } catch (Exception e) {
      call.reject(String.valueOf(e.getMessage()));
    }
  }

  @PluginMethod
  public void showAlarms(PluginCall call) {
    try {
      Intent i = new Intent(AlarmClock.ACTION_SHOW_ALARMS);
      i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
      getContext().startActivity(i);
      call.resolve();
    } catch (Exception e) {
      call.reject(String.valueOf(e.getMessage()));
    }
  }
}
