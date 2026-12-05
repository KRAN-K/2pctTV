package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ss0 extends us0 implements Comparable {
    public final int V;
    public final boolean W;
    public final boolean X;
    public final boolean Y;
    public final int Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final boolean d0;

    public ss0(int i, aj4 aj4Var, int i2, qs0 qs0Var, int i3, String str) {
        int iD;
        super(i, aj4Var, i2);
        int i4 = 0;
        this.W = ms.m(i3, false);
        int i5 = this.U.e;
        int i6 = qs0Var.v;
        st1 st1Var = qs0Var.t;
        int i7 = i5 & (~i6);
        this.X = (i7 & 1) != 0;
        this.Y = (i7 & 2) != 0;
        st1 st1VarQ = st1Var.isEmpty() ? st1.q("") : st1Var;
        int i8 = 0;
        while (true) {
            if (i8 >= st1VarQ.size()) {
                iD = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iD = ws0.d(this.U, (String) st1VarQ.get(i8), qs0Var.w);
                if (iD > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.Z = i8;
        this.a0 = iD;
        int i9 = this.U.f;
        int i10 = qs0Var.u;
        ov2 ov2Var = ws0.j;
        int iBitCount = (i9 == 0 || i9 != i10) ? Integer.bitCount(i9 & i10) : Integer.MAX_VALUE;
        this.b0 = iBitCount;
        this.d0 = (this.U.f & 1088) != 0;
        int iD2 = ws0.d(this.U, str, ws0.g(str) == null);
        this.c0 = iD2;
        boolean z = iD > 0 || (st1Var.isEmpty() && iBitCount > 0) || this.X || (this.Y && iD2 > 0);
        if (ms.m(i3, qs0Var.n0) && z) {
            i4 = 1;
        }
        this.V = i4;
    }

    @Override // defpackage.us0
    public final int a() {
        return this.V;
    }

    @Override // defpackage.us0
    public final /* bridge */ /* synthetic */ boolean b(us0 us0Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ss0 ss0Var) {
        zd0 zd0VarC = zd0.a.c(this.W, ss0Var.W);
        Integer numValueOf = Integer.valueOf(this.Z);
        Integer numValueOf2 = Integer.valueOf(ss0Var.Z);
        ep2 ep2Var = ep2.S;
        ep2 ep2Var2 = ep2.T;
        zd0 zd0VarB = zd0VarC.b(numValueOf, numValueOf2, ep2Var2);
        int i = ss0Var.a0;
        int i2 = this.a0;
        zd0 zd0VarA = zd0VarB.a(i2, i);
        int i3 = ss0Var.b0;
        int i4 = this.b0;
        zd0 zd0VarC2 = zd0VarA.a(i4, i3).c(this.X, ss0Var.X);
        Boolean boolValueOf = Boolean.valueOf(this.Y);
        Boolean boolValueOf2 = Boolean.valueOf(ss0Var.Y);
        if (i2 != 0) {
            ep2Var = ep2Var2;
        }
        zd0 zd0VarA2 = zd0VarC2.b(boolValueOf, boolValueOf2, ep2Var).a(this.c0, ss0Var.c0);
        if (i4 == 0) {
            zd0VarA2 = zd0VarA2.d(this.d0, ss0Var.d0);
        }
        return zd0VarA2.e();
    }
}
