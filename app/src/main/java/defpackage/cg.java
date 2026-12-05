package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cg extends j86 {
    public static volatile cg b;
    public static final z7 c = new z7(1);
    public final js0 a = new js0();

    public static cg b() {
        if (b != null) {
            return b;
        }
        synchronized (cg.class) {
            try {
                if (b == null) {
                    b = new cg();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }
}
