package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v55 extends v54 implements tf1 {
    public int R;
    public /* synthetic */ lb1 S;
    public /* synthetic */ Object[] T;

    @Override // defpackage.tf1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        v55 v55Var = new v55(3, (qj0) obj3);
        v55Var.S = (lb1) obj;
        v55Var.T = (Object[]) obj2;
        return v55Var.invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        qi0 qi0Var;
        qi0 qi0Var2;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i == 0) {
            o56.d(obj);
            lb1 lb1Var = this.S;
            qi0[] qi0VarArr = (qi0[]) this.T;
            int length = qi0VarArr.length;
            int i2 = 0;
            while (true) {
                qi0Var = oi0.a;
                if (i2 >= length) {
                    qi0Var2 = null;
                    break;
                }
                qi0Var2 = qi0VarArr[i2];
                if (!xv1.a(qi0Var2, qi0Var)) {
                    break;
                }
                i2++;
            }
            if (qi0Var2 != null) {
                qi0Var = qi0Var2;
            }
            this.R = 1;
            if (lb1Var.a(qi0Var, this) == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return pu4.a;
    }
}
