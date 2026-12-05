package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ua3 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(ra3.R, 0);
        map.put(ra3.S, 1);
        map.put(ra3.T, 2);
        for (ra3 ra3Var : map.keySet()) {
            a.append(((Integer) b.get(ra3Var)).intValue(), ra3Var);
        }
    }

    public static int a(ra3 ra3Var) {
        Integer num = (Integer) b.get(ra3Var);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + ra3Var);
    }

    public static ra3 b(int i) {
        ra3 ra3Var = (ra3) a.get(i);
        if (ra3Var != null) {
            return ra3Var;
        }
        throw new IllegalArgumentException(cd2.l(i, "Unknown Priority for value "));
    }
}
