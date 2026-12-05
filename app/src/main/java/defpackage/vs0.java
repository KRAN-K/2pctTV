package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vs0 extends us0 {
    public final boolean V;
    public final qs0 W;
    public final boolean X;
    public final boolean Y;
    public final boolean Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final boolean e0;
    public final boolean f0;
    public final int g0;
    public final boolean h0;
    public final boolean i0;
    public final int j0;

    /* JADX WARN: Code duplicated, block: B:115:0x0143  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:45:0x0070  */
    public vs0(int i, aj4 aj4Var, int i2, qs0 qs0Var, int i3, int i4, boolean z) {
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        mc1 mc1Var;
        int i7;
        int i8;
        int i9;
        mc1 mc1Var2;
        int i10;
        int i11;
        int i12;
        super(i, aj4Var, i2);
        this.W = qs0Var;
        boolean z4 = qs0Var.j0;
        st1 st1Var = qs0Var.l;
        int i13 = z4 ? 24 : 16;
        int i14 = 0;
        this.f0 = false;
        if (!z || (((i10 = (mc1Var2 = this.U).s) != -1 && i10 > qs0Var.a) || ((i11 = mc1Var2.t) != -1 && i11 > qs0Var.b))) {
            z2 = false;
        } else {
            float f = mc1Var2.u;
            if ((f == -1.0f || f <= qs0Var.c) && ((i12 = mc1Var2.i) == -1 || i12 <= qs0Var.d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.V = z2;
        if (!z || (((i7 = (mc1Var = this.U).s) != -1 && i7 < qs0Var.e) || ((i8 = mc1Var.t) != -1 && i8 < qs0Var.f))) {
            z3 = false;
        } else {
            float f2 = mc1Var.u;
            if ((f2 == -1.0f || f2 >= qs0Var.g) && ((i9 = mc1Var.i) == -1 || i9 >= qs0Var.h)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.X = z3;
        this.Y = ms.m(i3, false);
        mc1 mc1Var3 = this.U;
        float f3 = mc1Var3.u;
        this.Z = f3 != -1.0f && f3 >= 10.0f;
        this.a0 = mc1Var3.i;
        int i15 = mc1Var3.s;
        this.b0 = (i15 == -1 || (i6 = mc1Var3.t) == -1) ? -1 : i15 * i6;
        int i16 = mc1Var3.f;
        int i17 = qs0Var.m;
        ov2 ov2Var = ws0.j;
        int i18 = Integer.MAX_VALUE;
        this.d0 = (i16 == 0 || i16 != i17) ? Integer.bitCount(i17 & i16) : Integer.MAX_VALUE;
        int i19 = this.U.f;
        this.e0 = i19 == 0 || (i19 & 1) != 0;
        for (int i20 = 0; i20 < st1Var.size(); i20++) {
            String str = this.U.m;
            if (str != null && str.equals(st1Var.get(i20))) {
                i18 = i20;
                break;
            }
        }
        this.c0 = i18;
        this.h0 = (i3 & 384) == 128;
        this.i0 = (i3 & 64) == 64;
        mc1 mc1Var4 = this.U;
        String str2 = mc1Var4.m;
        if (str2 != null) {
            i5 = 4;
            switch (str2) {
                case "video/dolby-vision":
                    i5 = 5;
                    break;
                case "video/av01":
                    break;
                case "video/hevc":
                    i5 = 3;
                    break;
                case "video/avc":
                    i5 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i5 = 2;
                    break;
                default:
                    i5 = 0;
                    break;
            }
        } else {
            i5 = 0;
        }
        this.j0 = i5;
        boolean z5 = this.V;
        qs0 qs0Var2 = this.W;
        if ((mc1Var4.f & 16384) == 0 && ms.m(i3, qs0Var2.n0) && (z5 || qs0Var2.i0)) {
            i14 = (!ms.m(i3, false) || !this.X || !z5 || mc1Var4.i == -1 || qs0Var2.z || qs0Var2.y || (i13 & i3) == 0) ? 1 : 2;
        }
        this.g0 = i14;
    }

    public static int c(vs0 vs0Var, vs0 vs0Var2) {
        zd0 zd0VarB = zd0.a.c(vs0Var.Y, vs0Var2.Y).a(vs0Var.d0, vs0Var2.d0).c(vs0Var.e0, vs0Var2.e0).c(vs0Var.Z, vs0Var2.Z).c(vs0Var.V, vs0Var2.V).c(vs0Var.X, vs0Var2.X).b(Integer.valueOf(vs0Var.c0), Integer.valueOf(vs0Var2.c0), ep2.T);
        boolean z = vs0Var.h0;
        zd0 zd0VarC = zd0VarB.c(z, vs0Var2.h0);
        boolean z2 = vs0Var.i0;
        zd0 zd0VarC2 = zd0VarC.c(z2, vs0Var2.i0);
        if (z && z2) {
            zd0VarC2 = zd0VarC2.a(vs0Var.j0, vs0Var2.j0);
        }
        return zd0VarC2.e();
    }

    @Override // defpackage.us0
    public final int a() {
        return this.g0;
    }

    @Override // defpackage.us0
    public final boolean b(us0 us0Var) {
        vs0 vs0Var = (vs0) us0Var;
        if (!this.f0 && !lw4.a(this.U.m, vs0Var.U.m)) {
            return false;
        }
        this.W.getClass();
        return this.h0 == vs0Var.h0 && this.i0 == vs0Var.i0;
    }
}
