package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zk implements at2 {
    public static final zk a = new zk();
    public static final j91 b;
    public static final j91 c;

    static {
        wh whVar = new wh(1);
        HashMap map = new HashMap();
        map.put(bd3.class, whVar);
        b = new j91("currentCacheSizeBytes", t00.w(map));
        wh whVar2 = new wh(2);
        HashMap map2 = new HashMap();
        map2.put(bd3.class, whVar2);
        c = new j91("maxCacheSizeBytes", t00.w(map2));
    }

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        o04 o04Var = (o04) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(b, o04Var.a);
        bt2Var.add(c, o04Var.b);
    }
}
