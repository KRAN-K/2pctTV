package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class db5 {
    public static final cb5 a = new cb5();
    public static final cb5 b;

    static {
        cb5 cb5Var = null;
        try {
            cb5Var = (cb5) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = cb5Var;
    }
}
