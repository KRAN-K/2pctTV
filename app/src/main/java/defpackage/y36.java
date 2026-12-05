package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class y36 {
    public static final String a;

    static {
        q16[] q16VarArr = {new q16(9, xy5.class)};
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
        a = "type.googleapis.com/google.crypto.tink.AesSivKey";
        int i2 = lj6.a;
        try {
            e16.f(new d46());
            if (r36.a()) {
                return;
            }
            e16.e(new s16(mf6.class, new q16[]{new q16(9, xy5.class)}, 8));
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
