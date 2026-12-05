package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ig1 implements xz {
    public final /* synthetic */ int R;
    public final /* synthetic */ s42 S;

    public /* synthetic */ ig1(s42 s42Var, int i) {
        this.R = i;
        this.S = s42Var;
    }

    @Override // defpackage.xz
    public final Object D(wz wzVar) {
        switch (this.R) {
            case 0:
                dp0 dp0Var = new dp0(wzVar, 19);
                rv0 rv0VarA = a66.a();
                s42 s42Var = this.S;
                s42Var.a(dp0Var, rv0VarA);
                return "transformVoidFuture [" + s42Var + "]";
            default:
                rv0 rv0VarA2 = a66.a();
                s42 s42Var2 = this.S;
                di5.g(false, s42Var2, wzVar, rv0VarA2);
                return "nonCancellationPropagating[" + s42Var2 + "]";
        }
    }
}
