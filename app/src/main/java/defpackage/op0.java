package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class op0 {
    public final /* synthetic */ pp0 a;

    public final void a(int i) {
        pp0 pp0Var = this.a;
        synchronized (pp0Var) {
            int i2 = pp0Var.m;
            if (i2 == 0 || pp0Var.d) {
                if (i2 == i) {
                    return;
                }
                pp0Var.m = i;
                if (i != 1 && i != 0 && i != 8) {
                    pp0Var.k = pp0Var.a(i);
                    ((i74) pp0Var.c).getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    pp0Var.b(pp0Var.f > 0 ? (int) (jElapsedRealtime - pp0Var.g) : 0, pp0Var.h, pp0Var.k);
                    pp0Var.g = jElapsedRealtime;
                    pp0Var.h = 0L;
                    pp0Var.j = 0L;
                    pp0Var.i = 0L;
                    xw3 xw3Var = pp0Var.e;
                    xw3Var.b.clear();
                    xw3Var.d = -1;
                    xw3Var.e = 0;
                    xw3Var.f = 0;
                }
            }
        }
    }
}
