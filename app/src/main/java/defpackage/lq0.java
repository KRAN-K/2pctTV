package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lq0 {
    public static final et0 a;

    static {
        String property;
        et0 et0Var;
        int i = f84.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            yr0 yr0Var = jw0.a;
            vj1 vj1Var = r72.a;
            vj1 vj1Var2 = vj1Var.V;
            et0Var = vj1Var;
            if (vj1Var == null) {
                et0Var = kq0.a0;
            }
        } else {
            et0Var = kq0.a0;
        }
        a = et0Var;
    }
}
