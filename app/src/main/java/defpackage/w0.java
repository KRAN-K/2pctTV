package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends p16 {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new v0());
        }
        try {
            c = unsafe.objectFieldOffset(z0.class.getDeclaredField("T"));
            b = unsafe.objectFieldOffset(z0.class.getDeclaredField("S"));
            d = unsafe.objectFieldOffset(z0.class.getDeclaredField("R"));
            e = unsafe.objectFieldOffset(x0.class.getDeclaredField("a"));
            f = unsafe.objectFieldOffset(x0.class.getDeclaredField("b"));
            a = unsafe;
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // defpackage.p16
    public final boolean a(z0 z0Var, i0 i0Var, i0 i0Var2) {
        return t0.a(a, z0Var, b, i0Var, i0Var2);
    }

    @Override // defpackage.p16
    public final boolean b(z0 z0Var, Object obj, Object obj2) {
        return u0.a(a, z0Var, d, obj, obj2);
    }

    @Override // defpackage.p16
    public final boolean c(z0 z0Var, x0 x0Var, x0 x0Var2) {
        return s0.a(a, z0Var, c, x0Var, x0Var2);
    }

    @Override // defpackage.p16
    public final i0 d(z0 z0Var) {
        i0 i0Var;
        i0 i0Var2 = i0.d;
        do {
            i0Var = z0Var.S;
            if (i0Var2 == i0Var) {
                break;
            }
        } while (!a(z0Var, i0Var, i0Var2));
        return i0Var;
    }

    @Override // defpackage.p16
    public final x0 e(z0 z0Var) {
        x0 x0Var;
        x0 x0Var2 = x0.c;
        do {
            x0Var = z0Var.T;
            if (x0Var2 == x0Var) {
                break;
            }
        } while (!c(z0Var, x0Var, x0Var2));
        return x0Var;
    }

    @Override // defpackage.p16
    public final void f(x0 x0Var, x0 x0Var2) {
        a.putObject(x0Var, f, x0Var2);
    }

    @Override // defpackage.p16
    public final void g(x0 x0Var, Thread thread) {
        a.putObject(x0Var, e, thread);
    }
}
