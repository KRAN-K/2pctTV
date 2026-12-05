package defpackage;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j16 {
    public static final String a;
    public static final String b;

    static {
        q16[] q16VarArr = {new q16(0, ty5.class)};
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
        a = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
        q16[] q16VarArr2 = {new q16(3, ty5.class)};
        HashMap map2 = new HashMap();
        for (int i2 = 0; i2 <= 0; i2++) {
            q16 q16Var2 = q16VarArr2[i2];
            Class cls3 = q16Var2.a;
            if (map2.containsKey(cls3)) {
                throw new IllegalArgumentException(u95.f(cls3, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map2.put(cls3, q16Var2);
        }
        Class cls4 = q16VarArr2[0].a;
        Collections.unmodifiableMap(map2);
        b = "type.googleapis.com/google.crypto.tink.AesGcmKey";
        q16[] q16VarArr3 = {new q16(4, ty5.class)};
        HashMap map3 = new HashMap();
        for (int i3 = 0; i3 <= 0; i3++) {
            q16 q16Var3 = q16VarArr3[i3];
            Class cls5 = q16Var3.a;
            if (map3.containsKey(cls5)) {
                throw new IllegalArgumentException(u95.f(cls5, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map3.put(cls5, q16Var3);
        }
        Class cls6 = q16VarArr3[0].a;
        Collections.unmodifiableMap(map3);
        q16[] q16VarArr4 = {new q16(2, ty5.class)};
        HashMap map4 = new HashMap();
        for (int i4 = 0; i4 <= 0; i4++) {
            q16 q16Var4 = q16VarArr4[i4];
            Class cls7 = q16Var4.a;
            if (map4.containsKey(cls7)) {
                throw new IllegalArgumentException(u95.f(cls7, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map4.put(cls7, q16Var4);
        }
        Class cls8 = q16VarArr4[0].a;
        Collections.unmodifiableMap(map4);
        q16[] q16VarArr5 = {new q16(6, ty5.class)};
        HashMap map5 = new HashMap();
        for (int i5 = 0; i5 <= 0; i5++) {
            q16 q16Var5 = q16VarArr5[i5];
            Class cls9 = q16Var5.a;
            if (map5.containsKey(cls9)) {
                throw new IllegalArgumentException(u95.f(cls9, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map5.put(cls9, q16Var5);
        }
        Class cls10 = q16VarArr5[0].a;
        Collections.unmodifiableMap(map5);
        q16[] q16VarArr6 = {new q16(7, ty5.class)};
        HashMap map6 = new HashMap();
        for (int i6 = 0; i6 <= 0; i6++) {
            q16 q16Var6 = q16VarArr6[i6];
            Class cls11 = q16Var6.a;
            if (map6.containsKey(cls11)) {
                throw new IllegalArgumentException(u95.f(cls11, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map6.put(cls11, q16Var6);
        }
        Class cls12 = q16VarArr6[0].a;
        Collections.unmodifiableMap(map6);
        q16[] q16VarArr7 = {new q16(5, ty5.class)};
        HashMap map7 = new HashMap();
        for (int i7 = 0; i7 <= 0; i7++) {
            q16 q16Var7 = q16VarArr7[i7];
            Class cls13 = q16Var7.a;
            if (map7.containsKey(cls13)) {
                throw new IllegalArgumentException(u95.f(cls13, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map7.put(cls13, q16Var7);
        }
        Class cls14 = q16VarArr7[0].a;
        Collections.unmodifiableMap(map7);
        q16[] q16VarArr8 = {new q16(8, ty5.class)};
        HashMap map8 = new HashMap();
        for (int i8 = 0; i8 <= 0; i8++) {
            q16 q16Var8 = q16VarArr8[i8];
            Class cls15 = q16Var8.a;
            if (map8.containsKey(cls15)) {
                throw new IllegalArgumentException(u95.f(cls15, "KeyTypeManager constructed with duplicate factories for primitive "));
            }
            map8.put(cls15, q16Var8);
        }
        Class cls16 = q16VarArr8[0].a;
        Collections.unmodifiableMap(map8);
        int i9 = lj6.a;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void a() {
        e16.f(new o16());
        cb6.a();
        e16.e(new s16(nd6.class, new q16[]{new q16(0, ty5.class)}, 0));
        e16.e(new s16(ze6.class, new q16[]{new q16(3, ty5.class)}, 2));
        if (r36.a()) {
            return;
        }
        e16.e(new s16(ne6.class, new q16[]{new q16(2, ty5.class)}, 1));
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            e16.e(new s16(gf6.class, new q16[]{new q16(4, ty5.class)}, 3));
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        e16.e(new s16(tf6.class, new q16[]{new q16(5, ty5.class)}, 4));
        e16.e(new s16(dj6.class, new q16[]{new q16(6, ty5.class)}, 5));
        e16.e(new s16(jj6.class, new q16[]{new q16(7, ty5.class)}, 6));
        e16.e(new s16(rj6.class, new q16[]{new q16(8, ty5.class)}, 7));
    }
}
