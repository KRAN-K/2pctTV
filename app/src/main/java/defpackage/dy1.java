package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dy1 implements k31 {
    public static final by1 W;
    public static final by1 X;
    public final HashMap R;
    public final HashMap S;
    public final ay1 T;
    public boolean U;
    public static final ay1 V = new ay1(0);
    public static final cy1 Y = new cy1();

    /* JADX WARN: Type inference failed for: r0v1, types: [by1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [by1] */
    static {
        final int i = 0;
        W = new sw4() { // from class: by1
            @Override // defpackage.g31
            public final void encode(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((tw4) obj2).add((String) obj);
                        break;
                    default:
                        ((tw4) obj2).add(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        X = new sw4() { // from class: by1
            @Override // defpackage.g31
            public final void encode(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((tw4) obj2).add((String) obj);
                        break;
                    default:
                        ((tw4) obj2).add(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public dy1() {
        HashMap map = new HashMap();
        this.R = map;
        HashMap map2 = new HashMap();
        this.S = map2;
        this.T = V;
        this.U = false;
        map2.put(String.class, W);
        map.remove(String.class);
        map2.put(Boolean.class, X);
        map.remove(Boolean.class);
        map2.put(Date.class, Y);
        map.remove(Date.class);
    }

    @Override // defpackage.k31
    public final k31 registerEncoder(Class cls, at2 at2Var) {
        this.R.put(cls, at2Var);
        this.S.remove(cls);
        return this;
    }
}
