package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z1 {
    public static final z1 b;
    public static final z1 c;
    public final Throwable a;

    static {
        if (f2.U) {
            c = null;
            b = null;
        } else {
            c = new z1(false, null);
            b = new z1(true, null);
        }
    }

    public z1(boolean z, Throwable th) {
        this.a = th;
    }
}
