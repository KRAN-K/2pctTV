package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gy5 extends pj5 {
    public static final Unsafe c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new fy5());
        }
        try {
            e = unsafe.objectFieldOffset(jy5.class.getDeclaredField("a0"));
            d = unsafe.objectFieldOffset(jy5.class.getDeclaredField("Z"));
            f = unsafe.objectFieldOffset(jy5.class.getDeclaredField("Y"));
            g = unsafe.objectFieldOffset(hy5.class.getDeclaredField("a"));
            h = unsafe.objectFieldOffset(hy5.class.getDeclaredField("b"));
            c = unsafe;
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        } catch (RuntimeException e4) {
            throw e4;
        }
    }

    @Override // defpackage.pj5
    public final cy5 o(jy5 jy5Var) {
        cy5 cy5Var;
        cy5 cy5Var2 = cy5.b;
        while (true) {
            cy5Var = jy5Var.Z;
            if (cy5Var2 == cy5Var) {
                break;
            }
            jy5 jy5Var2 = jy5Var;
            if (my5.a(c, jy5Var2, d, cy5Var, cy5Var2)) {
                break;
            }
            jy5Var = jy5Var2;
        }
        return cy5Var;
    }

    @Override // defpackage.pj5
    public final hy5 p(jy5 jy5Var) {
        hy5 hy5Var;
        hy5 hy5Var2 = hy5.c;
        do {
            hy5Var = jy5Var.a0;
            if (hy5Var2 == hy5Var) {
                break;
            }
        } while (!t(jy5Var, hy5Var, hy5Var2));
        return hy5Var;
    }

    @Override // defpackage.pj5
    public final void q(hy5 hy5Var, hy5 hy5Var2) {
        c.putObject(hy5Var, h, hy5Var2);
    }

    @Override // defpackage.pj5
    public final void r(hy5 hy5Var, Thread thread) {
        c.putObject(hy5Var, g, thread);
    }

    @Override // defpackage.pj5
    public final boolean s(jy5 jy5Var, Object obj, Object obj2) {
        return my5.a(c, jy5Var, f, obj, obj2);
    }

    @Override // defpackage.pj5
    public final boolean t(jy5 jy5Var, hy5 hy5Var, hy5 hy5Var2) {
        return my5.a(c, jy5Var, e, hy5Var, hy5Var2);
    }
}
