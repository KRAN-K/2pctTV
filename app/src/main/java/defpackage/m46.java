package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class m46 {
    public static final lj6 a;

    static {
        q16[] q16VarArr = {new q16(11, az5.class)};
        HashMap map = new HashMap();
        for (int i = 0; i <= 0; i++) {
            q16 q16Var = q16VarArr[i];
            Class cls = q16Var.a;
            Class cls2 = q16Var.a;
            if (map.containsKey(cls)) {
                throw new IllegalArgumentException(u95.f(cls2, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map.put(cls2, q16Var);
        }
        Class cls3 = q16VarArr[0].a;
        Collections.unmodifiableMap(map);
        q16[] q16VarArr2 = {new q16(10, yy5.class)};
        HashMap map2 = new HashMap();
        for (int i2 = 0; i2 <= 0; i2++) {
            q16 q16Var2 = q16VarArr2[i2];
            Class cls4 = q16Var2.a;
            Class cls5 = q16Var2.a;
            if (map2.containsKey(cls4)) {
                throw new IllegalArgumentException(u95.f(cls5, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map2.put(cls5, q16Var2);
        }
        Class cls6 = q16VarArr2[0].a;
        Collections.unmodifiableMap(map2);
        a = lj6.m();
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        e16.f(new r46());
        e16.f(new z46());
        j16.a();
        if (r36.a()) {
            return;
        }
        e16.d(new g46(og6.class, new q16[]{new q16(10, yy5.class)}, 0), new s16(rg6.class, new q16[]{new q16(11, az5.class)}, 9));
        e16.d(new g46(yh6.class, new q16[]{new q16(12, yy5.class)}, 1), new s16(di6.class, new q16[]{new q16(13, az5.class)}, 10));
    }
}
