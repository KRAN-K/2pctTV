package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class m96 {
    public static volatile boolean a = true;

    public static o52 a(p71 p71Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = p71Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (p71Var.a(i2, jElapsedRealtime)) {
                i++;
            }
        }
        return new o52(1, 0, length, i);
    }
}
