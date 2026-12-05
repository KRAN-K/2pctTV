package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nc5 {
    public static final nc5 c = new nc5();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final qk5 a = new qk5(2, (byte) 0);

    public final qc5 a(Class cls) {
        qc5 qc5VarB;
        Class cls2;
        Charset charset = rb5.a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        qc5 qc5Var = (qc5) concurrentHashMap.get(cls);
        if (qc5Var != null) {
            return qc5Var;
        }
        qk5 qk5Var = this.a;
        qk5Var.getClass();
        Class cls3 = rc5.a;
        if (!hb5.class.isAssignableFrom(cls) && (cls2 = rc5.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        pc5 pc5VarZzb = ((ac5) qk5Var.S).zzb(cls);
        int i = pc5VarZzb.d;
        qa5 qa5Var = pc5VarZzb.a;
        if ((i & 2) == 2) {
            if (hb5.class.isAssignableFrom(cls)) {
                qc5VarB = new jc5(rc5.d, db5.a, qa5Var);
            } else {
                zc5 zc5Var = rc5.b;
                cb5 cb5Var = db5.b;
                if (cb5Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                qc5VarB = new jc5(zc5Var, cb5Var, qa5Var);
            }
        } else if (hb5.class.isAssignableFrom(cls)) {
            if ((pc5VarZzb.d & 1) == 1) {
                int i2 = lc5.a;
                qc5VarB = ic5.B(pc5VarZzb, zb5.b, rc5.d, db5.a, gc5.b);
            } else {
                int i3 = lc5.a;
                qc5VarB = ic5.B(pc5VarZzb, zb5.b, rc5.d, null, gc5.b);
            }
        } else if ((pc5VarZzb.d & 1) == 1) {
            int i4 = lc5.a;
            xb5 xb5Var = zb5.a;
            zc5 zc5Var2 = rc5.b;
            cb5 cb5Var2 = db5.b;
            if (cb5Var2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            qc5VarB = ic5.B(pc5VarZzb, xb5Var, zc5Var2, cb5Var2, gc5.a);
        } else {
            int i5 = lc5.a;
            qc5VarB = ic5.B(pc5VarZzb, zb5.a, rc5.c, null, gc5.a);
        }
        qc5 qc5Var2 = (qc5) concurrentHashMap.putIfAbsent(cls, qc5VarB);
        return qc5Var2 == null ? qc5VarB : qc5Var2;
    }
}
