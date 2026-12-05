package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class y16 {
    public static boolean d() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public abstract boolean a(f2 f2Var, b2 b2Var, b2 b2Var2);

    public abstract boolean b(f2 f2Var, Object obj, Object obj2);

    public abstract boolean c(f2 f2Var, e2 e2Var, e2 e2Var2);

    public abstract void e(e2 e2Var, e2 e2Var2);

    public abstract void f(e2 e2Var, Thread thread);
}
