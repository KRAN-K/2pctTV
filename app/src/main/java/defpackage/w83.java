package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w83 extends sj0 {
    public x83 R;
    public String S;
    public /* synthetic */ Object T;
    public final /* synthetic */ x83 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(x83 x83Var, sj0 sj0Var) {
        super(sj0Var);
        this.U = x83Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.e(null, this);
    }
}
