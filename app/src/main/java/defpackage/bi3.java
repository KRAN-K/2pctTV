package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bi3 {
    public static final ci3 a;

    static {
        ci3 ci3Var = null;
        try {
            ci3Var = (ci3) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ci3Var == null) {
            ci3Var = new ci3();
        }
        a = ci3Var;
    }

    public static xa0 a(Class cls) {
        a.getClass();
        return new xa0(cls);
    }
}
