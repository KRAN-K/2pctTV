package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class el5 {
    public static final rk5 a = new rk5();
    public static final rk5 b;

    static {
        rk5 rk5Var = null;
        try {
            rk5Var = (rk5) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = rk5Var;
    }
}
