package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mc1 {
    public static final mc1 L = new mc1(new lc1());
    public static final String M = Integer.toString(0, 36);
    public static final String N = Integer.toString(1, 36);
    public static final String O = Integer.toString(2, 36);
    public static final String P = Integer.toString(3, 36);
    public static final String Q = Integer.toString(4, 36);
    public static final String R = Integer.toString(5, 36);
    public static final String S = Integer.toString(6, 36);
    public static final String T = Integer.toString(7, 36);
    public static final String U = Integer.toString(8, 36);
    public static final String V = Integer.toString(9, 36);
    public static final String W = Integer.toString(10, 36);
    public static final String X = Integer.toString(11, 36);
    public static final String Y = Integer.toString(12, 36);
    public static final String Z = Integer.toString(13, 36);
    public static final String a0 = Integer.toString(14, 36);
    public static final String b0 = Integer.toString(15, 36);
    public static final String c0 = Integer.toString(16, 36);
    public static final String d0 = Integer.toString(17, 36);
    public static final String e0 = Integer.toString(18, 36);
    public static final String f0 = Integer.toString(19, 36);
    public static final String g0 = Integer.toString(20, 36);
    public static final String h0 = Integer.toString(21, 36);
    public static final String i0 = Integer.toString(22, 36);
    public static final String j0 = Integer.toString(23, 36);
    public static final String k0 = Integer.toString(24, 36);
    public static final String l0 = Integer.toString(25, 36);
    public static final String m0 = Integer.toString(26, 36);
    public static final String n0 = Integer.toString(27, 36);
    public static final String o0 = Integer.toString(28, 36);
    public static final String p0 = Integer.toString(29, 36);
    public static final String q0 = Integer.toString(30, 36);
    public static final String r0 = Integer.toString(31, 36);
    public static final String s0 = Integer.toString(32, 36);
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public int K;
    public final String a;
    public final String b;
    public final st1 c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final zk2 k;
    public final String l;
    public final String m;
    public final int n;
    public final int o;
    public final List p;
    public final ly0 q;
    public final long r;
    public final int s;
    public final int t;
    public final float u;
    public final int v;
    public final float w;
    public final byte[] x;
    public final int y;
    public final rc0 z;

    public mc1(lc1 lc1Var) {
        boolean z;
        String str;
        this.a = lc1Var.a;
        String strR = lw4.R(lc1Var.d);
        this.d = strR;
        if (lc1Var.c.isEmpty() && lc1Var.b != null) {
            this.c = st1.q(new s02(strR, lc1Var.b));
            this.b = lc1Var.b;
        } else if (lc1Var.c.isEmpty() || lc1Var.b != null) {
            if (!lc1Var.c.isEmpty() || lc1Var.b != null) {
                int i = 0;
                while (true) {
                    if (i >= lc1Var.c.size()) {
                        z = false;
                        break;
                    } else {
                        if (((s02) lc1Var.c.get(i)).b.equals(lc1Var.b)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                z = true;
                break;
            }
            r26.g(z);
            this.c = lc1Var.c;
            this.b = lc1Var.b;
        } else {
            st1 st1Var = lc1Var.c;
            this.c = st1Var;
            int size = st1Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((s02) st1Var.get(0)).b;
                    break;
                }
                Object obj = st1Var.get(i2);
                i2++;
                s02 s02Var = (s02) obj;
                if (TextUtils.equals(s02Var.a, strR)) {
                    str = s02Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = lc1Var.e;
        this.f = lc1Var.f;
        int i3 = lc1Var.g;
        this.g = i3;
        int i4 = lc1Var.h;
        this.h = i4;
        this.i = i4 != -1 ? i4 : i3;
        this.j = lc1Var.i;
        this.k = lc1Var.j;
        this.l = lc1Var.k;
        this.m = lc1Var.l;
        this.n = lc1Var.m;
        this.o = lc1Var.n;
        List list = lc1Var.o;
        this.p = list == null ? Collections.EMPTY_LIST : list;
        ly0 ly0Var = lc1Var.p;
        this.q = ly0Var;
        this.r = lc1Var.q;
        this.s = lc1Var.r;
        this.t = lc1Var.s;
        this.u = lc1Var.t;
        int i5 = lc1Var.u;
        this.v = i5 == -1 ? 0 : i5;
        float f = lc1Var.v;
        this.w = f == -1.0f ? 1.0f : f;
        this.x = lc1Var.w;
        this.y = lc1Var.x;
        this.z = lc1Var.y;
        this.A = lc1Var.z;
        this.B = lc1Var.A;
        this.C = lc1Var.B;
        int i6 = lc1Var.C;
        this.D = i6 == -1 ? 0 : i6;
        int i7 = lc1Var.D;
        this.E = i7 != -1 ? i7 : 0;
        this.F = lc1Var.E;
        this.G = lc1Var.F;
        this.H = lc1Var.G;
        this.I = lc1Var.H;
        int i8 = lc1Var.I;
        if (i8 != 0 || ly0Var == null) {
            this.J = i8;
        } else {
            this.J = 1;
        }
    }

    public final lc1 a() {
        lc1 lc1Var = new lc1();
        lc1Var.a = this.a;
        lc1Var.b = this.b;
        lc1Var.c = this.c;
        lc1Var.d = this.d;
        lc1Var.e = this.e;
        lc1Var.f = this.f;
        lc1Var.g = this.g;
        lc1Var.h = this.h;
        lc1Var.i = this.j;
        lc1Var.j = this.k;
        lc1Var.k = this.l;
        lc1Var.l = this.m;
        lc1Var.m = this.n;
        lc1Var.n = this.o;
        lc1Var.o = this.p;
        lc1Var.p = this.q;
        lc1Var.q = this.r;
        lc1Var.r = this.s;
        lc1Var.s = this.t;
        lc1Var.t = this.u;
        lc1Var.u = this.v;
        lc1Var.v = this.w;
        lc1Var.w = this.x;
        lc1Var.x = this.y;
        lc1Var.y = this.z;
        lc1Var.z = this.A;
        lc1Var.A = this.B;
        lc1Var.B = this.C;
        lc1Var.C = this.D;
        lc1Var.D = this.E;
        lc1Var.E = this.F;
        lc1Var.F = this.G;
        lc1Var.G = this.H;
        lc1Var.H = this.I;
        lc1Var.I = this.J;
        return lc1Var;
    }

    public final boolean b(mc1 mc1Var) {
        List list = this.p;
        if (list.size() != mc1Var.p.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) mc1Var.p.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final Bundle c(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString(M, this.a);
        bundle.putString(N, this.b);
        st1<s02> st1Var = this.c;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(st1Var.size());
        for (s02 s02Var : st1Var) {
            s02Var.getClass();
            Bundle bundle2 = new Bundle();
            String str = s02Var.a;
            if (str != null) {
                bundle2.putString(s02.c, str);
            }
            bundle2.putString(s02.d, s02Var.b);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(s0, arrayList);
        bundle.putString(O, this.d);
        bundle.putInt(P, this.e);
        bundle.putInt(Q, this.f);
        bundle.putInt(R, this.g);
        bundle.putInt(S, this.h);
        bundle.putString(T, this.j);
        if (!z) {
            bundle.putParcelable(U, this.k);
        }
        bundle.putString(V, this.l);
        bundle.putString(W, this.m);
        bundle.putInt(X, this.n);
        int i = 0;
        while (true) {
            List list = this.p;
            if (i >= list.size()) {
                break;
            }
            bundle.putByteArray(Y + "_" + Integer.toString(i, 36), (byte[]) list.get(i));
            i++;
        }
        bundle.putParcelable(Z, this.q);
        bundle.putLong(a0, this.r);
        bundle.putInt(b0, this.s);
        bundle.putInt(c0, this.t);
        bundle.putFloat(d0, this.u);
        bundle.putInt(e0, this.v);
        bundle.putFloat(f0, this.w);
        bundle.putByteArray(g0, this.x);
        bundle.putInt(h0, this.y);
        rc0 rc0Var = this.z;
        if (rc0Var != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt(rc0.i, rc0Var.a);
            bundle3.putInt(rc0.j, rc0Var.b);
            bundle3.putInt(rc0.k, rc0Var.c);
            bundle3.putByteArray(rc0.l, rc0Var.d);
            bundle3.putInt(rc0.m, rc0Var.e);
            bundle3.putInt(rc0.n, rc0Var.f);
            bundle.putBundle(i0, bundle3);
        }
        bundle.putInt(j0, this.A);
        bundle.putInt(k0, this.B);
        bundle.putInt(l0, this.C);
        bundle.putInt(m0, this.D);
        bundle.putInt(n0, this.E);
        bundle.putInt(o0, this.F);
        bundle.putInt(q0, this.H);
        bundle.putInt(r0, this.I);
        bundle.putInt(p0, this.J);
        return bundle;
    }

    public final mc1 d(mc1 mc1Var) {
        String str;
        String str2;
        int i;
        int i2;
        if (this == mc1Var) {
            return this;
        }
        int iH = nl2.h(this.m);
        String str3 = mc1Var.a;
        zk2 zk2VarE = mc1Var.k;
        st1 st1Var = mc1Var.c;
        int i3 = mc1Var.H;
        int i4 = mc1Var.I;
        String str4 = mc1Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (st1Var.isEmpty()) {
            st1Var = this.c;
        }
        if ((iH != 3 && iH != 1) || (str = mc1Var.d) == null) {
            str = this.d;
        }
        int i5 = this.g;
        if (i5 == -1) {
            i5 = mc1Var.g;
        }
        int i6 = this.h;
        if (i6 == -1) {
            i6 = mc1Var.h;
        }
        String str5 = this.j;
        if (str5 == null) {
            String strR = lw4.r(iH, mc1Var.j);
            if (lw4.b0(strR).length == 1) {
                str5 = strR;
            }
        }
        zk2 zk2Var = this.k;
        if (zk2Var != null) {
            zk2VarE = zk2Var.e(zk2VarE);
        }
        float f = this.u;
        if (f == -1.0f && iH == 2) {
            f = mc1Var.u;
        }
        int i7 = this.e | mc1Var.e;
        int i8 = this.f | mc1Var.f;
        ly0 ly0Var = mc1Var.q;
        ArrayList arrayList = new ArrayList();
        st1 st1Var2 = st1Var;
        if (ly0Var != null) {
            String str6 = ly0Var.T;
            ky0[] ky0VarArr = ly0Var.R;
            int length = ky0VarArr.length;
            int i9 = 0;
            while (i9 < length) {
                int i10 = i9;
                ky0 ky0Var = ky0VarArr[i10];
                int i11 = length;
                if (ky0Var.V != null) {
                    arrayList.add(ky0Var);
                }
                i9 = i10 + 1;
                length = i11;
            }
            str2 = str6;
        } else {
            str2 = null;
        }
        ly0 ly0Var2 = this.q;
        if (ly0Var2 != null) {
            if (str2 == null) {
                str2 = ly0Var2.T;
            }
            int size = arrayList.size();
            ky0[] ky0VarArr2 = ly0Var2.R;
            String str7 = str2;
            int length2 = ky0VarArr2.length;
            int i12 = 0;
            while (i12 < length2) {
                int i13 = i12;
                ky0 ky0Var2 = ky0VarArr2[i13];
                int i14 = length2;
                if (ky0Var2.V != null) {
                    UUID uuid = ky0Var2.S;
                    i2 = i4;
                    int i15 = 0;
                    while (true) {
                        if (i15 >= size) {
                            i = size;
                            arrayList.add(ky0Var2);
                            break;
                        }
                        i = size;
                        if (((ky0) arrayList.get(i15)).S.equals(uuid)) {
                            break;
                        }
                        i15++;
                        size = i;
                    }
                } else {
                    i = size;
                    i2 = i4;
                }
                i12 = i13 + 1;
                length2 = i14;
                i4 = i2;
                size = i;
            }
            str2 = str7;
        }
        int i16 = i4;
        ly0 ly0Var3 = arrayList.isEmpty() ? null : new ly0(str2, arrayList);
        lc1 lc1VarA = a();
        lc1VarA.a = str3;
        lc1VarA.b = str4;
        lc1VarA.c = st1.m(st1Var2);
        lc1VarA.d = str;
        lc1VarA.e = i7;
        lc1VarA.f = i8;
        lc1VarA.g = i5;
        lc1VarA.h = i6;
        lc1VarA.i = str5;
        lc1VarA.j = zk2VarE;
        lc1VarA.p = ly0Var3;
        lc1VarA.t = f;
        lc1VarA.G = i3;
        lc1VarA.H = i16;
        return new mc1(lc1VarA);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || mc1.class != obj.getClass()) {
            return false;
        }
        mc1 mc1Var = (mc1) obj;
        int i2 = this.K;
        return (i2 == 0 || (i = mc1Var.K) == 0 || i2 == i) && this.e == mc1Var.e && this.f == mc1Var.f && this.g == mc1Var.g && this.h == mc1Var.h && this.n == mc1Var.n && this.r == mc1Var.r && this.s == mc1Var.s && this.t == mc1Var.t && this.v == mc1Var.v && this.y == mc1Var.y && this.A == mc1Var.A && this.B == mc1Var.B && this.C == mc1Var.C && this.D == mc1Var.D && this.E == mc1Var.E && this.F == mc1Var.F && this.H == mc1Var.H && this.I == mc1Var.I && this.J == mc1Var.J && Float.compare(this.u, mc1Var.u) == 0 && Float.compare(this.w, mc1Var.w) == 0 && Objects.equals(this.a, mc1Var.a) && Objects.equals(this.b, mc1Var.b) && this.c.equals(mc1Var.c) && Objects.equals(this.j, mc1Var.j) && Objects.equals(this.l, mc1Var.l) && Objects.equals(this.m, mc1Var.m) && Objects.equals(this.d, mc1Var.d) && Arrays.equals(this.x, mc1Var.x) && Objects.equals(this.k, mc1Var.k) && Objects.equals(this.z, mc1Var.z) && Objects.equals(this.q, mc1Var.q) && b(mc1Var);
    }

    public final int hashCode() {
        if (this.K == 0) {
            String str = this.a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.d;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31;
            String str4 = this.j;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            zk2 zk2Var = this.k;
            int iHashCode5 = (iHashCode4 + (zk2Var == null ? 0 : zk2Var.hashCode())) * 961;
            String str5 = this.l;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.m;
            this.K = ((((((((((((((((((((Float.floatToIntBits(this.w) + ((((Float.floatToIntBits(this.u) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.n) * 31) + ((int) this.r)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.v) * 31)) * 31) + this.y) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F) * 31) + this.H) * 31) + this.I) * 31) + this.J;
        }
        return this.K;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        sb.append(this.j);
        sb.append(", ");
        sb.append(this.i);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.s);
        sb.append(", ");
        sb.append(this.t);
        sb.append(", ");
        sb.append(this.u);
        sb.append(", ");
        sb.append(this.z);
        sb.append("], [");
        sb.append(this.A);
        sb.append(", ");
        return sc0.h(sb, this.B, "])");
    }
}
