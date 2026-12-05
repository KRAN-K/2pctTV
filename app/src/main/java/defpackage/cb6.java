package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class cb6 {
    static {
        q16[] q16VarArr = {new q16(15, i06.class)};
        HashMap map = new HashMap();
        for (int i = 0; i <= 0; i++) {
            q16 q16Var = q16VarArr[i];
            Class cls = q16Var.a;
            if (map.containsKey(cls)) {
                throw new IllegalArgumentException(u95.f(cls, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map.put(cls, q16Var);
        }
        Class cls2 = q16VarArr[0].a;
        Collections.unmodifiableMap(map);
        int i2 = lj6.a;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        e16.f(new kb6());
        e16.e(new s16());
        if (r36.a()) {
            return;
        }
        e16.e(new s16(yc6.class, new q16[]{new q16(14, i06.class)}, 11));
        s86 s86Var = va6.a;
        k86 k86Var = k86.b;
        s86 s86Var2 = va6.a;
        synchronized (k86Var) {
            i65 i65Var = new i65((x96) k86Var.a.get());
            i65Var.e(s86Var2);
            k86Var.a.set(new x96(i65Var));
        }
        n86 n86Var = va6.b;
        synchronized (k86Var) {
            i65 i65Var2 = new i65((x96) k86Var.a.get());
            i65Var2.d(n86Var);
            k86Var.a.set(new x96(i65Var2));
        }
        f76 f76Var = va6.c;
        synchronized (k86Var) {
            i65 i65Var3 = new i65((x96) k86Var.a.get());
            i65Var3.c(f76Var);
            k86Var.a.set(new x96(i65Var3));
        }
        z66 z66Var = va6.d;
        synchronized (k86Var) {
            i65 i65Var4 = new i65((x96) k86Var.a.get());
            i65Var4.b(z66Var);
            k86Var.a.set(new x96(i65Var4));
        }
    }
}
