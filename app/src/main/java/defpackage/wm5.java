package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wm5 extends di5 {
    public final Long b;
    public final Long c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final Long g;
    public final Long h;
    public final Long i;
    public final Long j;
    public final Long k;
    public final Long l;

    public wm5(String str) {
        HashMap mapI = di5.i(str);
        if (mapI != null) {
            this.b = (Long) mapI.get(0);
            this.c = (Long) mapI.get(1);
            this.d = (Long) mapI.get(2);
            this.e = (Long) mapI.get(3);
            this.f = (Long) mapI.get(4);
            this.g = (Long) mapI.get(5);
            this.h = (Long) mapI.get(6);
            this.i = (Long) mapI.get(7);
            this.j = (Long) mapI.get(8);
            this.k = (Long) mapI.get(9);
            this.l = (Long) mapI.get(10);
        }
    }

    @Override // defpackage.di5
    public final HashMap j() {
        HashMap map = new HashMap();
        map.put(0, this.b);
        map.put(1, this.c);
        map.put(2, this.d);
        map.put(3, this.e);
        map.put(4, this.f);
        map.put(5, this.g);
        map.put(6, this.h);
        map.put(7, this.i);
        map.put(8, this.j);
        map.put(9, this.k);
        map.put(10, this.l);
        return map;
    }
}
