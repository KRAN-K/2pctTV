package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v64 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ u02 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v64(bf1 bf1Var, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        switch (i) {
            case 1:
                this.S = (u02) bf1Var;
                super(2, qj0Var);
                break;
            default:
                this.S = (u02) bf1Var;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r0v1, types: [bf1, u02] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new v64(this.S, qj0Var, 0);
            default:
                return new v64(this.S, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                v64 v64Var = (v64) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                v64Var.invokeSuspend(pu4Var);
                return pu4Var;
            default:
                v64 v64Var2 = (v64) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                v64Var2.invokeSuspend(pu4Var2);
                return pu4Var2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [bf1, u02] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        ?? r2 = this.S;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                r2.invoke();
                break;
            default:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                r2.invoke();
                break;
        }
        return pu4Var;
    }
}
