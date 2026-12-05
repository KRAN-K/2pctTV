package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ec6 {
    public static final ec6 c;
    public static final ec6 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (oc6.V) {
            d = null;
            c = null;
        } else {
            d = new ec6(false, null);
            c = new ec6(true, null);
        }
    }

    public ec6(boolean z, Throwable th) {
        this.a = z;
        this.b = th;
    }
}
