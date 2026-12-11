package com.example.gamingbooster.system;

import android.app.ActivityManager;
import android.content.Context;

public final class MemoryMonitor {
    public static final class Memory { public final long availableMb, totalMb; public final boolean low;
        Memory(long availableMb, long totalMb, boolean low) { this.availableMb=availableMb; this.totalMb=totalMb; this.low=low; } }
    public Memory read(Context context) {
        ActivityManager.MemoryInfo info = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE)).getMemoryInfo(info);
        return new Memory(info.availMem / 1048576L, info.totalMem / 1048576L, info.lowMemory);
    }
}
