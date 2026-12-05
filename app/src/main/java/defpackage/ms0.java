package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ms0 extends us0 implements Comparable {
    public final int V;
    public final boolean W;
    public final String X;
    public final qs0 Y;
    public final boolean Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final boolean d0;
    public final boolean e0;
    public final int f0;
    public final int g0;
    public final boolean h0;
    public final int i0;
    public final int j0;
    public final int k0;
    public final int l0;
    public final boolean m0;
    public final boolean n0;

    public ms0(int i, aj4 aj4Var, int i2, qs0 qs0Var, int i3, boolean z, ls0 ls0Var, int i4) {
        int i5;
        int iD;
        int iD2;
        super(i, aj4Var, i2);
        this.Y = qs0Var;
        boolean z2 = qs0Var.l0;
        st1 st1Var = qs0Var.r;
        st1 st1Var2 = qs0Var.n;
        int i6 = z2 ? 24 : 16;
        int i7 = 0;
        this.d0 = false;
        this.X = ws0.g(this.U.d);
        this.Z = ms.m(i3, false);
        int i8 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i8 >= st1Var2.size()) {
                iD = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iD = ws0.d(this.U, (String) st1Var2.get(i8), false);
                if (iD > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.b0 = i8;
        this.a0 = iD;
        int i9 = this.U.f;
        int i10 = qs0Var.o;
        this.c0 = (i9 == 0 || i9 != i10) ? Integer.bitCount(i9 & i10) : Integer.MAX_VALUE;
        mc1 mc1Var = this.U;
        int i11 = mc1Var.f;
        this.e0 = i11 == 0 || (i11 & 1) != 0;
        this.h0 = (mc1Var.e & 1) != 0;
        int i12 = mc1Var.A;
        this.i0 = i12;
        this.j0 = mc1Var.B;
        int i13 = mc1Var.i;
        this.k0 = i13;
        this.W = (i13 == -1 || i13 <= qs0Var.q) && (i12 == -1 || i12 <= qs0Var.p) && ls0Var.apply(mc1Var);
        String[] strArrD = lw4.D();
        int i14 = 0;
        while (true) {
            if (i14 >= strArrD.length) {
                iD2 = 0;
                i14 = Integer.MAX_VALUE;
                break;
            } else {
                iD2 = ws0.d(this.U, strArrD[i14], false);
                if (iD2 > 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.f0 = i14;
        this.g0 = iD2;
        for (int i15 = 0; i15 < st1Var.size(); i15++) {
            String str = this.U.m;
            if (str != null && str.equals(st1Var.get(i15))) {
                i5 = i15;
                break;
            }
        }
        this.l0 = i5;
        this.m0 = (i3 & 384) == 128;
        this.n0 = (i3 & 64) == 64;
        mc1 mc1Var2 = this.U;
        boolean z3 = this.W;
        qs0 qs0Var2 = this.Y;
        boolean z4 = qs0Var2.n0;
        hj4 hj4Var = qs0Var2.s;
        if (ms.m(i3, z4) && ((z3 || qs0Var2.k0) && (hj4Var.a != 2 || ws0.h(qs0Var2, i3, mc1Var2)))) {
            i7 = (!ms.m(i3, false) || !z3 || mc1Var2.i == -1 || qs0Var2.z || qs0Var2.y || (!qs0Var2.o0 && z) || hj4Var.a == 2 || (i6 & i3) == 0) ? 1 : 2;
        }
        this.V = i7;
    }

    @Override // defpackage.us0
    public final int a() {
        return this.V;
    }

    @Override // defpackage.us0
    public final boolean b(us0 us0Var) {
        int i;
        String str;
        ms0 ms0Var = (ms0) us0Var;
        mc1 mc1Var = ms0Var.U;
        this.Y.getClass();
        mc1 mc1Var2 = this.U;
        int i2 = mc1Var2.A;
        if (i2 == -1 || i2 != mc1Var.A) {
            return false;
        }
        return (this.d0 || ((str = mc1Var2.m) != null && TextUtils.equals(str, mc1Var.m))) && (i = mc1Var2.B) != -1 && i == mc1Var.B && this.m0 == ms0Var.m0 && this.n0 == ms0Var.n0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ms0 ms0Var) {
        boolean z = this.Z;
        boolean z2 = this.W;
        ov2 ov2VarA = (z2 && z) ? ws0.j : ws0.j.a();
        boolean z3 = ms0Var.Z;
        int i = ms0Var.k0;
        zd0 zd0VarC = zd0.a.c(z, z3);
        Integer numValueOf = Integer.valueOf(this.b0);
        Integer numValueOf2 = Integer.valueOf(ms0Var.b0);
        ep2 ep2Var = ep2.T;
        zd0 zd0VarB = zd0VarC.b(numValueOf, numValueOf2, ep2Var).a(this.a0, ms0Var.a0).a(this.c0, ms0Var.c0).c(this.h0, ms0Var.h0).c(this.e0, ms0Var.e0).b(Integer.valueOf(this.f0), Integer.valueOf(ms0Var.f0), ep2Var).a(this.g0, ms0Var.g0).c(z2, ms0Var.W).b(Integer.valueOf(this.l0), Integer.valueOf(ms0Var.l0), ep2Var);
        boolean z4 = this.Y.y;
        int i2 = this.k0;
        if (z4) {
            zd0VarB = zd0VarB.b(Integer.valueOf(i2), Integer.valueOf(i), ws0.j.a());
        }
        zd0 zd0VarB2 = zd0VarB.c(this.m0, ms0Var.m0).c(this.n0, ms0Var.n0).b(Integer.valueOf(this.i0), Integer.valueOf(ms0Var.i0), ov2VarA).b(Integer.valueOf(this.j0), Integer.valueOf(ms0Var.j0), ov2VarA);
        if (lw4.a(this.X, ms0Var.X)) {
            zd0VarB2 = zd0VarB2.b(Integer.valueOf(i2), Integer.valueOf(i), ov2VarA);
        }
        return zd0VarB2.e();
    }
}
