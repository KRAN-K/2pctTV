package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zp3 extends cs {
    public long T;
    public long[] U;
    public long[] V;

    public static Serializable e1(int i, jx2 jx2Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(jx2Var.o()));
        }
        if (i == 1) {
            return Boolean.valueOf(jx2Var.u() == 1);
        }
        if (i == 2) {
            return g1(jx2Var);
        }
        if (i != 3) {
            if (i == 8) {
                return f1(jx2Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(jx2Var.o()));
                jx2Var.H(2);
                return date;
            }
            int iY = jx2Var.y();
            ArrayList arrayList = new ArrayList(iY);
            for (int i2 = 0; i2 < iY; i2++) {
                Serializable serializableE1 = e1(jx2Var.u(), jx2Var);
                if (serializableE1 != null) {
                    arrayList.add(serializableE1);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strG1 = g1(jx2Var);
            int iU = jx2Var.u();
            if (iU == 9) {
                return map;
            }
            Serializable serializableE2 = e1(iU, jx2Var);
            if (serializableE2 != null) {
                map.put(strG1, serializableE2);
            }
        }
    }

    public static HashMap f1(jx2 jx2Var) {
        int iY = jx2Var.y();
        HashMap map = new HashMap(iY);
        for (int i = 0; i < iY; i++) {
            String strG1 = g1(jx2Var);
            Serializable serializableE1 = e1(jx2Var.u(), jx2Var);
            if (serializableE1 != null) {
                map.put(strG1, serializableE1);
            }
        }
        return map;
    }

    public static String g1(jx2 jx2Var) {
        int iA = jx2Var.A();
        int i = jx2Var.b;
        jx2Var.H(iA);
        return new String(jx2Var.a, i, iA);
    }
}
