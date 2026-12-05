package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ij4 {
    public HashMap A;
    public HashSet B;
    public int e;
    public int f;
    public int g;
    public int h;
    public st1 l;
    public int m;
    public st1 n;
    public int o;
    public int p;
    public int q;
    public st1 r;
    public hj4 s;
    public st1 t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;

    public ij4() {
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        this.l = dj3Var;
        this.m = 0;
        this.n = dj3Var;
        this.o = 0;
        this.p = Integer.MAX_VALUE;
        this.q = Integer.MAX_VALUE;
        this.r = dj3Var;
        this.s = hj4.d;
        this.t = dj3Var;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = new HashMap();
        this.B = new HashSet();
    }

    public static dj3 g(String[] strArr) {
        pt1 pt1VarL = st1.l();
        strArr.getClass();
        for (String str : strArr) {
            str.getClass();
            pt1VarL.a(lw4.R(str));
        }
        return pt1VarL.f();
    }

    public void a(fj4 fj4Var) {
        this.A.put(fj4Var.a, fj4Var);
    }

    public jj4 b() {
        return new jj4(this);
    }

    public ij4 c() {
        this.A.clear();
        return this;
    }

    public ij4 d(int i) {
        Iterator it = this.A.values().iterator();
        while (it.hasNext()) {
            if (((fj4) it.next()).a.c == i) {
                it.remove();
            }
        }
        return this;
    }

    public void e() {
        i(Integer.MAX_VALUE);
    }

    public final void f(jj4 jj4Var) {
        this.a = jj4Var.a;
        this.b = jj4Var.b;
        this.c = jj4Var.c;
        this.d = jj4Var.d;
        this.e = jj4Var.e;
        this.f = jj4Var.f;
        this.g = jj4Var.g;
        this.h = jj4Var.h;
        this.i = jj4Var.i;
        this.j = jj4Var.j;
        this.k = jj4Var.k;
        this.l = jj4Var.l;
        this.m = jj4Var.m;
        this.n = jj4Var.n;
        this.o = jj4Var.o;
        this.p = jj4Var.p;
        this.q = jj4Var.q;
        this.r = jj4Var.r;
        this.s = jj4Var.s;
        this.t = jj4Var.t;
        this.u = jj4Var.u;
        this.v = jj4Var.v;
        this.w = jj4Var.w;
        this.x = jj4Var.x;
        this.y = jj4Var.y;
        this.z = jj4Var.z;
        this.B = new HashSet(jj4Var.B);
        this.A = new HashMap(jj4Var.A);
    }

    public ij4 h() {
        this.v = -3;
        return this;
    }

    public ij4 i(int i) {
        this.a = Integer.MAX_VALUE;
        this.b = i;
        return this;
    }

    public ij4 j(fj4 fj4Var) {
        aj4 aj4Var = fj4Var.a;
        d(aj4Var.c);
        this.A.put(aj4Var, fj4Var);
        return this;
    }

    public void k(String str) {
        if (str == null) {
            l(new String[0]);
        } else {
            l(str);
        }
    }

    public ij4 l(String... strArr) {
        this.t = g(strArr);
        return this;
    }

    public ij4 m(int i, boolean z) {
        if (z) {
            this.B.add(Integer.valueOf(i));
            return this;
        }
        this.B.remove(Integer.valueOf(i));
        return this;
    }

    public ij4 n(int i, int i2, boolean z) {
        this.i = i;
        this.j = i2;
        this.k = z;
        return this;
    }
}
