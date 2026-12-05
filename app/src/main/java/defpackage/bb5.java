package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bb5 {
    public static volatile bb5 b;
    public static final bb5 c = new bb5();
    public final Map a = Collections.EMPTY_MAP;

    public static bb5 a() {
        bb5 bb5Var;
        bb5 bb5Var2 = b;
        if (bb5Var2 != null) {
            return bb5Var2;
        }
        synchronized (bb5.class) {
            try {
                bb5Var = b;
                if (bb5Var == null) {
                    bb5Var = c;
                    b = bb5Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bb5Var;
    }
}
