package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c7 {
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public final long a;
    public final int b;
    public final int c;
    public final Uri[] d;
    public final tc2[] e;
    public final int[] f;
    public final long[] g;
    public final long h;
    public final boolean i;

    static {
        int i = lw4.a;
        j = Integer.toString(0, 36);
        k = Integer.toString(1, 36);
        l = Integer.toString(2, 36);
        m = Integer.toString(3, 36);
        n = Integer.toString(4, 36);
        o = Integer.toString(5, 36);
        p = Integer.toString(6, 36);
        q = Integer.toString(7, 36);
        r = Integer.toString(8, 36);
    }

    public c7(long j2) {
        this(j2, -1, -1, new int[0], new tc2[0], new long[0], 0L, false);
    }

    public static long[] a(long[] jArr, int i) {
        int length = jArr.length;
        int iMax = Math.max(i, length);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
        Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
        return jArrCopyOf;
    }

    public final int b(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.f;
            if (i3 >= iArr.length || this.i || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final c7 c(int i) {
        int[] iArr = this.f;
        int length = iArr.length;
        int iMax = Math.max(i, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArrA = a(this.g, i);
        return new c7(this.a, i, this.c, iArrCopyOf, (tc2[]) Arrays.copyOf(this.e, i), jArrA, this.h, this.i);
    }

    public final c7 d(long[] jArr) {
        int length = jArr.length;
        tc2[] tc2VarArr = this.e;
        if (length < tc2VarArr.length) {
            jArr = a(jArr, tc2VarArr.length);
        } else if (this.b != -1 && jArr.length > tc2VarArr.length) {
            jArr = Arrays.copyOf(jArr, tc2VarArr.length);
        }
        return new c7(this.a, this.b, this.c, this.f, this.e, jArr, this.h, this.i);
    }

    public final c7 e(int i, int i2) {
        int i3 = this.b;
        r26.c(i3 == -1 || i2 < i3);
        int[] iArr = this.f;
        int length = iArr.length;
        int iMax = Math.max(i2 + 1, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        int i4 = iArrCopyOf[i2];
        r26.c(i4 == 0 || i4 == 1 || i4 == i);
        long[] jArrA = this.g;
        if (jArrA.length != iArrCopyOf.length) {
            jArrA = a(jArrA, iArrCopyOf.length);
        }
        long[] jArr = jArrA;
        tc2[] tc2VarArr = this.e;
        if (tc2VarArr.length != iArrCopyOf.length) {
            tc2VarArr = (tc2[]) Arrays.copyOf(tc2VarArr, iArrCopyOf.length);
        }
        tc2[] tc2VarArr2 = tc2VarArr;
        iArrCopyOf[i2] = i;
        return new c7(this.a, this.b, this.c, iArrCopyOf, tc2VarArr2, jArr, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c7.class == obj.getClass()) {
            c7 c7Var = (c7) obj;
            if (this.a == c7Var.a && this.b == c7Var.b && this.c == c7Var.c && Arrays.equals(this.e, c7Var.e) && Arrays.equals(this.f, c7Var.f) && Arrays.equals(this.g, c7Var.g) && this.h == c7Var.h && this.i == c7Var.i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((this.b * 31) + this.c) * 31;
        long j2 = this.a;
        int iHashCode = (Arrays.hashCode(this.g) + ((Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31)) * 31)) * 31)) * 31;
        long j3 = this.h;
        return ((iHashCode + ((int) ((j3 >>> 32) ^ j3))) * 31) + (this.i ? 1 : 0);
    }

    public c7(long j2, int i, int i2, int[] iArr, tc2[] tc2VarArr, long[] jArr, long j3, boolean z) {
        Uri uri;
        int i3 = 0;
        r26.c(iArr.length == tc2VarArr.length);
        this.a = j2;
        this.b = i;
        this.c = i2;
        this.f = iArr;
        this.e = tc2VarArr;
        this.g = jArr;
        this.h = j3;
        this.i = z;
        this.d = new Uri[tc2VarArr.length];
        while (true) {
            Uri[] uriArr = this.d;
            if (i3 >= uriArr.length) {
                return;
            }
            tc2 tc2Var = tc2VarArr[i3];
            if (tc2Var == null) {
                uri = null;
            } else {
                oc2 oc2Var = tc2Var.b;
                oc2Var.getClass();
                uri = oc2Var.a;
            }
            uriArr[i3] = uri;
            i3++;
        }
    }
}
