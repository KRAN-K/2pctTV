package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b75 {
    public static final b75 b;
    public n8 a;

    static {
        b75 b75Var = new b75();
        b75Var.a = null;
        b = b75Var;
    }

    public static n8 a(Context context) {
        n8 n8Var;
        b75 b75Var = b;
        synchronized (b75Var) {
            try {
                if (b75Var.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    b75Var.a = new n8(context, false);
                }
                n8Var = b75Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n8Var;
    }
}
