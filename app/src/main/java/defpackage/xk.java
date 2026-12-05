package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xk implements at2 {
    public static final xk a = new xk();
    public static final j91 b;
    public static final j91 c;

    static {
        wh whVar = new wh(1);
        HashMap map = new HashMap();
        map.put(bd3.class, whVar);
        b = new j91("logSource", t00.w(map));
        wh whVar2 = new wh(2);
        HashMap map2 = new HashMap();
        map2.put(bd3.class, whVar2);
        c = new j91("logEventDropped", t00.w(map2));
    }

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        w62 w62Var = (w62) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(b, w62Var.a);
        bt2Var.add(c, w62Var.b);
    }
}
