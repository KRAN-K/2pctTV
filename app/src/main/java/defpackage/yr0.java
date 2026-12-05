package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yr0 extends lp3 {
    public static final yr0 U;

    static {
        int i = n94.c;
        int i2 = n94.d;
        long j = n94.e;
        String str = n94.a;
        yr0 yr0Var = new yr0();
        yr0Var.T = new rk0(i, i2, j, str);
        U = yr0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.mk0
    public final String toString() {
        return "Dispatchers.Default";
    }
}
