package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class se1 extends RuntimeException {
    public final int R;
    public final Throwable S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se1(int i, Throwable th) {
        super(th);
        sc0.o(i, "callbackName");
        this.R = i;
        this.S = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.S;
    }
}
