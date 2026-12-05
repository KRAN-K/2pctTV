package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vq extends v54 implements rf1 {
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq(String str, String str2, boolean z, String str3, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = str;
        this.S = str2;
        this.T = z;
        this.U = str3;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new vq(this.R, this.S, this.T, this.U, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((vq) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        cr crVar = cr.a;
        tw1 tw1Var = new tw1();
        tw1Var.y(this.R, "username");
        tw1Var.y(this.S, "password");
        tw1Var.z("termsAccepted", this.T);
        String str = this.U;
        if (str != null && !c24.J(str)) {
            tw1Var.y(str, "deviceId");
        }
        cr.Z(tw1Var, null);
        return new em3(cr.D("/api/auth/register", tw1Var, fq.c0));
    }
}
