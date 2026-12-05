package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mk5 extends di5 {
    public final /* synthetic */ int b = 0;
    public Long c;
    public Object d;
    public Object e;

    public /* synthetic */ mk5() {
    }

    @Override // defpackage.di5
    public final HashMap j() {
        switch (this.b) {
            case 0:
                HashMap map = new HashMap();
                map.put(0, this.c);
                map.put(1, (Long) this.d);
                map.put(2, (Long) this.e);
                return map;
            default:
                HashMap map2 = new HashMap();
                map2.put(0, this.c);
                map2.put(1, (Boolean) this.d);
                map2.put(2, (Boolean) this.e);
                return map2;
        }
    }

    public mk5(String str) {
        HashMap mapI = di5.i(str);
        if (mapI != null) {
            this.c = (Long) mapI.get(0);
            this.d = (Boolean) mapI.get(1);
            this.e = (Boolean) mapI.get(2);
        }
    }
}
