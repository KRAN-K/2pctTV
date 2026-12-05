package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xc6 {
    public static int a(int i) {
        int iMax = Math.max(i, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (1.0d * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i2 = iHighestOneBit << 1;
        if (i2 > 0) {
            return i2;
        }
        return 1073741824;
    }

    public static zk2 b(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            int i2 = lw4.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                qi5.g("Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(ny2.d(new jx2(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e) {
                    qi5.h("Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new i25(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zk2(arrayList);
    }

    public static l25 c(jx2 jx2Var, boolean z, boolean z2) throws nx2 {
        if (z) {
            f(3, jx2Var, false);
        }
        jx2Var.s((int) jx2Var.l(), v80.c);
        long jL = jx2Var.l();
        String[] strArr = new String[(int) jL];
        for (int i = 0; i < jL; i++) {
            strArr[i] = jx2Var.s((int) jx2Var.l(), v80.c);
        }
        if (z2 && (jx2Var.u() & 1) == 0) {
            throw nx2.a(null, "framing bit expected to be set");
        }
        return new l25(strArr);
    }

    public static int d(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static int e(Object obj) {
        return d(obj == null ? 0 : obj.hashCode());
    }

    public static boolean f(int i, jx2 jx2Var, boolean z) throws nx2 {
        if (jx2Var.a() < 7) {
            if (z) {
                return false;
            }
            throw nx2.a(null, "too short header: " + jx2Var.a());
        }
        if (jx2Var.u() != i) {
            if (z) {
                return false;
            }
            throw nx2.a(null, "expected header type " + Integer.toHexString(i));
        }
        if (jx2Var.u() == 118 && jx2Var.u() == 111 && jx2Var.u() == 114 && jx2Var.u() == 98 && jx2Var.u() == 105 && jx2Var.u() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw nx2.a(null, "expected characters 'vorbis'");
    }
}
