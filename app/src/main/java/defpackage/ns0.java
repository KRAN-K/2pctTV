package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ns0 extends us0 implements Comparable {
    public final int V;
    public final int W;

    public ns0(int i, aj4 aj4Var, int i2, qs0 qs0Var, int i3) {
        int i4;
        super(i, aj4Var, i2);
        this.V = ms.m(i3, qs0Var.n0) ? 1 : 0;
        mc1 mc1Var = this.U;
        int i5 = mc1Var.s;
        int i6 = -1;
        if (i5 != -1 && (i4 = mc1Var.t) != -1) {
            i6 = i5 * i4;
        }
        this.W = i6;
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
    public final int compareTo(Object obj) {
        return Integer.compare(this.W, ((ns0) obj).W);
    }
}
