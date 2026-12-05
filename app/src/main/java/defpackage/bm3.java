package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bm3 extends nr {
    public bm3(qj0 qj0Var) {
        super(qj0Var);
        if (qj0Var != null && qj0Var.getContext() != h21.R) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // defpackage.qj0
    public kk0 getContext() {
        return h21.R;
    }
}
