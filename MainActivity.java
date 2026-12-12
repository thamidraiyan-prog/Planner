package com.myplanner.app;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(Bundle savedInstanceState) {
    registerPlugin(PhoneAlarmPlugin.class);
    registerPlugin(HomeWidgetPlugin.class);
    super.onCreate(savedInstanceState);
  }
}
