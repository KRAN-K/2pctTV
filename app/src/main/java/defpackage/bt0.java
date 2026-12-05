package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class bt0 extends b0 implements at0 {
    @Override // defpackage.at0
    public final Object L(qj0 qj0Var) throws Throwable {
        Object objT = t(qj0Var);
        tk0 tk0Var = tk0.R;
        return objT;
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
