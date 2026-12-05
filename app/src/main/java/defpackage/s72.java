package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class s72 {
    public static volatile Handler a;
    public static final y11 b = new y11("RESUME_TOKEN", 4);

    public static final nu1 a(e02 e02Var, String str) {
        return new nu1(str, new ou1(e02Var));
    }

    public static final es3 b(es3 es3Var, hl0 hl0Var) {
        xv1.f(es3Var, "<this>");
        xv1.f(hl0Var, "module");
        if (!xv1.a(es3Var.getKind(), hs3.b)) {
            return es3Var.isInline() ? b(es3Var.h(0), hl0Var) : es3Var;
        }
        k76.a(es3Var);
        return es3Var;
    }

    public static Handler c() {
        if (a != null) {
            return a;
        }
        synchronized (s72.class) {
            try {
                if (a == null) {
                    a = sc6.a(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }
}
