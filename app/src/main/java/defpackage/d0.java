package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public static final d0 c;
    public static final d0 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (z0.U) {
            d = null;
            c = null;
        } else {
            d = new d0(false, null);
            c = new d0(true, null);
        }
    }

    public d0(boolean z, Throwable th) {
        this.a = z;
        this.b = th;
    }
}
