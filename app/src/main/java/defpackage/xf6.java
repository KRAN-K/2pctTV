package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xf6 extends je6 {
    private static final Map zzb = new ConcurrentHashMap();
    protected ri6 zzc;
    private int zzd;

    public xf6() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = ri6.e;
    }

    public static gg6 b(gg6 gg6Var) {
        int size = gg6Var.size();
        return gg6Var.zzg(size == 0 ? 10 : size + size);
    }

    public static Object c(Method method, xf6 xf6Var, Object... objArr) {
        try {
            return method.invoke(xf6Var, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void e(Class cls, xf6 xf6Var) {
        xf6Var.d();
        zzb.put(cls, xf6Var);
    }

    public static xf6 k(Class cls) {
        Map map = zzb;
        xf6 xf6Var = (xf6) map.get(cls);
        if (xf6Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xf6Var = (xf6) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (xf6Var != null) {
            return xf6Var;
        }
        xf6 xf6Var2 = (xf6) ((xf6) ej6.g(cls)).h(6, null);
        if (xf6Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, xf6Var2);
        return xf6Var2;
    }

    @Override // defpackage.je6
    public final int a(ci6 ci6Var) {
        if (g()) {
            int iE = ci6Var.e(this);
            if (iE >= 0) {
                return iE;
            }
            throw new IllegalStateException(cd2.l(iE, "serialized size must be non-negative, was "));
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = ci6Var.e(this);
        if (iE2 < 0) {
            throw new IllegalStateException(cd2.l(iE2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iE2;
        return iE2;
    }

    public final void d() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return xh6.c.a(getClass()).d(this, (xf6) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean g() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object h(int i, xf6 xf6Var);

    public final int hashCode() {
        if (g()) {
            return xh6.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iF = xh6.c.a(getClass()).f(this);
        this.zza = iF;
        return iF;
    }

    public final int i() {
        if (g()) {
            int iE = xh6.c.a(getClass()).e(this);
            if (iE >= 0) {
                return iE;
            }
            throw new IllegalStateException(cd2.l(iE, "serialized size must be non-negative, was "));
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iE2 = xh6.c.a(getClass()).e(this);
        if (iE2 < 0) {
            throw new IllegalStateException(cd2.l(iE2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iE2;
        return iE2;
    }

    public final vf6 j() {
        return (vf6) h(5, null);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = kh6.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        kh6.c(this, sb, 0);
        return sb.toString();
    }
}
