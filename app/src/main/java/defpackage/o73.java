package defpackage;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o73 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void a(String str, String str2) {
        xv1.f(str, "url");
        ConcurrentHashMap concurrentHashMap = a;
        if (concurrentHashMap.size() >= 40) {
            concurrentHashMap.entrySet().removeIf(new m73(0, new n73(0, SystemClock.elapsedRealtime())));
            if (concurrentHashMap.size() >= 40) {
                concurrentHashMap.clear();
            }
        }
        concurrentHashMap.put(str, new qw2(Long.valueOf(SystemClock.elapsedRealtime()), str2));
    }
}
