package defpackage;

import android.app.ActivityManager;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dz2 {
    public static volatile Boolean a;
    public static final ConcurrentHashMap.KeySetView b = ConcurrentHashMap.newKeySet();
    public static final Set c = cu3.i("audio/ac3", "audio/eac3", "audio/eac3-joc", "audio/vnd.dts", "audio/vnd.dts.hd", "audio/true-hd");
    public static final ki2 d = new ki2(22);

    public static boolean a(zc zcVar) {
        Object objA;
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        Object systemService = zcVar.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
            }
            objA = Long.valueOf(memoryInfo.totalMem / 1048576);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = 0L;
        }
        long jLongValue = ((Number) objA).longValue();
        boolean z = true;
        if ((activityManager == null || !activityManager.isLowRamDevice()) && (1 > jLongValue || jLongValue >= 3072)) {
            if ((activityManager != null ? activityManager.getMemoryClass() : 128) >= 256) {
                z = false;
            }
        }
        a = Boolean.valueOf(z);
        return z;
    }
}
