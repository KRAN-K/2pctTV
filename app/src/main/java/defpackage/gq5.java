package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class gq5 implements Callable {
    public final sm5 a;
    public final String b;
    public final String c;
    public final sb6 d;
    public Method e;
    public final int f;
    public final int g;

    public gq5(sm5 sm5Var, String str, String str2, sb6 sb6Var, int i, int i2) {
        this.a = sm5Var;
        this.b = str;
        this.c = str2;
        this.d = sb6Var;
        this.f = i;
        this.g = i2;
    }

    public abstract void a();

    public void b() {
        int i;
        sm5 sm5Var = this.a;
        try {
            long jNanoTime = System.nanoTime();
            Method methodC = sm5Var.c(this.b, this.c);
            this.e = methodC;
            if (methodC == null) {
                return;
            }
            a();
            yj5 yj5Var = sm5Var.l;
            if (yj5Var == null || (i = this.f) == Integer.MIN_VALUE) {
                return;
            }
            yj5Var.a(this.g, i, (System.nanoTime() - jNanoTime) / 1000, null, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        b();
        return null;
    }
}
