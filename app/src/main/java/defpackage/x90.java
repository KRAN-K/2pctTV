package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x90 extends sj0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ v01 S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x90(v01 v01Var, sj0 sj0Var) {
        super(sj0Var);
        this.S = v01Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        return this.S.p(null, null, false, this);
    }
}
