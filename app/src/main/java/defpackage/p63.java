package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p63 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ yh3 U;
    public final /* synthetic */ yh3 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p63(long j, long j2, yh3 yh3Var, yh3 yh3Var2, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = j;
        this.T = j2;
        this.U = yh3Var;
        this.V = yh3Var2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new p63(this.S, this.T, this.U, this.V, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((p63) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.R;
        if (i == 0) {
            o56.d(obj);
            long j = (this.S - this.T) + ((long) 20);
            this.R = 1;
            if (x86.a(j, this) == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        this.U.R = null;
        bf1 bf1Var = (bf1) this.V.R;
        if (bf1Var != null) {
            bf1Var.invoke();
        }
        return pu4.a;
    }
}
