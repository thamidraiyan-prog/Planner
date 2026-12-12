package com.myplanner.app;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

public class PlannerWidget extends AppWidgetProvider {

  static void render(Context c, AppWidgetManager m, int id) {
    SharedPreferences p = c.getSharedPreferences("planner_widget", Context.MODE_PRIVATE);
    RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_planner);
    v.setTextViewText(R.id.w_title, p.getString("title", "My Planner"));
    int[] ids = { R.id.w_l0, R.id.w_l1, R.id.w_l2, R.id.w_l3 };
    for (int i = 0; i < 4; i++) {
      String def = i == 0 ? "Open the app to load your tasks" : "";
      v.setTextViewText(ids[i], p.getString("l" + i, def));
    }
    Intent launch = c.getPackageManager().getLaunchIntentForPackage(c.getPackageName());
    if (launch != null) {
      PendingIntent pi = PendingIntent.getActivity(c, 0, launch, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
      v.setOnClickPendingIntent(R.id.w_root, pi);
    }
    m.updateAppWidget(id, v);
  }

  @Override
  public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
    for (int id : ids) {
      render(c, m, id);
    }
  }
}
