package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zz3 extends wc1 {
    public final /* synthetic */ vq3 b;
    public final /* synthetic */ c90 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(c90 c90Var, vq3 vq3Var, vq3 vq3Var2) {
        super(vq3Var);
        this.c = c90Var;
        this.b = vq3Var2;
    }

    @Override // defpackage.wc1, defpackage.vq3
    public final uq3 i(long j) {
        uq3 uq3VarI = this.b.i(j);
        xq3 xq3Var = uq3VarI.a;
        long j2 = xq3Var.a;
        long j3 = xq3Var.b;
        long j4 = this.c.S;
        xq3 xq3Var2 = new xq3(j2, j3 + j4);
        xq3 xq3Var3 = uq3VarI.b;
        return new uq3(xq3Var2, new xq3(xq3Var3.a, xq3Var3.b + j4));
    }
}
