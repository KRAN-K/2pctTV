package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nj0 implements sk0 {
    public final kk0 R;

    public nj0(kk0 kk0Var) {
        this.R = kk0Var;
    }

    @Override // defpackage.sk0
    public final kk0 g() {
        return this.R;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.R + ')';
    }
}
