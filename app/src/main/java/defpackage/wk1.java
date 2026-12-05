package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wk1 extends p45 {
    @Override // defpackage.ot0
    public final void a(ot0 ot0Var) {
        lr lrVar = (lr) this.b;
        int i = lrVar.s0;
        tt0 tt0Var = this.h;
        ArrayList arrayList = tt0Var.l;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            int i5 = ((tt0) obj).g;
            if (i3 == -1 || i5 < i3) {
                i3 = i5;
            }
            if (i2 < i5) {
                i2 = i5;
            }
        }
        if (i == 0 || i == 2) {
            tt0Var.d(i3 + lrVar.u0);
        } else {
            tt0Var.d(i2 + lrVar.u0);
        }
    }

    @Override // defpackage.p45
    public final void d() {
        ii0 ii0Var = this.b;
        if (ii0Var instanceof lr) {
            tt0 tt0Var = this.h;
            tt0Var.b = true;
            ArrayList arrayList = tt0Var.l;
            lr lrVar = (lr) ii0Var;
            int i = lrVar.s0;
            boolean z = lrVar.t0;
            int i2 = 0;
            if (i == 0) {
                tt0Var.e = 4;
                while (i2 < lrVar.r0) {
                    ii0 ii0Var2 = lrVar.q0[i2];
                    if (z || ii0Var2.g0 != 8) {
                        tt0 tt0Var2 = ii0Var2.d.h;
                        tt0Var2.k.add(tt0Var);
                        arrayList.add(tt0Var2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                tt0Var.e = 5;
                while (i2 < lrVar.r0) {
                    ii0 ii0Var3 = lrVar.q0[i2];
                    if (z || ii0Var3.g0 != 8) {
                        tt0 tt0Var3 = ii0Var3.d.i;
                        tt0Var3.k.add(tt0Var);
                        arrayList.add(tt0Var3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                tt0Var.e = 6;
                while (i2 < lrVar.r0) {
                    ii0 ii0Var4 = lrVar.q0[i2];
                    if (z || ii0Var4.g0 != 8) {
                        tt0 tt0Var4 = ii0Var4.e.h;
                        tt0Var4.k.add(tt0Var);
                        arrayList.add(tt0Var4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            tt0Var.e = 7;
            while (i2 < lrVar.r0) {
                ii0 ii0Var5 = lrVar.q0[i2];
                if (z || ii0Var5.g0 != 8) {
                    tt0 tt0Var5 = ii0Var5.e.i;
                    tt0Var5.k.add(tt0Var);
                    arrayList.add(tt0Var5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // defpackage.p45
    public final void e() {
        ii0 ii0Var = this.b;
        if (ii0Var instanceof lr) {
            int i = ((lr) ii0Var).s0;
            tt0 tt0Var = this.h;
            if (i == 0 || i == 1) {
                ii0Var.Y = tt0Var.g;
            } else {
                ii0Var.Z = tt0Var.g;
            }
        }
    }

    @Override // defpackage.p45
    public final void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.p45
    public final boolean k() {
        return false;
    }

    public final void m(tt0 tt0Var) {
        tt0 tt0Var2 = this.h;
        tt0Var2.k.add(tt0Var);
        tt0Var.l.add(tt0Var2);
    }
}
