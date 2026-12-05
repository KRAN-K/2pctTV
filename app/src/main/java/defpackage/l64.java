package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l64 extends v54 implements df1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l64(String str, qj0 qj0Var, int i) {
        super(1, qj0Var);
        this.R = i;
        this.T = str;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new l64(this.T, qj0Var, 0);
            default:
                return new l64(this.T, qj0Var, 1);
        }
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        qj0 qj0Var = (qj0) obj;
        switch (this.R) {
            case 0:
                break;
        }
        return ((l64) create(qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objP;
        Object objK;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    this.S = 1;
                    objP = crVar.P(this.T, this);
                    if (objP == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objP = ((em3) obj).R;
                }
                return new em3(objP);
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    cr crVar2 = cr.a;
                    this.S = 1;
                    objK = crVar2.K(this.T, this);
                    if (objK == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objK = ((em3) obj).R;
                }
                return new em3(objK);
        }
    }
}
