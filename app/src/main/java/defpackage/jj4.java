package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class jj4 {
    public static final jj4 C = new jj4(new ij4());
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public final ut1 A;
    public final wt1 B;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final st1 l;
    public final int m;
    public final st1 n;
    public final int o;
    public final int p;
    public final int q;
    public final st1 r;
    public final hj4 s;
    public final st1 t;
    public final int u;
    public final int v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    static {
        int i = lw4.a;
        D = Integer.toString(1, 36);
        E = Integer.toString(2, 36);
        F = Integer.toString(3, 36);
        G = Integer.toString(4, 36);
        H = Integer.toString(5, 36);
        I = Integer.toString(6, 36);
        J = Integer.toString(7, 36);
        K = Integer.toString(8, 36);
        L = Integer.toString(9, 36);
        M = Integer.toString(10, 36);
        N = Integer.toString(11, 36);
        O = Integer.toString(12, 36);
        P = Integer.toString(13, 36);
        Q = Integer.toString(14, 36);
        R = Integer.toString(15, 36);
        S = Integer.toString(16, 36);
        T = Integer.toString(17, 36);
        U = Integer.toString(18, 36);
        V = Integer.toString(19, 36);
        W = Integer.toString(20, 36);
        X = Integer.toString(21, 36);
        Y = Integer.toString(22, 36);
        Z = Integer.toString(23, 36);
        a0 = Integer.toString(24, 36);
        b0 = Integer.toString(25, 36);
        c0 = Integer.toString(26, 36);
        d0 = Integer.toString(27, 36);
        e0 = Integer.toString(28, 36);
        f0 = Integer.toString(29, 36);
        g0 = Integer.toString(30, 36);
        h0 = Integer.toString(31, 36);
    }

    public jj4(ij4 ij4Var) {
        this.a = ij4Var.a;
        this.b = ij4Var.b;
        this.c = ij4Var.c;
        this.d = ij4Var.d;
        this.e = ij4Var.e;
        this.f = ij4Var.f;
        this.g = ij4Var.g;
        this.h = ij4Var.h;
        this.i = ij4Var.i;
        this.j = ij4Var.j;
        this.k = ij4Var.k;
        this.l = ij4Var.l;
        this.m = ij4Var.m;
        this.n = ij4Var.n;
        this.o = ij4Var.o;
        this.p = ij4Var.p;
        this.q = ij4Var.q;
        this.r = ij4Var.r;
        this.s = ij4Var.s;
        this.t = ij4Var.t;
        this.u = ij4Var.u;
        this.v = ij4Var.v;
        this.w = ij4Var.w;
        this.x = ij4Var.x;
        this.y = ij4Var.y;
        this.z = ij4Var.z;
        this.A = ut1.a(ij4Var.A);
        this.B = wt1.m(ij4Var.B);
    }

    public static jj4 b(Bundle bundle) {
        hj4 hj4Var;
        ij4 ij4Var = new ij4();
        jj4 jj4Var = C;
        ij4Var.a = bundle.getInt(I, jj4Var.a);
        ij4Var.b = bundle.getInt(J, jj4Var.b);
        ij4Var.c = bundle.getInt(K, jj4Var.c);
        ij4Var.d = bundle.getInt(L, jj4Var.d);
        ij4Var.e = bundle.getInt(M, jj4Var.e);
        ij4Var.f = bundle.getInt(N, jj4Var.f);
        ij4Var.g = bundle.getInt(O, jj4Var.g);
        ij4Var.h = bundle.getInt(P, jj4Var.h);
        ij4Var.i = bundle.getInt(Q, jj4Var.i);
        ij4Var.j = bundle.getInt(R, jj4Var.j);
        ij4Var.k = bundle.getBoolean(S, jj4Var.k);
        String[] stringArray = bundle.getStringArray(T);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        ij4Var.l = st1.n(stringArray);
        ij4Var.m = bundle.getInt(b0, jj4Var.m);
        String[] stringArray2 = bundle.getStringArray(D);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        ij4Var.n = ij4.g(stringArray2);
        ij4Var.o = bundle.getInt(E, jj4Var.o);
        ij4Var.p = bundle.getInt(U, jj4Var.p);
        ij4Var.q = bundle.getInt(V, jj4Var.q);
        String[] stringArray3 = bundle.getStringArray(W);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        ij4Var.r = st1.n(stringArray3);
        Bundle bundle2 = bundle.getBundle(g0);
        if (bundle2 != null) {
            gj4 gj4Var = new gj4();
            String str = hj4.e;
            hj4 hj4Var2 = hj4.d;
            gj4Var.a = bundle2.getInt(str, hj4Var2.a);
            gj4Var.b = bundle2.getBoolean(hj4.f, hj4Var2.b);
            gj4Var.c = bundle2.getBoolean(hj4.g, hj4Var2.c);
            hj4Var = new hj4(gj4Var);
        } else {
            gj4 gj4Var2 = new gj4();
            hj4 hj4Var3 = hj4.d;
            gj4Var2.a = bundle.getInt(d0, hj4Var3.a);
            gj4Var2.b = bundle.getBoolean(e0, hj4Var3.b);
            gj4Var2.c = bundle.getBoolean(f0, hj4Var3.c);
            hj4Var = new hj4(gj4Var2);
        }
        ij4Var.s = hj4Var;
        String[] stringArray4 = bundle.getStringArray(F);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        ij4Var.t = ij4.g(stringArray4);
        ij4Var.u = bundle.getInt(G, jj4Var.u);
        ij4Var.v = bundle.getInt(c0, jj4Var.v);
        ij4Var.w = bundle.getBoolean(H, jj4Var.w);
        ij4Var.x = bundle.getBoolean(h0, jj4Var.x);
        ij4Var.y = bundle.getBoolean(X, jj4Var.y);
        ij4Var.z = bundle.getBoolean(Y, jj4Var.z);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Z);
        dj3 dj3VarB = parcelableArrayList == null ? dj3.V : xx.b(new ca4(5), parcelableArrayList);
        ij4Var.A = new HashMap();
        for (int i = 0; i < dj3VarB.U; i++) {
            fj4 fj4Var = (fj4) dj3VarB.get(i);
            ij4Var.A.put(fj4Var.a, fj4Var);
        }
        int[] intArray = bundle.getIntArray(a0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        ij4Var.B = new HashSet();
        for (int i2 : intArray) {
            ij4Var.B.add(Integer.valueOf(i2));
        }
        return new jj4(ij4Var);
    }

    public ij4 a() {
        ij4 ij4Var = new ij4();
        ij4Var.f(this);
        return ij4Var;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(I, this.a);
        bundle.putInt(J, this.b);
        bundle.putInt(K, this.c);
        bundle.putInt(L, this.d);
        bundle.putInt(M, this.e);
        bundle.putInt(N, this.f);
        bundle.putInt(O, this.g);
        bundle.putInt(P, this.h);
        bundle.putInt(Q, this.i);
        bundle.putInt(R, this.j);
        bundle.putBoolean(S, this.k);
        bundle.putStringArray(T, (String[]) this.l.toArray(new String[0]));
        bundle.putInt(b0, this.m);
        bundle.putStringArray(D, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(E, this.o);
        bundle.putInt(U, this.p);
        bundle.putInt(V, this.q);
        bundle.putStringArray(W, (String[]) this.r.toArray(new String[0]));
        bundle.putStringArray(F, (String[]) this.t.toArray(new String[0]));
        bundle.putInt(G, this.u);
        bundle.putInt(c0, this.v);
        bundle.putBoolean(H, this.w);
        hj4 hj4Var = this.s;
        bundle.putInt(d0, hj4Var.a);
        boolean z = hj4Var.b;
        bundle.putBoolean(e0, z);
        boolean z2 = hj4Var.c;
        bundle.putBoolean(f0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(hj4.e, hj4Var.a);
        bundle2.putBoolean(hj4.f, z);
        bundle2.putBoolean(hj4.g, z2);
        bundle.putBundle(g0, bundle2);
        bundle.putBoolean(h0, this.x);
        bundle.putBoolean(X, this.y);
        bundle.putBoolean(Y, this.z);
        mt1<fj4> mt1VarH = this.A.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(mt1VarH.size());
        for (fj4 fj4Var : mt1VarH) {
            fj4Var.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(fj4.c, fj4Var.a.c());
            bundle3.putIntArray(fj4.d, ex2.i(fj4Var.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(Z, arrayList);
        bundle.putIntArray(a0, ex2.i(this.B));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            jj4 jj4Var = (jj4) obj;
            if (this.a == jj4Var.a && this.b == jj4Var.b && this.c == jj4Var.c && this.d == jj4Var.d && this.e == jj4Var.e && this.f == jj4Var.f && this.g == jj4Var.g && this.h == jj4Var.h && this.k == jj4Var.k && this.i == jj4Var.i && this.j == jj4Var.j && this.l.equals(jj4Var.l) && this.m == jj4Var.m && this.n.equals(jj4Var.n) && this.o == jj4Var.o && this.p == jj4Var.p && this.q == jj4Var.q && this.r.equals(jj4Var.r) && this.s.equals(jj4Var.s) && this.t.equals(jj4Var.t) && this.u == jj4Var.u && this.v == jj4Var.v && this.w == jj4Var.w && this.x == jj4Var.x && this.y == jj4Var.y && this.z == jj4Var.z) {
                ut1 ut1Var = jj4Var.A;
                ut1 ut1Var2 = this.A;
                ut1Var2.getClass();
                if (mj5.c(ut1Var2, ut1Var) && this.B.equals(jj4Var.B)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.B.hashCode() + ((this.A.hashCode() + ((((((((((((((this.t.hashCode() + ((this.s.hashCode() + ((this.r.hashCode() + ((((((((this.n.hashCode() + ((((this.l.hashCode() + ((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.k ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31)) * 31) + this.m) * 31)) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31)) * 31)) * 31)) * 31) + this.u) * 31) + this.v) * 31) + (this.w ? 1 : 0)) * 31) + (this.x ? 1 : 0)) * 31) + (this.y ? 1 : 0)) * 31) + (this.z ? 1 : 0)) * 31)) * 31);
    }
}
