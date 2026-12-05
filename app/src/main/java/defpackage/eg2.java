package defpackage;

import android.util.SparseBooleanArray;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eg2 {
    public static final ct3 d;
    public static final oz2 e;
    public final ct3 a;
    public final oz2 b;
    public final st1 c;

    static {
        HashSet hashSet = new HashSet();
        dj3 dj3Var = bt3.d;
        for (int i = 0; i < dj3Var.U; i++) {
            hashSet.add(new bt3(((Integer) dj3Var.get(i)).intValue()));
        }
        d = new ct3(hashSet);
        HashSet hashSet2 = new HashSet();
        dj3 dj3Var2 = bt3.e;
        for (int i2 = 0; i2 < dj3Var2.U; i2++) {
            hashSet2.add(new bt3(((Integer) dj3Var2.get(i2)).intValue()));
        }
        for (int i3 = 0; i3 < dj3Var.U; i3++) {
            hashSet2.add(new bt3(((Integer) dj3Var.get(i3)).intValue()));
        }
        new ct3(hashSet2);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i4 : qk5.T) {
            r26.g(!false);
            sparseBooleanArray.append(i4, true);
        }
        r26.g(!false);
        e = new oz2(new db1(sparseBooleanArray));
    }

    public eg2(ct3 ct3Var, oz2 oz2Var, st1 st1Var) {
        this.a = ct3Var;
        this.b = oz2Var;
        this.c = st1Var;
    }
}
