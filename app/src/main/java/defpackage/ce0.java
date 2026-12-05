package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ce0 extends nx1 implements be0 {
    public ce0() {
        super(true);
        O(null);
    }

    @Override // defpackage.at0
    public final Object L(qj0 qj0Var) throws Throwable {
        Object objT = t(qj0Var);
        tk0 tk0Var = tk0.R;
        return objT;
    }

    public final boolean c0(Object obj) {
        Object objB0;
        do {
            objB0 = b0(I(), obj);
            if (objB0 == ki5.a) {
                return false;
            }
            if (objB0 == ki5.b) {
                return true;
            }
        } while (objB0 == ki5.c);
        return true;
    }

    @Override // defpackage.at0
    public final Object f() throws Throwable {
        Object objI = I();
        if (objI instanceof yt1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objI instanceof ie0) {
            throw ((ie0) objI).a;
        }
        return ki5.c(objI);
    }
}
