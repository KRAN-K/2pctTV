package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h51 extends j51 {
    public final f40 T;
    public final /* synthetic */ l51 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h51(l51 l51Var, long j, f40 f40Var) {
        super(j);
        this.U = l51Var;
        this.T = f40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.T.D(this.U, pu4.a);
    }

    @Override // defpackage.j51
    public final String toString() {
        return super.toString() + this.T;
    }
}
