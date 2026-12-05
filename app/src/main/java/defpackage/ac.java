package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ac extends sj0 {
    public Object R;
    public String S;
    public Object T;
    public Object U;
    public int V;
    public int W;
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ bc Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(bc bcVar, sj0 sj0Var) {
        super(sj0Var);
        this.Z = bcVar;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.e(null, null, 0, 0, null, this);
    }
}
