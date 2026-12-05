package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ii extends v54 implements rf1 {
    public go2 R;
    public boolean S;
    public int T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new ii(this.U, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((ii) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        go2 go2Var3;
        tk0 tk0Var = tk0.R;
        int i = this.T;
        try {
            if (i == 0) {
                o56.d(obj);
                jo2 jo2Var = ni.f;
                this.R = jo2Var;
                z = this.U;
                this.S = z;
                this.T = 1;
                Object objD = jo2Var.d(this);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = this.R;
                try {
                    o56.d(obj);
                    go2Var3 = go2Var2;
                    ((jo2) go2Var3).e(null);
                    return pu4.a;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            z = this.S;
            go2 go2Var4 = this.R;
            o56.d(obj);
            go2Var = go2Var4;
            ni niVar = ni.a;
            this.R = go2Var;
            this.T = 2;
            if (niVar.c(z, false, this) != tk0Var) {
                go2Var3 = go2Var;
                ((jo2) go2Var3).e(null);
                return pu4.a;
            }
            return tk0Var;
        } catch (Throwable th3) {
            go2Var2 = go2Var;
            th = th3;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }
}
