package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kc6 extends jk5 {
    public static final Unsafe b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new jc6());
        }
        try {
            d = unsafe.objectFieldOffset(oc6.class.getDeclaredField("U"));
            c = unsafe.objectFieldOffset(oc6.class.getDeclaredField("T"));
            e = unsafe.objectFieldOffset(oc6.class.getDeclaredField("S"));
            f = unsafe.objectFieldOffset(lc6.class.getDeclaredField("a"));
            g = unsafe.objectFieldOffset(lc6.class.getDeclaredField("b"));
            b = unsafe;
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        } catch (RuntimeException e4) {
            throw e4;
        }
    }

    @Override // defpackage.jk5
    public final gc6 e(oc6 oc6Var) {
        gc6 gc6Var;
        gc6 gc6Var2 = gc6.d;
        do {
            gc6Var = oc6Var.T;
            if (gc6Var2 == gc6Var) {
                break;
            }
        } while (!i(oc6Var, gc6Var, gc6Var2));
        return gc6Var;
    }

    @Override // defpackage.jk5
    public final lc6 f(oc6 oc6Var) {
        lc6 lc6Var;
        lc6 lc6Var2 = lc6.c;
        do {
            lc6Var = oc6Var.U;
            if (lc6Var2 == lc6Var) {
                break;
            }
        } while (!k(oc6Var, lc6Var, lc6Var2));
        return lc6Var;
    }

    @Override // defpackage.jk5
    public final void g(lc6 lc6Var, lc6 lc6Var2) {
        b.putObject(lc6Var, g, lc6Var2);
    }

    @Override // defpackage.jk5
    public final void h(lc6 lc6Var, Thread thread) {
        b.putObject(lc6Var, f, thread);
    }

    @Override // defpackage.jk5
    public final boolean i(oc6 oc6Var, gc6 gc6Var, gc6 gc6Var2) {
        return uc6.a(b, oc6Var, c, gc6Var, gc6Var2);
    }

    @Override // defpackage.jk5
    public final boolean j(oc6 oc6Var, Object obj, Object obj2) {
        return uc6.a(b, oc6Var, e, obj, obj2);
    }

    @Override // defpackage.jk5
    public final boolean k(oc6 oc6Var, lc6 lc6Var, lc6 lc6Var2) {
        return uc6.a(b, oc6Var, d, lc6Var, lc6Var2);
    }
}
