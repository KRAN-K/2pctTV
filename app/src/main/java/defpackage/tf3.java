package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class tf3 {
    public static final String a;

    static {
        int i = lw4.a;
        a = Integer.toString(0, 36);
    }

    public static tf3 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = vk1.d;
            r26.c(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(vk1.d, false) ? new vk1(bundle.getBoolean(vk1.e, false)) : new vk1();
        }
        if (i == 1) {
            String str3 = zx2.c;
            r26.c(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(zx2.c, -1.0f);
            return f == -1.0f ? new zx2() : new zx2(f);
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalArgumentException(cd2.l(i, "Unknown RatingType: "));
            }
            String str4 = fb4.d;
            r26.c(bundle.getInt(str, -1) == 3);
            return bundle.getBoolean(fb4.d, false) ? new fb4(bundle.getBoolean(fb4.e, false)) : new fb4();
        }
        String str5 = xz3.d;
        r26.c(bundle.getInt(str, -1) == 2);
        int i2 = bundle.getInt(xz3.d, 5);
        float f2 = bundle.getFloat(xz3.e, -1.0f);
        return f2 == -1.0f ? new xz3(i2) : new xz3(f2, i2);
    }

    public abstract boolean b();

    public abstract Bundle c();
}
