package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qw0 extends sj0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ rw0 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw0(rw0 rw0Var, sj0 sj0Var) {
        super(sj0Var);
        this.S = rw0Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.a(null, this);
    }
}
