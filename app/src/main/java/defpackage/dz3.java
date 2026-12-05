package defpackage;

import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class dz3 {
    public static final boolean a;
    public static final cz3 b;
    public static final cz3 c;
    public static final wg d;
    public static final wg e;
    public static final wg f;

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
        if (z) {
            b = new cz3(0, Date.class);
            c = new cz3(1, Timestamp.class);
            d = az3.c;
            e = az3.d;
            f = bz3.c;
            return;
        }
        b = null;
        c = null;
        d = null;
        e = null;
        f = null;
    }
}
