package com.example.gamingbooster.system;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;

public final class ThermalMonitor {
    public String read(Context context) {
        if (Build.VERSION.SDK_INT < 29) return "État thermique indisponible (Android 10 requis)";
        PowerManager pm=(PowerManager)context.getSystemService(Context.POWER_SERVICE);
        switch(pm.getCurrentThermalStatus()) {
            case PowerManager.THERMAL_STATUS_NONE: return "Normal · source : Android";
            case PowerManager.THERMAL_STATUS_LIGHT: return "Légèrement chaud · source : Android";
            case PowerManager.THERMAL_STATUS_MODERATE: return "Chaleur modérée · faites une pause";
            case PowerManager.THERMAL_STATUS_SEVERE: return "Chaleur élevée · réduisez la charge";
            case PowerManager.THERMAL_STATUS_CRITICAL: return "Température critique · arrêtez la session";
            default: return "État thermique extrême · Android protège l’appareil";
        }
    }
}
