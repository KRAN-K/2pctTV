package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j36 extends xf6 {
    private static final dg6 zzb = new t14(14);
    private static final j36 zzd;
    private int zze;
    private w36 zzf;
    private l86 zzg;
    private gg6 zzh = zh6.U;
    private bg6 zzi = yf6.U;

    static {
        j36 j36Var = new j36();
        zzd = j36Var;
        xf6.e(j36.class, j36Var);
    }

    public static h36 l() {
        return (h36) zzd.j();
    }

    public static /* synthetic */ void m(j36 j36Var, w36 w36Var) {
        j36Var.zzf = w36Var;
        j36Var.zze |= 1;
    }

    public static void n(j36 j36Var, ArrayList arrayList) {
        RandomAccess randomAccess = j36Var.zzi;
        if (!((ke6) randomAccess).R) {
            yf6 yf6Var = (yf6) randomAccess;
            int i = yf6Var.T;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                throw new IllegalArgumentException();
            }
            j36Var.zzi = new yf6(Arrays.copyOf(yf6Var.S, i2), yf6Var.T, true);
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((yf6) j36Var.zzi).e(((t26) obj).R);
        }
    }

    @Override // defpackage.xf6
    public final Object h(int i, xf6 xf6Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ai6(zzd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", c86.class, "zzi", jv5.g0});
        }
        if (i2 == 3) {
            return new j36();
        }
        if (i2 == 4) {
            return new h36(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
