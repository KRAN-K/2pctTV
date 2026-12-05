package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class lj5 {
    public static final boolean[] a = new boolean[3];

    public static void a(ji0 ji0Var, p32 p32Var, ii0 ii0Var) {
        ii0Var.o = -1;
        oh0 oh0Var = ii0Var.M;
        int[] iArr = ii0Var.p0;
        oh0 oh0Var2 = ii0Var.L;
        oh0 oh0Var3 = ii0Var.J;
        oh0 oh0Var4 = ii0Var.K;
        oh0 oh0Var5 = ii0Var.I;
        ii0Var.p = -1;
        int[] iArr2 = ji0Var.p0;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = oh0Var5.g;
            int iQ = ji0Var.q() - oh0Var4.g;
            oh0Var5.i = p32Var.k(oh0Var5);
            oh0Var4.i = p32Var.k(oh0Var4);
            p32Var.d(oh0Var5.i, i);
            p32Var.d(oh0Var4.i, iQ);
            ii0Var.o = 2;
            ii0Var.Y = i;
            int i2 = iQ - i;
            ii0Var.U = i2;
            int i3 = ii0Var.b0;
            if (i2 < i3) {
                ii0Var.U = i3;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i4 = oh0Var3.g;
        int iK = ji0Var.k() - oh0Var2.g;
        oh0Var3.i = p32Var.k(oh0Var3);
        oh0Var2.i = p32Var.k(oh0Var2);
        p32Var.d(oh0Var3.i, i4);
        p32Var.d(oh0Var2.i, iK);
        if (ii0Var.a0 > 0 || ii0Var.g0 == 8) {
            ox3 ox3VarK = p32Var.k(oh0Var);
            oh0Var.i = ox3VarK;
            p32Var.d(ox3VarK, ii0Var.a0 + i4);
        }
        ii0Var.p = 2;
        ii0Var.Z = i4;
        int i5 = iK - i4;
        ii0Var.V = i5;
        int i6 = ii0Var.c0;
        if (i5 < i6) {
            ii0Var.V = i6;
        }
    }

    public static final boolean b(int i, int i2) {
        return (i & i2) == i2;
    }

    public static void c(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException("Expected instanceof GlideModule, but found: " + cls.getDeclaredConstructor(null).newInstance(null));
            } catch (IllegalAccessException e) {
                d(cls, e);
                throw null;
            } catch (InstantiationException e2) {
                d(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                d(cls, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                d(cls, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    public static void d(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, reflectiveOperationException);
    }

    public static void e(int i, int i2) {
        String strD;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strD = mj5.d("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(cd2.l(i2, "negative size: "));
                }
                strD = mj5.d("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strD);
        }
    }

    public static void f(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(h(i, i2, "index"));
        }
    }

    public static void g(int i, int i2, int i3) {
        String strH;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strH = h(i, i3, "start index");
            } else {
                strH = (i2 < 0 || i2 > i3) ? h(i2, i3, "end index") : mj5.d("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strH);
        }
    }

    public static String h(int i, int i2, String str) {
        if (i < 0) {
            return mj5.d("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return mj5.d("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(cd2.l(i2, "negative size: "));
    }
}
