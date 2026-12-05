package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gp5 {
    public static final gp5 c = new gp5();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final hn3 a = new hn3(3);

    public final mp5 a(Class cls) {
        mp5 mp5VarL;
        Class cls2;
        Charset charset = im5.a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        mp5 mp5Var = (mp5) concurrentHashMap.get(cls);
        if (mp5Var != null) {
            return mp5Var;
        }
        hn3 hn3Var = this.a;
        hn3Var.getClass();
        Class cls3 = xp5.a;
        if (!rl5.class.isAssignableFrom(cls) && (cls2 = xp5.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        jp5 jp5VarZzb = ((xn5) hn3Var.S).zzb(cls);
        int i = jp5VarZzb.d;
        fj5 fj5Var = jp5VarZzb.a;
        if ((i & 2) == 2) {
            if (rl5.class.isAssignableFrom(cls)) {
                mp5VarL = new xo5(xp5.c, el5.a, fj5Var);
            } else {
                fr5 fr5Var = xp5.b;
                rk5 rk5Var = el5.b;
                if (rk5Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                mp5VarL = new xo5(fr5Var, rk5Var, fj5Var);
            }
        } else if (rl5.class.isAssignableFrom(cls)) {
            if ((jp5VarZzb.d & 1) == 1) {
                int i2 = bp5.a;
                mn5 mn5Var = rn5.b;
                fr5 fr5Var2 = xp5.c;
                rk5 rk5Var2 = el5.a;
                int i3 = ho5.a;
                mp5VarL = vo5.l(jp5VarZzb, mn5Var, fr5Var2, rk5Var2);
            } else {
                int i4 = bp5.a;
                mn5 mn5Var2 = rn5.b;
                fr5 fr5Var3 = xp5.c;
                int i5 = ho5.a;
                mp5VarL = vo5.l(jp5VarZzb, mn5Var2, fr5Var3, null);
            }
        } else if ((jp5VarZzb.d & 1) == 1) {
            int i6 = bp5.a;
            cn5 cn5Var = rn5.a;
            fr5 fr5Var4 = xp5.b;
            rk5 rk5Var3 = el5.b;
            if (rk5Var3 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            int i7 = ho5.a;
            mp5VarL = vo5.l(jp5VarZzb, cn5Var, fr5Var4, rk5Var3);
        } else {
            int i8 = bp5.a;
            cn5 cn5Var2 = rn5.a;
            fr5 fr5Var5 = xp5.b;
            int i9 = ho5.a;
            mp5VarL = vo5.l(jp5VarZzb, cn5Var2, fr5Var5, null);
        }
        mp5 mp5Var2 = (mp5) concurrentHashMap.putIfAbsent(cls, mp5VarL);
        return mp5Var2 == null ? mp5VarL : mp5Var2;
    }
}
