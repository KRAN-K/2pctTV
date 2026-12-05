package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qo extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo(int i, String str, String str2, String str3, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = i;
        this.S = str;
        this.T = str2;
        this.U = str3;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new qo(0, this.S, this.T, this.U, qj0Var);
            default:
                return new qo(1, this.S, this.T, this.U, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((qo) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        String str = this.U;
        String str2 = this.T;
        String str3 = this.S;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                cr crVar = cr.a;
                tw1 tw1Var = new tw1();
                tw1Var.y(str2, "currentPassword");
                tw1Var.y(str, "newPassword");
                return new em3(cr.f("/api/auth/password", str3, tw1Var, o.Y));
            default:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                cr crVar2 = cr.a;
                tw1 tw1Var2 = new tw1();
                tw1Var2.y(str3, "username");
                tw1Var2.y(str2, "recoveryCode");
                tw1Var2.y(str, "newPassword");
                cr.Z(tw1Var2, null);
                return new em3(cr.D("/api/auth/recover", tw1Var2, fq.a0));
        }
    }
}
