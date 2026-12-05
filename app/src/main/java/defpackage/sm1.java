package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sm1 implements no3 {
    public final int R;
    public final wm1 S;
    public int T = -1;

    public sm1(wm1 wm1Var, int i) {
        this.S = wm1Var;
        this.R = i;
    }

    @Override // defpackage.no3
    public final void a() throws IOException {
        int i = this.T;
        wm1 wm1Var = this.S;
        if (i == -2) {
            wm1Var.f();
            throw new am0(cd2.p("Unable to bind a sample queue to TrackGroup with MIME type ", wm1Var.z0.a(this.R).d[0].m, "."));
        }
        if (i == -1) {
            wm1Var.B();
        } else if (i != -3) {
            wm1Var.B();
            wm1Var.m0[i].s();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public final void b() {
        r26.c(this.T == -1);
        wm1 wm1Var = this.S;
        wm1Var.f();
        wm1Var.B0.getClass();
        int[] iArr = wm1Var.B0;
        int i = this.R;
        int i2 = iArr[i];
        if (i2 != -1) {
            boolean[] zArr = wm1Var.E0;
            if (zArr[i2]) {
                i2 = -2;
            } else {
                zArr[i2] = true;
            }
        } else if (wm1Var.A0.contains(wm1Var.z0.a(i))) {
            i2 = -3;
        } else {
            i2 = -2;
        }
        this.T = i2;
    }

    public final boolean c() {
        int i = this.T;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // defpackage.no3
    public final boolean f() {
        if (this.T == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i = this.T;
        wm1 wm1Var = this.S;
        return !wm1Var.x() && wm1Var.m0[i].q(wm1Var.K0);
    }

    @Override // defpackage.no3
    public final int k(long j) throws Throwable {
        if (!c()) {
            return 0;
        }
        int i = this.T;
        wm1 wm1Var = this.S;
        if (wm1Var.x()) {
            return 0;
        }
        vm1 vm1Var = wm1Var.m0[i];
        int iO = vm1Var.o(j, wm1Var.K0);
        wl1 wl1Var = (wl1) ft4.f(wm1Var.e0);
        if (wl1Var != null && !wl1Var.B0) {
            iO = Math.min(iO, wl1Var.e(i) - vm1Var.m());
        }
        vm1Var.z(iO);
        return iO;
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        mc1 mc1Var;
        if (this.T == -3) {
            io0Var.a(4);
            return -4;
        }
        if (c()) {
            int i2 = this.T;
            wm1 wm1Var = this.S;
            ArrayList arrayList = wm1Var.e0;
            if (!wm1Var.x()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((wl1) arrayList.get(i4)).b0;
                        int length = wm1Var.m0.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (wm1Var.E0[i6] && wm1Var.m0[i6].u() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    lw4.V(arrayList, 0, i4);
                    wl1 wl1Var = (wl1) arrayList.get(0);
                    mc1 mc1Var2 = wl1Var.U;
                    if (!mc1Var2.equals(wm1Var.x0)) {
                        wm1Var.b0.a(wm1Var.S, mc1Var2, wl1Var.V, wl1Var.W, wl1Var.X);
                    }
                    wm1Var.x0 = mc1Var2;
                }
                if (arrayList.isEmpty() || ((wl1) arrayList.get(0)).B0) {
                    int iV = wm1Var.m0[i2].v(rt0Var, io0Var, i, wm1Var.K0);
                    if (iV == -5) {
                        mc1 mc1VarD = (mc1) rt0Var.T;
                        mc1VarD.getClass();
                        if (i2 == wm1Var.s0) {
                            int iD = ex2.d(wm1Var.m0[i2].u());
                            while (i3 < arrayList.size() && ((wl1) arrayList.get(i3)).b0 != iD) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                mc1Var = ((wl1) arrayList.get(i3)).U;
                            } else {
                                mc1Var = wm1Var.w0;
                                mc1Var.getClass();
                            }
                            mc1VarD = mc1VarD.d(mc1Var);
                        }
                        rt0Var.T = mc1VarD;
                    }
                    return iV;
                }
            }
        }
        return -3;
    }
}
