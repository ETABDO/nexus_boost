package com.example.gamingbooster.system;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;

public final class BatteryMonitor {
    public static final class Battery { public final int percent, temperatureC; public final boolean charging, hasTemperature;
        Battery(int p, int t, boolean c, boolean h) { percent=p; temperatureC=t; charging=c; hasTemperature=h; } }
    public Battery read(Context context) {
        Intent i=context.registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if(i==null) return new Battery(-1,0,false,false);
        int level=i.getIntExtra(BatteryManager.EXTRA_LEVEL,-1), scale=i.getIntExtra(BatteryManager.EXTRA_SCALE,-1);
        int temp=i.getIntExtra(BatteryManager.EXTRA_TEMPERATURE,-1), status=i.getIntExtra(BatteryManager.EXTRA_STATUS,-1);
        return new Battery(level>=0&&scale>0?level*100/scale:-1,temp/10,status==BatteryManager.BATTERY_STATUS_CHARGING||status==BatteryManager.BATTERY_STATUS_FULL,temp>=0);
    }
}
