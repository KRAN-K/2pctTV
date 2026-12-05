package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nc2 {
    public static final nc2 f = new nc2(new mc2());
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        int i2 = lw4.a;
        g = Integer.toString(0, 36);
        h = Integer.toString(1, 36);
        i = Integer.toString(2, 36);
        j = Integer.toString(3, 36);
        k = Integer.toString(4, 36);
    }

    public nc2(mc2 mc2Var) {
        long j2 = mc2Var.a;
        long j3 = mc2Var.b;
        long j4 = mc2Var.c;
        float f2 = mc2Var.d;
        float f3 = mc2Var.e;
        this.a = j2;
        this.b = j3;
        this.c = j4;
        this.d = f2;
        this.e = f3;
    }

    public static nc2 b(Bundle bundle) {
        mc2 mc2Var = new mc2();
        nc2 nc2Var = f;
        mc2Var.a = bundle.getLong(g, nc2Var.a);
        mc2Var.b = bundle.getLong(h, nc2Var.b);
        mc2Var.c = bundle.getLong(i, nc2Var.c);
        mc2Var.d = bundle.getFloat(j, nc2Var.d);
        mc2Var.e = bundle.getFloat(k, nc2Var.e);
        return new nc2(mc2Var);
    }

    public final mc2 a() {
        mc2 mc2Var = new mc2();
        mc2Var.a = this.a;
        mc2Var.b = this.b;
        mc2Var.c = this.c;
        mc2Var.d = this.d;
        mc2Var.e = this.e;
        return mc2Var;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        nc2 nc2Var = f;
        long j2 = nc2Var.a;
        long j3 = this.a;
        if (j3 != j2) {
            bundle.putLong(g, j3);
        }
        long j4 = nc2Var.b;
        long j5 = this.b;
        if (j5 != j4) {
            bundle.putLong(h, j5);
        }
        long j6 = nc2Var.c;
        long j7 = this.c;
        if (j7 != j6) {
            bundle.putLong(i, j7);
        }
        float f2 = nc2Var.d;
        float f3 = this.d;
        if (f3 != f2) {
            bundle.putFloat(j, f3);
        }
        float f4 = nc2Var.e;
        float f5 = this.e;
        if (f5 != f4) {
            bundle.putFloat(k, f5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc2)) {
            return false;
        }
        nc2 nc2Var = (nc2) obj;
        return this.a == nc2Var.a && this.b == nc2Var.b && this.c == nc2Var.c && this.d == nc2Var.d && this.e == nc2Var.e;
    }

    public final int hashCode() {
        long j2 = this.a;
        long j3 = this.b;
        int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.c;
        int i3 = (i2 + ((int) ((j4 >>> 32) ^ j4))) * 31;
        float f2 = this.d;
        int iFloatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.e;
        return iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }
}
