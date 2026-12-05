package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jk4 extends sj0 {
    public Object R;
    public Object S;
    public String T;
    public StringBuilder U;
    public StringBuilder V;
    public int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ mk4 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk4(mk4 mk4Var, sj0 sj0Var) {
        super(sj0Var);
        this.Z = mk4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.c(null, null, this);
    }
}
