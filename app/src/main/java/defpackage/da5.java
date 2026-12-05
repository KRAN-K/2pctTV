package defpackage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class da5 extends rl5 {
    private static final cm5 zzb = new n34();
    private static final da5 zzd;
    private am5 zze = tl5.U;

    static {
        da5 da5Var = new da5();
        zzd = da5Var;
        rl5.j(da5.class, da5Var);
    }

    public static mk6 l() {
        return (mk6) zzd.f();
    }

    public static void m(da5 da5Var) {
        RandomAccess randomAccess = da5Var.zze;
        if (!((hj5) randomAccess).R) {
            tl5 tl5Var = (tl5) randomAccess;
            int i = tl5Var.T;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                throw new IllegalArgumentException();
            }
            da5Var.zze = new tl5(Arrays.copyOf(tl5Var.S, i2), tl5Var.T, true);
        }
        ((tl5) da5Var.zze).e(1);
    }

    public static void n(da5 da5Var, HashSet hashSet) {
        RandomAccess randomAccess = da5Var.zze;
        if (!((hj5) randomAccess).R) {
            tl5 tl5Var = (tl5) randomAccess;
            int i = tl5Var.T;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                throw new IllegalArgumentException();
            }
            da5Var.zze = new tl5(Arrays.copyOf(tl5Var.S, i2), tl5Var.T, true);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((tl5) da5Var.zze).e(((oj6) it.next()).R);
        }
    }

    @Override // defpackage.rl5
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new jp5(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zze", mv5.h0});
        }
        if (i2 == 3) {
            return new da5();
        }
        if (i2 == 4) {
            return new mk6(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
