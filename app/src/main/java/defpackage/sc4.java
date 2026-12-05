package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sc4 extends sj0 {
    public me4 R;
    public String S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ me4 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc4(me4 me4Var, sj0 sj0Var) {
        super(sj0Var);
        this.V = me4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        return this.V.v(0, this, null);
    }
}
