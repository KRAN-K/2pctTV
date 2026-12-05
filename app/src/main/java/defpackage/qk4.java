package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qk4 {
    public static volatile wl0 e;
    public final xb0 a;
    public final xb0 b;
    public final ip3 c;
    public final nv4 d;

    public qk4(xb0 xb0Var, xb0 xb0Var2, ip3 ip3Var, nv4 nv4Var, r74 r74Var) {
        this.a = xb0Var;
        this.b = xb0Var2;
        this.c = ip3Var;
        this.d = nv4Var;
        ((Executor) r74Var.S).execute(new j73(r74Var, 23));
    }

    public static qk4 a() {
        wl0 wl0Var = e;
        if (wl0Var != null) {
            return (qk4) wl0Var.W.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (qk4.class) {
                try {
                    if (e == null) {
                        n8 n8Var = new n8();
                        context.getClass();
                        n8Var.R = context;
                        e = n8Var.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final ah2 c(e31 e31Var) {
        byte[] bytes;
        Set setUnmodifiableSet = e31Var != null ? Collections.unmodifiableSet(xy.d) : Collections.singleton(new n31("proto"));
        l65 l65VarA = wm.a();
        e31Var.getClass();
        l65VarA.S = "cct";
        xy xyVar = (xy) e31Var;
        String str = xyVar.a;
        String str2 = xyVar.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = sc0.g("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        l65VarA.T = bytes;
        return new ah2(setUnmodifiableSet, l65VarA.d(), this);
    }
}
