package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gb3 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ f40 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb3(f40 f40Var, int i) {
        super(1);
        this.R = i;
        this.S = f40Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                f40 f40Var = this.S;
                pu4 pu4Var = pu4.a;
                f40Var.resumeWith(pu4Var);
                return pu4Var;
            default:
                this.S.resumeWith(obj);
                return pu4.a;
        }
    }
}
