package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uk implements at2 {
    public static final uk a = new uk();
    public static final j91 b;
    public static final j91 c;
    public static final j91 d;
    public static final j91 e;

    static {
        wh whVar = new wh(1);
        HashMap map = new HashMap();
        map.put(bd3.class, whVar);
        b = new j91("window", t00.w(map));
        wh whVar2 = new wh(2);
        HashMap map2 = new HashMap();
        map2.put(bd3.class, whVar2);
        c = new j91("logSourceMetrics", t00.w(map2));
        wh whVar3 = new wh(3);
        HashMap map3 = new HashMap();
        map3.put(bd3.class, whVar3);
        d = new j91("globalMetrics", t00.w(map3));
        wh whVar4 = new wh(4);
        HashMap map4 = new HashMap();
        map4.put(bd3.class, whVar4);
        e = new j91("appNamespace", t00.w(map4));
    }

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        kb0 kb0Var = (kb0) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(b, kb0Var.a);
        bt2Var.add(c, kb0Var.b);
        bt2Var.add(d, kb0Var.c);
        bt2Var.add(e, kb0Var.d);
    }
}
