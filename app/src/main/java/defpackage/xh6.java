package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xh6 {
    public static final xh6 c = new xh6();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final hn3 a = new hn3(4);

    public final ci6 a(Class cls) {
        ci6 ci6VarJ;
        Class cls2;
        Charset charset = ig6.a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        ci6 ci6Var = (ci6) concurrentHashMap.get(cls);
        if (ci6Var != null) {
            return ci6Var;
        }
        hn3 hn3Var = this.a;
        hn3Var.getClass();
        Class cls3 = ei6.a;
        if (!xf6.class.isAssignableFrom(cls) && (cls2 = ei6.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        ai6 ai6VarZzb = ((ah6) hn3Var.S).zzb(cls);
        int i = ai6VarZzb.d;
        je6 je6Var = ai6VarZzb.a;
        if ((i & 2) == 2) {
            if (xf6.class.isAssignableFrom(cls)) {
                ci6VarJ = new qh6(ei6.c, pf6.a, je6Var);
            } else {
                ti6 ti6Var = ei6.b;
                nf6 nf6Var = pf6.b;
                if (nf6Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                ci6VarJ = new qh6(ti6Var, nf6Var, je6Var);
            }
        } else if (xf6.class.isAssignableFrom(cls)) {
            if (ai6VarZzb.a() - 1 != 1) {
                int i2 = uh6.a;
                wg6 wg6Var = xg6.b;
                ti6 ti6Var2 = ei6.c;
                nf6 nf6Var2 = pf6.a;
                int i3 = fh6.a;
                ci6VarJ = ph6.j(ai6VarZzb, wg6Var, ti6Var2, nf6Var2);
            } else {
                int i4 = uh6.a;
                wg6 wg6Var2 = xg6.b;
                ti6 ti6Var3 = ei6.c;
                int i5 = fh6.a;
                ci6VarJ = ph6.j(ai6VarZzb, wg6Var2, ti6Var3, null);
            }
        } else if (ai6VarZzb.a() - 1 != 1) {
            int i6 = uh6.a;
            ug6 ug6Var = xg6.a;
            ti6 ti6Var4 = ei6.b;
            nf6 nf6Var3 = pf6.b;
            if (nf6Var3 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            int i7 = fh6.a;
            ci6VarJ = ph6.j(ai6VarZzb, ug6Var, ti6Var4, nf6Var3);
        } else {
            int i8 = uh6.a;
            ug6 ug6Var2 = xg6.a;
            ti6 ti6Var5 = ei6.b;
            int i9 = fh6.a;
            ci6VarJ = ph6.j(ai6VarZzb, ug6Var2, ti6Var5, null);
        }
        ci6 ci6Var2 = (ci6) concurrentHashMap.putIfAbsent(cls, ci6VarJ);
        return ci6Var2 == null ? ci6VarJ : ci6Var2;
    }
}
