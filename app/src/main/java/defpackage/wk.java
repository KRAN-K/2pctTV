package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wk implements at2 {
    public static final wk a = new wk();
    public static final j91 b;
    public static final j91 c;

    static {
        wh whVar = new wh(1);
        HashMap map = new HashMap();
        map.put(bd3.class, whVar);
        b = new j91("eventsDroppedCount", t00.w(map));
        wh whVar2 = new wh(3);
        HashMap map2 = new HashMap();
        map2.put(bd3.class, whVar2);
        c = new j91("reason", t00.w(map2));
    }

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        u62 u62Var = (u62) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(b, u62Var.a);
        bt2Var.add(c, u62Var.b);
    }
}
