package com.myplanner.app;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "HomeWidget")
public class HomeWidgetPlugin extends Plugin {

  @PluginMethod
  public void update(PluginCall call) {
    try {
      Context c = getContext();
      SharedPreferences.Editor e = c.getSharedPreferences("planner_widget", Context.MODE_PRIVATE).edit();
      e.putString("title", call.getString("title", "My Planner"));
      for (int i = 0; i < 4; i++) {
        e.putString("l" + i, call.getString("l" + i, ""));
      }
      e.apply();
      AppWidgetManager m = AppWidgetManager.getInstance(c);
      int[] ids = m.getAppWidgetIds(new ComponentName(c, PlannerWidget.class));
      for (int id : ids) {
        PlannerWidget.render(c, m, id);
      }
      call.resolve();
    } catch (Exception ex) {
      call.reject(String.valueOf(ex.getMessage()));
    }
  }

  @PluginMethod
  public void pin(PluginCall call) {
    try {
      Context c = getContext();
      AppWidgetManager m = AppWidgetManager.getInstance(c);
      if (Build.VERSION.SDK_INT >= 26 && m.isRequestPinAppWidgetSupported()) {
        m.requestPinAppWidget(new ComponentName(c, PlannerWidget.class), null, null);
        call.resolve();
      } else {
        call.reject("Long-press your home screen, tap Widgets, then pick My Planner.");
      }
    } catch (Exception ex) {
      call.reject(String.valueOf(ex.getMessage()));
    }
  }
}
