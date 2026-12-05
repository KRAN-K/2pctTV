package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class gc5 {
    public static final fc5 a;
    public static final fc5 b;

    static {
        fc5 fc5Var = null;
        try {
            fc5Var = (fc5) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fc5Var;
        b = new fc5();
    }
}
