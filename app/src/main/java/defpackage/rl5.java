package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class rl5 extends fj5 {
    private static final Map zzb = new ConcurrentHashMap();
    protected br5 zzc;
    private int zzd;

    public rl5() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = br5.e;
    }

    public static rl5 g(Class cls) {
        Map map = zzb;
        rl5 rl5Var = (rl5) map.get(cls);
        if (rl5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                rl5Var = (rl5) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (rl5Var != null) {
            return rl5Var;
        }
        rl5 rl5Var2 = (rl5) ((rl5) cs5.g(cls)).d(6);
        if (rl5Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, rl5Var2);
        return rl5Var2;
    }

    public static Object h(Method method, rl5 rl5Var, Object... objArr) {
        try {
            return method.invoke(rl5Var, objArr);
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

    public static void j(Class cls, rl5 rl5Var) {
        rl5Var.i();
        zzb.put(cls, rl5Var);
    }

    @Override // defpackage.fj5
    public final int a(mp5 mp5Var) {
        if (b()) {
            int iG = mp5Var.g(this);
            if (iG >= 0) {
                return iG;
            }
            throw new IllegalStateException(cd2.l(iG, "serialized size must be non-negative, was "));
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iG2 = mp5Var.g(this);
        if (iG2 < 0) {
            throw new IllegalStateException(cd2.l(iG2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iG2;
        return iG2;
    }

    public final boolean b() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int c(mp5 mp5Var) {
        if (mp5Var != null) {
            return mp5Var.g(this);
        }
        return gp5.c.a(getClass()).g(this);
    }

    public abstract Object d(int i);

    public final int e() {
        if (b()) {
            int iC = c(null);
            if (iC >= 0) {
                return iC;
            }
            throw new IllegalStateException(cd2.l(iC, "serialized size must be non-negative, was "));
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iC2 = c(null);
        if (iC2 < 0) {
            throw new IllegalStateException(cd2.l(iC2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iC2;
        return iC2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return gp5.c.a(getClass()).d(this, (rl5) obj);
    }

    public final ol5 f() {
        return (ol5) d(5);
    }

    public final int hashCode() {
        if (b()) {
            return gp5.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iF = gp5.c.a(getClass()).f(this);
        this.zza = iF;
        return iF;
    }

    public final void i() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void k() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = so5.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        so5.c(this, sb, 0);
        return sb.toString();
    }
}
