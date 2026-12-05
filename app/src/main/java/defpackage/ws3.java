package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ws3 implements id2 {
    public final jd2 R;
    public final Object U;
    public d7 V;
    public ts3 W;
    public boolean X;
    public boolean Y;
    public final ArrayList S = new ArrayList();
    public final HashMap T = new HashMap();
    public p71[] Z = new p71[0];
    public no3[] a0 = new no3[0];
    public xc2[] b0 = new xc2[0];

    public ws3(jd2 jd2Var, Object obj, d7 d7Var) {
        this.R = jd2Var;
        this.U = obj;
        this.V = d7Var;
    }

    public final long a(ts3 ts3Var, long j) {
        if (j != Long.MIN_VALUE) {
            long jD = r66.d(j, ts3Var.S, this.V);
            if (jD < xs3.h(ts3Var, this.V)) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    public final void b(cj2 cj2Var) {
        cj2Var.releasePeriod(this.R);
    }

    @Override // defpackage.id2
    public final void f(jd2 jd2Var) {
        this.Y = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                return;
            }
            ts3 ts3Var = (ts3) arrayList.get(i);
            id2 id2Var = ts3Var.V;
            if (id2Var != null) {
                id2Var.f(ts3Var);
            }
            ts3Var.Y = true;
            i++;
        }
    }

    @Override // defpackage.yr3
    public final void s(zr3 zr3Var) {
        ts3 ts3Var = this.W;
        if (ts3Var == null) {
            return;
        }
        id2 id2Var = ts3Var.V;
        id2Var.getClass();
        id2Var.s(this.W);
    }
}
