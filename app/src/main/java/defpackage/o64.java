package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o64 extends v54 implements df1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ tw1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o64(String str, tw1 tw1Var, qj0 qj0Var, int i) {
        super(1, qj0Var);
        this.R = i;
        this.T = str;
        this.U = tw1Var;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new o64(this.T, this.U, qj0Var, 0);
            default:
                return new o64(this.T, this.U, qj0Var, 1);
        }
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        qj0 qj0Var = (qj0) obj;
        switch (this.R) {
            case 0:
                break;
        }
        return ((o64) create(qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objX;
        Object objX2;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    this.S = 1;
                    objX = crVar.X(this.T, this.U, this);
                    if (objX == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objX = ((em3) obj).R;
                }
                return new em3(objX);
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    cr crVar2 = cr.a;
                    this.S = 1;
                    objX2 = crVar2.X(this.T, this.U, this);
                    if (objX2 == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objX2 = ((em3) obj).R;
                }
                return new em3(objX2);
        }
    }
}
