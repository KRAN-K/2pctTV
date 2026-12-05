package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mz1 extends cm3 implements tf1 {
    public int R;
    public /* synthetic */ oo0 S;
    public final /* synthetic */ jf4 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz1(jf4 jf4Var, qj0 qj0Var) {
        super(3, qj0Var);
        this.T = jf4Var;
    }

    @Override // defpackage.tf1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        mz1 mz1Var = new mz1(this.T, (qj0) obj3);
        mz1Var.S = (oo0) obj;
        return mz1Var.invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        jf4 jf4Var = this.T;
        kj4 kj4Var = (kj4) jf4Var.T;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i == 0) {
            o56.d(obj);
            oo0 oo0Var = this.S;
            byte bH = kj4Var.H();
            if (bH == 1) {
                return jf4Var.y(true);
            }
            if (bH == 0) {
                return jf4Var.y(false);
            }
            if (bH != 6) {
                if (bH == 8) {
                    return jf4Var.x();
                }
                kj4.s(kj4Var, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.R = 1;
            obj = jf4.c(jf4Var, oo0Var, this);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return (jy1) obj;
    }
}
