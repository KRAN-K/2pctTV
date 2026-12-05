package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class or implements bn0 {
    public final boolean R;
    public final ArrayList S = new ArrayList(1);
    public int T;
    public in0 U;

    public or(boolean z) {
        this.R = z;
    }

    public final void a(int i) {
        in0 in0Var = this.U;
        int i2 = lw4.a;
        for (int i3 = 0; i3 < this.T; i3++) {
            pj4 pj4Var = (pj4) this.S.get(i3);
            boolean z = this.R;
            pp0 pp0Var = (pp0) pj4Var;
            synchronized (pp0Var) {
                dj3 dj3Var = pp0.n;
                if (z && (in0Var.h & 8) != 8) {
                    pp0Var.h += (long) i;
                }
            }
        }
    }

    public final void c() {
        in0 in0Var = this.U;
        int i = lw4.a;
        for (int i2 = 0; i2 < this.T; i2++) {
            pj4 pj4Var = (pj4) this.S.get(i2);
            boolean z = this.R;
            pp0 pp0Var = (pp0) pj4Var;
            synchronized (pp0Var) {
                try {
                    dj3 dj3Var = pp0.n;
                    if (z && (in0Var.h & 8) != 8) {
                        r26.g(pp0Var.f > 0);
                        ((i74) pp0Var.c).getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i3 = (int) (jElapsedRealtime - pp0Var.g);
                        pp0Var.i += (long) i3;
                        long j = pp0Var.j;
                        long j2 = pp0Var.h;
                        pp0Var.j = j + j2;
                        if (i3 > 0) {
                            pp0Var.e.a((j2 * 8000.0f) / i3, (int) Math.sqrt(j2));
                            if (pp0Var.i >= 2000 || pp0Var.j >= 524288) {
                                pp0Var.k = (long) pp0Var.e.b();
                            }
                            pp0Var.b(i3, pp0Var.h, pp0Var.k);
                            pp0Var.g = jElapsedRealtime;
                            pp0Var.h = 0L;
                        }
                        pp0Var.f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.U = null;
    }

    @Override // defpackage.bn0
    public final void f(pj4 pj4Var) {
        pj4Var.getClass();
        ArrayList arrayList = this.S;
        if (arrayList.contains(pj4Var)) {
            return;
        }
        arrayList.add(pj4Var);
        this.T++;
    }

    public final void g() {
        for (int i = 0; i < this.T; i++) {
            ((pj4) this.S.get(i)).getClass();
        }
    }

    public final void h(in0 in0Var) {
        this.U = in0Var;
        for (int i = 0; i < this.T; i++) {
            pj4 pj4Var = (pj4) this.S.get(i);
            boolean z = this.R;
            pp0 pp0Var = (pp0) pj4Var;
            synchronized (pp0Var) {
                try {
                    dj3 dj3Var = pp0.n;
                    if (z && (in0Var.h & 8) != 8) {
                        if (pp0Var.f == 0) {
                            ((i74) pp0Var.c).getClass();
                            pp0Var.g = SystemClock.elapsedRealtime();
                        }
                        pp0Var.f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
