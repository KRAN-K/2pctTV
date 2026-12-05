package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xa4 {
    public static final ThreadLocal a = new ThreadLocal();

    public static m51 a() {
        ThreadLocal threadLocal = a;
        m51 m51Var = (m51) threadLocal.get();
        if (m51Var != null) {
            return m51Var;
        }
        pu puVar = new pu(Thread.currentThread());
        threadLocal.set(puVar);
        return puVar;
    }
}
