package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zv1 extends sj0 {
    public int R;
    public final /* synthetic */ rf1 S;
    public final /* synthetic */ qj0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv1(qj0 qj0Var, kk0 kk0Var, rf1 rf1Var, qj0 qj0Var2) {
        super(qj0Var, kk0Var);
        this.S = rf1Var;
        this.T = qj0Var2;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.R = 2;
            o56.d(obj);
            return obj;
        }
        this.R = 1;
        o56.d(obj);
        rf1 rf1Var = this.S;
        xv1.d(rf1Var, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        ft4.b(2, rf1Var);
        return rf1Var.invoke(this.T, this);
    }
}
