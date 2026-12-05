package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a30 {
    public final v06 a;
    public final ArrayMap b = new ArrayMap(4);

    public a30(v06 v06Var) {
        this.a = v06Var;
    }

    public static a30 a(Context context, Handler handler) {
        v06 b30Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            b30Var = new d30(context, null);
        } else if (i >= 29) {
            b30Var = new c30(context, null);
        } else {
            b30Var = i >= 28 ? new b30(context, null) : new v06(context, new e30(handler));
        }
        return new a30(b30Var);
    }

    public final e20 b(String str) {
        e20 e20Var;
        synchronized (this.b) {
            e20Var = (e20) this.b.get(str);
            if (e20Var == null) {
                try {
                    e20 e20Var2 = new e20(this.a.l(str), str);
                    this.b.put(str, e20Var2);
                    e20Var = e20Var2;
                } catch (AssertionError e) {
                    throw new l10(e.getMessage(), e);
                }
            }
        }
        return e20Var;
    }
}
