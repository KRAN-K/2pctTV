package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class pf6 {
    public static final nf6 a = new nf6();
    public static final nf6 b;

    static {
        nf6 nf6Var = null;
        try {
            nf6Var = (nf6) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = nf6Var;
    }
}
