package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class q46 {
    public static long a(long j) {
        if (j < 1) {
            return 1L;
        }
        return j;
    }

    public static double b(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float c(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int d(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long e(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sbR = t00.r("Cannot coerce value to an empty range: maximum ", j3, " is less than minimum ");
        sbR.append(j2);
        sbR.append('.');
        throw new IllegalArgumentException(sbR.toString());
    }

    public static Object f(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return yx.a(bundle, str, h5.class);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (h5.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static kv1 g(mv1 mv1Var, int i) {
        xv1.f(mv1Var, "<this>");
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i2 = mv1Var.R;
        int i3 = mv1Var.S;
        if (mv1Var.T <= 0) {
            i = -i;
        }
        return new kv1(i2, i3, i);
    }

    public static mv1 h(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new mv1(i, i2 - 1, 1);
        }
        mv1 mv1Var = mv1.U;
        return mv1.U;
    }
}
