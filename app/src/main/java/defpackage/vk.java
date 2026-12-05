package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vk implements at2 {
    public static final vk a = new vk();
    public static final j91 b;

    static {
        wh whVar = new wh(1);
        HashMap map = new HashMap();
        map.put(bd3.class, whVar);
        b = new j91("storageMetrics", t00.w(map));
    }

    @Override // defpackage.g31
    public final void encode(Object obj, Object obj2) {
        ((bt2) obj2).add(b, ((xh1) obj).a);
    }
}
