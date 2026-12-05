package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class za6 {
    public za6() {
        new ConcurrentHashMap();
    }

    public static boolean a(jx2 jx2Var, bb1 bb1Var, int i, za1 za1Var) {
        long jW = jx2Var.w();
        long j = jW >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i2 = (int) ((jW >> 12) & 15);
        int i3 = (int) ((jW >> 8) & 15);
        int i4 = (int) ((jW >> 4) & 15);
        int i5 = (int) ((jW >> 1) & 7);
        boolean z2 = (jW & 1) == 1;
        if (i4 <= 7) {
            if (i4 != bb1Var.g - 1) {
                return false;
            }
        } else if (i4 > 10 || bb1Var.g != 2) {
            return false;
        }
        if (!(i5 == 0 || i5 == bb1Var.i) || z2) {
            return false;
        }
        try {
            long jB = jx2Var.B();
            if (!z) {
                jB *= (long) bb1Var.b;
            }
            za1Var.a = jB;
            int iG = g(i2, jx2Var);
            if (iG == -1 || iG > bb1Var.b) {
                return false;
            }
            int i6 = bb1Var.e;
            if (i3 != 0) {
                if (i3 <= 11) {
                    if (i3 != bb1Var.f) {
                        return false;
                    }
                } else if (i3 != 12) {
                    if (i3 > 14) {
                        return false;
                    }
                    int iA = jx2Var.A();
                    if (i3 == 14) {
                        iA *= 10;
                    }
                    if (iA != i6) {
                        return false;
                    }
                } else if (jx2Var.u() * 1000 != i6) {
                    return false;
                }
            }
            int iU = jx2Var.u();
            int i7 = jx2Var.b;
            byte[] bArr = jx2Var.a;
            int i8 = i7 - 1;
            int i9 = 0;
            for (int i10 = jx2Var.b; i10 < i8; i10++) {
                i9 = lw4.p[i9 ^ (bArr[i10] & 255)];
            }
            int i11 = lw4.a;
            return iU == i9;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int g(int i, jx2 jx2Var) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return jx2Var.u() + 1;
            case 7:
                return jx2Var.A() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    public abstract Typeface b(Context context, zb1 zb1Var, Resources resources, int i);

    public abstract Typeface c(Context context, cc1[] cc1VarArr, int i);

    public Typeface d(Context context, InputStream inputStream) {
        File fileD = bb6.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (bb6.c(fileD, inputStream)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public Typeface e(Context context, Resources resources, int i, String str, int i2) {
        File fileD = bb6.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (bb6.b(fileD, resources, i)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public cc1 f(cc1[] cc1VarArr, int i) {
        new t14(4);
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        cc1 cc1Var = null;
        int i3 = Integer.MAX_VALUE;
        for (cc1 cc1Var2 : cc1VarArr) {
            int iAbs = (Math.abs(cc1Var2.c - i2) * 2) + (cc1Var2.d == z ? 0 : 1);
            if (cc1Var == null || i3 > iAbs) {
                cc1Var = cc1Var2;
                i3 = iAbs;
            }
        }
        return cc1Var;
    }
}
