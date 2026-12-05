package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class hb5 extends qa5 {
    private static final Map zzb = new ConcurrentHashMap();
    protected yc5 zzc;
    protected int zzd;

    public hb5() {
        this.zza = 0;
        this.zzc = yc5.f;
        this.zzd = -1;
    }

    public static qb5 d(qb5 qb5Var) {
        int size = qb5Var.size();
        return qb5Var.zzd(size == 0 ? 10 : size + size);
    }

    public static Object e(Method method, hb5 hb5Var, Object... objArr) {
        try {
            return method.invoke(hb5Var, objArr);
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

    public static void f(Class cls, hb5 hb5Var) {
        zzb.put(cls, hb5Var);
    }

    public static hb5 i(Class cls) {
        Map map = zzb;
        hb5 hb5Var = (hb5) map.get(cls);
        if (hb5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                hb5Var = (hb5) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (hb5Var != null) {
            return hb5Var;
        }
        hb5 hb5Var2 = (hb5) ((hb5) gd5.e(cls)).l(6);
        if (hb5Var2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, hb5Var2);
        return hb5Var2;
    }

    public static hb5 j(hb5 hb5Var, va5 va5Var, bb5 bb5Var) throws tb5 {
        ua5 ua5Var = (ua5) va5Var;
        byte[] bArr = ua5Var.T;
        int iF = ua5Var.f();
        yc3 yc3Var = new yc3();
        yc3Var.f = Integer.MAX_VALUE;
        yc3Var.h = bArr;
        yc3Var.b = iF;
        yc3Var.d = 0;
        try {
            yc3Var.e(iF);
            hb5 hb5Var2 = (hb5) hb5Var.l(4);
            try {
                qc5 qc5VarA = nc5.c.a(hb5Var2.getClass());
                ka0 ka0Var = (ka0) yc3Var.g;
                if (ka0Var == null) {
                    ka0Var = new ka0(yc3Var);
                }
                qc5VarA.c(hb5Var2, ka0Var, bb5Var);
                qc5VarA.zzf(hb5Var2);
                if (yc3Var.e != 0) {
                    throw new tb5("Protocol message end-group tag did not match expected tag.");
                }
                if (hb5Var2.g()) {
                    return hb5Var2;
                }
                throw new tb5(new xc5().getMessage());
            } catch (IOException e) {
                if (e.getCause() instanceof tb5) {
                    throw ((tb5) e.getCause());
                }
                throw new tb5(e.getMessage(), e);
            } catch (xc5 e2) {
                throw new tb5(e2.getMessage());
            } catch (RuntimeException e3) {
                if (e3.getCause() instanceof tb5) {
                    throw ((tb5) e3.getCause());
                }
                throw e3;
            } catch (tb5 e4) {
                throw e4;
            }
        } catch (tb5 e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public static hb5 k(hb5 hb5Var, byte[] bArr, bb5 bb5Var) throws tb5 {
        int length = bArr.length;
        hb5 hb5Var2 = (hb5) hb5Var.l(4);
        try {
            qc5 qc5VarA = nc5.c.a(hb5Var2.getClass());
            qc5VarA.a(hb5Var2, bArr, 0, length, new h30(bb5Var));
            qc5VarA.zzf(hb5Var2);
            if (hb5Var2.zza != 0) {
                throw new RuntimeException();
            }
            if (hb5Var2.g()) {
                return hb5Var2;
            }
            throw new tb5(new xc5().getMessage());
        } catch (tb5 e) {
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof tb5) {
                throw ((tb5) e2.getCause());
            }
            throw new tb5(e2.getMessage(), e2);
        } catch (IndexOutOfBoundsException unused) {
            throw tb5.e();
        } catch (xc5 e3) {
            throw new tb5(e3.getMessage());
        }
    }

    @Override // defpackage.qa5
    public final int c() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iZza = nc5.c.a(getClass()).zza(this);
        this.zzd = iZza;
        return iZza;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return nc5.c.a(getClass()).b(this, (hb5) obj);
        }
        return false;
    }

    public final boolean g() {
        byte bByteValue = ((Byte) l(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = nc5.c.a(getClass()).zzl(this);
        l(2);
        return zZzl;
    }

    public final gb5 h() {
        return (gb5) l(5);
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iD = nc5.c.a(getClass()).d(this);
        this.zza = iD;
        return iD;
    }

    public abstract Object l(int i);

    public final String toString() {
        String string = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        q06.g(this, sb, 0);
        return sb.toString();
    }
}
