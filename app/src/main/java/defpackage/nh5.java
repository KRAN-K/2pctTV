package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nh5 extends di5 {
    public String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;

    public nh5(String str) {
        this.b = "E";
        this.c = -1L;
        this.d = "E";
        this.e = "E";
        this.f = "E";
        HashMap mapI = di5.i(str);
        if (mapI != null) {
            this.b = mapI.get(0) == null ? "E" : (String) mapI.get(0);
            this.c = mapI.get(1) != null ? ((Long) mapI.get(1)).longValue() : -1L;
            this.d = mapI.get(2) == null ? "E" : (String) mapI.get(2);
            this.e = mapI.get(3) == null ? "E" : (String) mapI.get(3);
            this.f = mapI.get(4) != null ? (String) mapI.get(4) : "E";
        }
    }

    @Override // defpackage.di5
    public final HashMap j() {
        HashMap map = new HashMap();
        map.put(0, this.b);
        map.put(4, this.f);
        map.put(3, this.e);
        map.put(2, this.d);
        map.put(1, Long.valueOf(this.c));
        return map;
    }
}
