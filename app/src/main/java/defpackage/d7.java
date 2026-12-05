package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d7 {
    public static final d7 g = new d7(null, new c7[0], 0, -9223372036854775807L, 0);
    public static final c7 h = new c7(0).c(0);
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public final Object a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;
    public final c7[] f;

    static {
        int i2 = lw4.a;
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
    }

    public d7(Object obj, c7[] c7VarArr, long j2, long j3, int i2) {
        this.a = obj;
        this.c = j2;
        this.d = j3;
        this.b = c7VarArr.length + i2;
        this.f = c7VarArr;
        this.e = i2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[SYNTHETIC] */
    public static d7 a(Bundle bundle) {
        c7[] c7VarArr;
        int i2;
        tc2[] tc2VarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(i);
        int i3 = 0;
        if (parcelableArrayList == null) {
            c7VarArr = new c7[0];
        } else {
            c7[] c7VarArr2 = new c7[parcelableArrayList.size()];
            int i4 = 0;
            while (i4 < parcelableArrayList.size()) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i4);
                long j2 = bundle2.getLong(c7.j);
                int i5 = bundle2.getInt(c7.k);
                int i6 = bundle2.getInt(c7.q);
                ArrayList parcelableArrayList2 = bundle2.getParcelableArrayList(c7.l);
                ArrayList parcelableArrayList3 = bundle2.getParcelableArrayList(c7.r);
                int[] intArray = bundle2.getIntArray(c7.m);
                long[] longArray = bundle2.getLongArray(c7.n);
                long j3 = bundle2.getLong(c7.o);
                boolean z = bundle2.getBoolean(c7.p);
                if (intArray == null) {
                    intArray = new int[i3];
                }
                if (parcelableArrayList3 != null) {
                    tc2VarArr = new tc2[parcelableArrayList3.size()];
                    for (int i7 = i3; i7 < parcelableArrayList3.size(); i7++) {
                        Bundle bundle3 = (Bundle) parcelableArrayList3.get(i7);
                        tc2VarArr[i7] = bundle3 == null ? null : tc2.b(bundle3);
                    }
                } else {
                    if (parcelableArrayList2 != null) {
                        tc2[] tc2VarArr2 = new tc2[parcelableArrayList2.size()];
                        for (int i8 = 0; i8 < parcelableArrayList2.size(); i8++) {
                            Uri uri = (Uri) parcelableArrayList2.get(i8);
                            tc2VarArr2[i8] = uri == null ? null : tc2.c(uri);
                        }
                        tc2VarArr = tc2VarArr2;
                    } else {
                        i2 = 0;
                        tc2VarArr = new tc2[0];
                    }
                    if (longArray == null) {
                        longArray = new long[i2];
                    }
                    c7VarArr2[i4] = new c7(j2, i5, i6, intArray, tc2VarArr, longArray, j3, z);
                    i4++;
                    i3 = 0;
                }
                i2 = 0;
                if (longArray == null) {
                    longArray = new long[i2];
                }
                c7VarArr2[i4] = new c7(j2, i5, i6, intArray, tc2VarArr, longArray, j3, z);
                i4++;
                i3 = 0;
            }
            c7VarArr = c7VarArr2;
        }
        return new d7(null, c7VarArr, bundle.getLong(j, 0L), bundle.getLong(k, -9223372036854775807L), bundle.getInt(l, 0));
    }

    public final c7 b(int i2) {
        int i3 = this.e;
        return i2 < i3 ? h : this.f[i2 - i3];
    }

    public final int c(long j2, long j3) {
        int i2;
        c7 c7VarB;
        int i3;
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i4 = this.e;
            while (true) {
                i2 = this.b;
                if (i4 >= i2 || ((b(i4).a == Long.MIN_VALUE || b(i4).a > j2) && ((i3 = (c7VarB = b(i4)).b) == -1 || c7VarB.b(-1) < i3))) {
                    break;
                }
                i4++;
            }
            if (i4 < i2) {
                return i4;
            }
        }
        return -1;
    }

    public final int d(long j2, long j3) {
        int i2 = this.b - 1;
        int i3 = i2 - (e(i2) ? 1 : 0);
        while (i3 >= 0 && j2 != Long.MIN_VALUE) {
            c7 c7VarB = b(i3);
            long j4 = c7VarB.a;
            if (j4 != Long.MIN_VALUE) {
                if (j2 >= j4) {
                    break;
                }
                i3--;
            } else {
                if (j3 != -9223372036854775807L && ((!c7VarB.i || c7VarB.b != -1) && j2 >= j3)) {
                    break;
                }
                i3--;
            }
        }
        if (i3 >= 0) {
            c7 c7VarB2 = b(i3);
            int i4 = c7VarB2.b;
            if (i4 != -1) {
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = c7VarB2.f[i5];
                    if (i6 != 0 && i6 != 1) {
                    }
                }
            }
            return i3;
        }
        return -1;
    }

    public final boolean e(int i2) {
        if (i2 != this.b - 1) {
            return false;
        }
        c7 c7VarB = b(i2);
        return c7VarB.i && c7VarB.a == Long.MIN_VALUE && c7VarB.b == -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d7.class == obj.getClass()) {
            d7 d7Var = (d7) obj;
            if (lw4.a(this.a, d7Var.a) && this.b == d7Var.b && this.c == d7Var.c && this.d == d7Var.d && this.e == d7Var.e && Arrays.equals(this.f, d7Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (c7 c7Var : this.f) {
            c7Var.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putLong(c7.j, c7Var.a);
            bundle2.putInt(c7.k, c7Var.b);
            bundle2.putInt(c7.q, c7Var.c);
            bundle2.putParcelableArrayList(c7.l, new ArrayList<>(Arrays.asList(c7Var.d)));
            String str = c7.r;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            tc2[] tc2VarArr = c7Var.e;
            int length = tc2VarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                tc2 tc2Var = tc2VarArr[i2];
                arrayList2.add(tc2Var == null ? null : tc2Var.d(true));
            }
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putIntArray(c7.m, c7Var.f);
            bundle2.putLongArray(c7.n, c7Var.g);
            bundle2.putLong(c7.o, c7Var.h);
            bundle2.putBoolean(c7.p, c7Var.i);
            arrayList.add(bundle2);
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(i, arrayList);
        }
        long j2 = this.c;
        if (j2 != 0) {
            bundle.putLong(j, j2);
        }
        long j3 = this.d;
        if (j3 != -9223372036854775807L) {
            bundle.putLong(k, j3);
        }
        int i3 = this.e;
        if (i3 != 0) {
            bundle.putInt(l, i3);
        }
        return bundle;
    }

    public final d7 g(int i2, int i3) {
        r26.c(i3 > 0);
        int i4 = i2 - this.e;
        c7[] c7VarArr = this.f;
        if (c7VarArr[i4].b == i3) {
            return this;
        }
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7VarArr2[i4] = c7VarArr[i4].c(i3);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 h(long[] jArr, int i2) {
        int i3 = i2 - this.e;
        c7[] c7VarArr = this.f;
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7VarArr2[i3] = c7VarArr2[i3].d(jArr);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final int hashCode() {
        int i2 = this.b * 31;
        Object obj = this.a;
        return Arrays.hashCode(this.f) + ((((((((i2 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + this.e) * 31);
    }

    public final d7 i(int i2, int i3) {
        int i4 = i2 - this.e;
        c7[] c7VarArr = this.f;
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7VarArr2[i4] = c7VarArr2[i4].e(4, i3);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 j(int i2, int i3, tc2 tc2Var) {
        oc2 oc2Var;
        int i4 = i2 - this.e;
        c7[] c7VarArr = this.f;
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        r26.g(c7VarArr2[i4].i || !((oc2Var = tc2Var.b) == null || oc2Var.a.equals(Uri.EMPTY)));
        c7 c7Var = c7VarArr2[i4];
        int[] iArr = c7Var.f;
        int length = iArr.length;
        int iMax = Math.max(i3 + 1, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArrA = c7Var.g;
        if (jArrA.length != iArrCopyOf.length) {
            jArrA = c7.a(jArrA, iArrCopyOf.length);
        }
        long[] jArr = jArrA;
        tc2[] tc2VarArr = (tc2[]) Arrays.copyOf(c7Var.e, iArrCopyOf.length);
        tc2VarArr[i3] = tc2Var;
        iArrCopyOf[i3] = 1;
        c7VarArr2[i4] = new c7(c7Var.a, c7Var.b, c7Var.c, iArrCopyOf, tc2VarArr, jArr, c7Var.h, c7Var.i);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 k(int i2, long j2) {
        int i3 = i2 - this.e;
        c7[] c7VarArr = this.f;
        if (c7VarArr[i3].h == j2) {
            return this;
        }
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7 c7Var = c7VarArr2[i3];
        c7VarArr2[i3] = new c7(c7Var.a, c7Var.b, c7Var.c, c7Var.f, c7Var.e, c7Var.g, j2, c7Var.i);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 l(int i2) {
        int i3 = i2 - this.e;
        c7[] c7VarArr = this.f;
        if (c7VarArr[i3].i) {
            return this;
        }
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7 c7Var = c7VarArr2[i3];
        c7VarArr2[i3] = new c7(c7Var.a, c7Var.b, c7Var.c, c7Var.f, c7Var.e, c7Var.g, c7Var.h, true);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 m(int i2, long j2) {
        int i3 = i2 - this.e;
        c7 c7Var = new c7(j2);
        int i4 = lw4.a;
        c7[] c7VarArr = this.f;
        Object[] objArrCopyOf = Arrays.copyOf(c7VarArr, c7VarArr.length + 1);
        objArrCopyOf[c7VarArr.length] = c7Var;
        c7[] c7VarArr2 = (c7[]) objArrCopyOf;
        System.arraycopy(c7VarArr2, i3, c7VarArr2, i3 + 1, c7VarArr.length - i3);
        c7VarArr2[i3] = c7Var;
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 n(int i2, int i3) {
        int i4 = i2 - this.e;
        c7[] c7VarArr = this.f;
        if (c7VarArr[i4].c == i3) {
            return this;
        }
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7 c7Var = c7VarArr2[i4];
        c7VarArr2[i4] = new c7(c7Var.a, c7Var.b, i3, c7Var.f, c7Var.e, c7Var.g, c7Var.h, c7Var.i);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 o(int i2, int i3) {
        int i4 = i2 - this.e;
        c7[] c7VarArr = this.f;
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7VarArr2[i4] = c7VarArr2[i4].e(3, i3);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 p(int i2, int i3) {
        int i4 = i2 - this.e;
        c7[] c7VarArr = this.f;
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7VarArr2[i4] = c7VarArr2[i4].e(2, i3);
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final d7 q(int i2) {
        c7 c7Var;
        int i3 = i2 - this.e;
        c7[] c7VarArr = this.f;
        c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
        c7 c7Var2 = c7VarArr2[i3];
        if (c7Var2.b == -1) {
            c7Var = new c7(c7Var2.a, 0, c7Var2.c, new int[0], new tc2[0], new long[0], c7Var2.h, c7Var2.i);
        } else {
            int[] iArr = c7Var2.f;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i4 = 0; i4 < length; i4++) {
                int i5 = iArrCopyOf[i4];
                if (i5 == 1 || i5 == 0) {
                    iArrCopyOf[i4] = 2;
                }
            }
            c7Var = new c7(c7Var2.a, length, c7Var2.c, iArrCopyOf, c7Var2.e, c7Var2.g, c7Var2.h, c7Var2.i);
        }
        c7VarArr2[i3] = c7Var;
        return new d7(this.a, c7VarArr2, this.c, this.d, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=");
        sb.append(this.a);
        sb.append(", adResumePositionUs=");
        sb.append(this.c);
        sb.append(", adGroups=[");
        int i2 = 0;
        while (true) {
            c7[] c7VarArr = this.f;
            if (i2 >= c7VarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=");
            sb.append(c7VarArr[i2].a);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < c7VarArr[i2].f.length; i3++) {
                sb.append("ad(state=");
                int i4 = c7VarArr[i2].f[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(c7VarArr[i2].g[i3]);
                sb.append(')');
                if (i3 < c7VarArr[i2].f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < c7VarArr.length - 1) {
                sb.append(", ");
            }
            i2++;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d7(Object obj, long... jArr) {
        int length = jArr.length;
        c7[] c7VarArr = new c7[length];
        for (int i2 = 0; i2 < length; i2++) {
            c7VarArr[i2] = new c7(jArr[i2]);
        }
        this(obj, c7VarArr, 0L, -9223372036854775807L, 0);
    }
}
