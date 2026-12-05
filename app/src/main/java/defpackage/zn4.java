package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zn4 {
    public static volatile String b;
    public static volatile boolean c;
    public static final HashMap a = new HashMap();
    public static final ArrayList d = new ArrayList();

    public static void a() {
        me4 me4Var = me4.a;
        String strY = me4.y();
        if (xv1.a(b, strY) || c) {
            return;
        }
        c = true;
        l46.c(e86.a(r72.a.V), null, new q3(strY, null), 3);
    }
}
