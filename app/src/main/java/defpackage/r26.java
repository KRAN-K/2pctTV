package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class r26 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ib3 ib3Var, s sVar, sj0 sj0Var) {
        fb3 fb3Var;
        if (sj0Var instanceof fb3) {
            fb3Var = (fb3) sj0Var;
            int i = fb3Var.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                fb3Var.T = i - Integer.MIN_VALUE;
            } else {
                fb3Var = new fb3(sj0Var);
            }
        } else {
            fb3Var = new fb3(sj0Var);
        }
        Object obj = fb3Var.S;
        tk0 tk0Var = tk0.R;
        int i2 = fb3Var.T;
        try {
            if (i2 == 0) {
                o56.d(obj);
                if (fb3Var.getContext().K(df6.Y) != ib3Var) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                fb3Var.R = sVar;
                fb3Var.T = 1;
                f40 f40Var = new f40(1, bv2.d(fb3Var));
                f40Var.u();
                ((hb3) ib3Var).f0(new gb3(f40Var, 0));
                if (f40Var.t() == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sVar = fb3Var.R;
                o56.d(obj);
            }
            sVar.invoke();
            return pu4.a;
        } catch (Throwable th) {
            sVar.invoke();
            throw th;
        }
    }

    public static void b(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void c(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void d(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void f(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void g(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void h(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static void i(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(str);
        }
    }
}
