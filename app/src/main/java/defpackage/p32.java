package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p32 {
    public static boolean q = false;
    public final ta3 d;
    public final ah2 m;
    public ug p;
    public int a = 1000;
    public boolean b = false;
    public int c = 0;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];
    public int j = 1;
    public int k = 0;
    public int l = 32;
    public ox3[] n = new ox3[1000];
    public int o = 0;
    public ug[] g = new ug[32];

    public p32() {
        s();
        ah2 ah2Var = new ah2();
        ah2Var.R = new m83();
        ah2Var.S = new m83();
        ah2Var.T = new ox3[32];
        this.m = ah2Var;
        ta3 ta3Var = new ta3(ah2Var);
        ta3Var.f = new ox3[128];
        ta3Var.g = new ox3[128];
        ta3Var.h = 0;
        ta3Var.i = new rt0(ta3Var);
        this.d = ta3Var;
        this.p = new ug(ah2Var);
    }

    public static int n(Object obj) {
        ox3 ox3Var = ((oh0) obj).i;
        if (ox3Var != null) {
            return (int) (ox3Var.V + 0.5f);
        }
        return 0;
    }

    public final ox3 a(int i) {
        m83 m83Var = (m83) this.m.S;
        int i2 = m83Var.S;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = m83Var.R;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            m83Var.S = i3;
            obj = obj2;
        }
        ox3 ox3Var = (ox3) obj;
        if (ox3Var == null) {
            ox3Var = new ox3(i);
            ox3Var.c0 = i;
        } else {
            ox3Var.c();
            ox3Var.c0 = i;
        }
        int i4 = this.o;
        int i5 = this.a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.a = i6;
            this.n = (ox3[]) Arrays.copyOf(this.n, i6);
        }
        ox3[] ox3VarArr = this.n;
        int i7 = this.o;
        this.o = i7 + 1;
        ox3VarArr[i7] = ox3Var;
        return ox3Var;
    }

    public final void b(ox3 ox3Var, ox3 ox3Var2, int i, float f, ox3 ox3Var3, ox3 ox3Var4, int i2, int i3) {
        ug ugVarL = l();
        if (ox3Var2 == ox3Var3) {
            ugVarL.d.g(ox3Var, 1.0f);
            ugVarL.d.g(ox3Var4, 1.0f);
            ugVarL.d.g(ox3Var2, -2.0f);
        } else if (f == 0.5f) {
            ugVarL.d.g(ox3Var, 1.0f);
            ugVarL.d.g(ox3Var2, -1.0f);
            ugVarL.d.g(ox3Var3, -1.0f);
            ugVarL.d.g(ox3Var4, 1.0f);
            if (i > 0 || i2 > 0) {
                ugVarL.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            ugVarL.d.g(ox3Var, -1.0f);
            ugVarL.d.g(ox3Var2, 1.0f);
            ugVarL.b = i;
        } else if (f >= 1.0f) {
            ugVarL.d.g(ox3Var4, -1.0f);
            ugVarL.d.g(ox3Var3, 1.0f);
            ugVarL.b = -i2;
        } else {
            float f2 = 1.0f - f;
            ugVarL.d.g(ox3Var, f2 * 1.0f);
            ugVarL.d.g(ox3Var2, f2 * (-1.0f));
            ugVarL.d.g(ox3Var3, (-1.0f) * f);
            ugVarL.d.g(ox3Var4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                ugVarL.b = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 8) {
            ugVarL.a(this, i3);
        }
        c(ugVarL);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f8  */
    public final void c(ug ugVar) {
        boolean z;
        boolean z2;
        ox3 ox3VarF;
        if (this.k + 1 >= this.l || this.j + 1 >= this.f) {
            o();
        }
        if (ugVar.e) {
            z = false;
        } else {
            ArrayList arrayList = ugVar.c;
            if (this.g.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int iD = ugVar.d.d();
                    for (int i = 0; i < iD; i++) {
                        ox3 ox3VarE = ugVar.d.e(i);
                        if (ox3VarE.T != -1 || ox3VarE.W) {
                            arrayList.add(ox3VarE);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            ox3 ox3Var = (ox3) arrayList.get(i2);
                            if (ox3Var.W) {
                                ugVar.h(this, ox3Var, true);
                            } else {
                                ugVar.i(this, this.g[ox3Var.T], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (ugVar.a != null && ugVar.d.d() == 0) {
                    ugVar.e = true;
                    this.b = true;
                }
            }
            if (ugVar.e()) {
                return;
            }
            float f = ugVar.b;
            float f2 = 0.0f;
            if (f < 0.0f) {
                ugVar.b = f * (-1.0f);
                lg lgVar = ugVar.d;
                int i3 = lgVar.h;
                for (int i4 = 0; i3 != -1 && i4 < lgVar.a; i4++) {
                    float[] fArr = lgVar.g;
                    fArr[i3] = fArr[i3] * (-1.0f);
                    i3 = lgVar.f[i3];
                }
            }
            int iD2 = ugVar.d.d();
            float f3 = 0.0f;
            float f4 = 0.0f;
            ox3 ox3Var2 = null;
            ox3 ox3Var3 = null;
            int i5 = 0;
            boolean z4 = false;
            boolean z5 = false;
            while (i5 < iD2) {
                float f5 = ugVar.d.f(i5);
                ox3 ox3VarE2 = ugVar.d.e(i5);
                float f6 = f2;
                if (ox3VarE2.c0 == 1) {
                    if (ox3Var2 == null) {
                        if (ox3VarE2.b0 <= 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ox3Var2 = ox3VarE2;
                        f3 = f5;
                    } else {
                        if (f3 > f5) {
                            if (ox3VarE2.b0 > 1) {
                                z4 = false;
                            }
                            ox3Var2 = ox3VarE2;
                            f3 = f5;
                        } else if (z4 || ox3VarE2.b0 > 1) {
                        }
                        z4 = true;
                        ox3Var2 = ox3VarE2;
                        f3 = f5;
                    }
                } else if (ox3Var2 == null && f5 < f6) {
                    if (ox3Var3 == null) {
                        if (ox3VarE2.b0 <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ox3Var3 = ox3VarE2;
                        f4 = f5;
                    } else {
                        if (f4 > f5) {
                            if (ox3VarE2.b0 > 1) {
                                z5 = false;
                            }
                            ox3Var3 = ox3VarE2;
                            f4 = f5;
                        } else if (z5 || ox3VarE2.b0 > 1) {
                        }
                        z5 = true;
                        ox3Var3 = ox3VarE2;
                        f4 = f5;
                    }
                }
                i5++;
                f2 = f6;
            }
            float f7 = f2;
            if (ox3Var2 == null) {
                ox3Var2 = ox3Var3;
            }
            if (ox3Var2 == null) {
                z2 = true;
            } else {
                ugVar.g(ox3Var2);
                z2 = false;
            }
            if (ugVar.d.d() == 0) {
                ugVar.e = true;
            }
            if (z2) {
                if (this.j + 1 >= this.f) {
                    o();
                }
                ox3 ox3VarA = a(3);
                int i6 = this.c + 1;
                this.c = i6;
                this.j++;
                ox3VarA.S = i6;
                ah2 ah2Var = this.m;
                ((ox3[]) ah2Var.T)[i6] = ox3VarA;
                ugVar.a = ox3VarA;
                int i7 = this.k;
                h(ugVar);
                if (this.k == i7 + 1) {
                    ug ugVar2 = this.p;
                    ugVar2.a = null;
                    ugVar2.d.b();
                    for (int i8 = 0; i8 < ugVar.d.d(); i8++) {
                        ugVar2.d.a(ugVar.d.e(i8), ugVar.d.f(i8), true);
                    }
                    r(this.p);
                    if (ox3VarA.T == -1) {
                        if (ugVar.a == ox3VarA && (ox3VarF = ugVar.f(null, ox3VarA)) != null) {
                            ugVar.g(ox3VarF);
                        }
                        if (!ugVar.e) {
                            ugVar.a.e(this, ugVar);
                        }
                        ((m83) ah2Var.R).b(ugVar);
                        this.k--;
                    }
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            ox3 ox3Var4 = ugVar.a;
            if (ox3Var4 == null) {
                return;
            }
            if (ox3Var4.c0 != 1 && ugVar.b < f7) {
                return;
            }
        }
        if (z) {
            return;
        }
        h(ugVar);
    }

    public final void d(ox3 ox3Var, int i) {
        int i2 = ox3Var.T;
        if (i2 == -1) {
            ox3Var.d(this, i);
            for (int i3 = 0; i3 < this.c + 1; i3++) {
                ox3 ox3Var2 = ((ox3[]) this.m.T)[i3];
            }
            return;
        }
        if (i2 == -1) {
            ug ugVarL = l();
            ugVarL.a = ox3Var;
            float f = i;
            ox3Var.V = f;
            ugVarL.b = f;
            ugVarL.e = true;
            c(ugVarL);
            return;
        }
        ug ugVar = this.g[i2];
        if (ugVar.e) {
            ugVar.b = i;
            return;
        }
        if (ugVar.d.d() == 0) {
            ugVar.e = true;
            ugVar.b = i;
            return;
        }
        ug ugVarL2 = l();
        if (i < 0) {
            ugVarL2.b = i * (-1);
            ugVarL2.d.g(ox3Var, 1.0f);
        } else {
            ugVarL2.b = i;
            ugVarL2.d.g(ox3Var, -1.0f);
        }
        c(ugVarL2);
    }

    public final void e(ox3 ox3Var, ox3 ox3Var2, int i, int i2) {
        if (i2 == 8 && ox3Var2.W && ox3Var.T == -1) {
            ox3Var.d(this, ox3Var2.V + i);
            return;
        }
        ug ugVarL = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            ugVarL.b = i;
        }
        if (z) {
            ugVarL.d.g(ox3Var, 1.0f);
            ugVarL.d.g(ox3Var2, -1.0f);
        } else {
            ugVarL.d.g(ox3Var, -1.0f);
            ugVarL.d.g(ox3Var2, 1.0f);
        }
        if (i2 != 8) {
            ugVarL.a(this, i2);
        }
        c(ugVarL);
    }

    public final void f(ox3 ox3Var, ox3 ox3Var2, int i, int i2) {
        ug ugVarL = l();
        ox3 ox3VarM = m();
        ox3VarM.U = 0;
        ugVarL.b(ox3Var, ox3Var2, ox3VarM, i);
        if (i2 != 8) {
            ugVarL.d.g(j(i2), (int) (ugVarL.d.c(ox3VarM) * (-1.0f)));
        }
        c(ugVarL);
    }

    public final void g(ox3 ox3Var, ox3 ox3Var2, int i, int i2) {
        ug ugVarL = l();
        ox3 ox3VarM = m();
        ox3VarM.U = 0;
        ugVarL.c(ox3Var, ox3Var2, ox3VarM, i);
        if (i2 != 8) {
            ugVarL.d.g(j(i2), (int) (ugVarL.d.c(ox3VarM) * (-1.0f)));
        }
        c(ugVarL);
    }

    public final void h(ug ugVar) {
        int i;
        if (ugVar.e) {
            ugVar.a.d(this, ugVar.b);
        } else {
            ug[] ugVarArr = this.g;
            int i2 = this.k;
            ugVarArr[i2] = ugVar;
            ox3 ox3Var = ugVar.a;
            ox3Var.T = i2;
            this.k = i2 + 1;
            ox3Var.e(this, ugVar);
        }
        if (this.b) {
            int i3 = 0;
            while (i3 < this.k) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                ug ugVar2 = this.g[i3];
                if (ugVar2 != null && ugVar2.e) {
                    ugVar2.a.d(this, ugVar2.b);
                    ((m83) this.m.R).b(ugVar2);
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.k;
                        if (i4 >= i) {
                            break;
                        }
                        ug[] ugVarArr2 = this.g;
                        int i6 = i4 - 1;
                        ug ugVar3 = ugVarArr2[i4];
                        ugVarArr2[i6] = ugVar3;
                        ox3 ox3Var2 = ugVar3.a;
                        if (ox3Var2.T == i4) {
                            ox3Var2.T = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.k; i++) {
            ug ugVar = this.g[i];
            ugVar.a.V = ugVar.b;
        }
    }

    public final ox3 j(int i) {
        if (this.j + 1 >= this.f) {
            o();
        }
        ox3 ox3VarA = a(4);
        float[] fArr = ox3VarA.Y;
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        ox3VarA.S = i2;
        ox3VarA.U = i;
        ((ox3[]) this.m.T)[i2] = ox3VarA;
        ta3 ta3Var = this.d;
        ta3Var.i.S = ox3VarA;
        Arrays.fill(fArr, 0.0f);
        fArr[ox3VarA.U] = 1.0f;
        ta3Var.j(ox3VarA);
        return ox3VarA;
    }

    public final ox3 k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f) {
            o();
        }
        if (!(obj instanceof oh0)) {
            return null;
        }
        oh0 oh0Var = (oh0) obj;
        ox3 ox3Var = oh0Var.i;
        if (ox3Var == null) {
            oh0Var.k();
            ox3Var = oh0Var.i;
        }
        int i = ox3Var.S;
        ah2 ah2Var = this.m;
        if (i != -1 && i <= this.c && ((ox3[]) ah2Var.T)[i] != null) {
            return ox3Var;
        }
        if (i != -1) {
            ox3Var.c();
        }
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        ox3Var.S = i2;
        ox3Var.c0 = 1;
        ((ox3[]) ah2Var.T)[i2] = ox3Var;
        return ox3Var;
    }

    public final ug l() {
        Object obj;
        ah2 ah2Var = this.m;
        m83 m83Var = (m83) ah2Var.R;
        int i = m83Var.S;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = m83Var.R;
            obj = objArr[i2];
            objArr[i2] = null;
            m83Var.S = i2;
        } else {
            obj = null;
        }
        ug ugVar = (ug) obj;
        if (ugVar == null) {
            return new ug(ah2Var);
        }
        ugVar.a = null;
        ugVar.d.b();
        ugVar.b = 0.0f;
        ugVar.e = false;
        return ugVar;
    }

    public final ox3 m() {
        if (this.j + 1 >= this.f) {
            o();
        }
        ox3 ox3VarA = a(3);
        int i = this.c + 1;
        this.c = i;
        this.j++;
        ox3VarA.S = i;
        ((ox3[]) this.m.T)[i] = ox3VarA;
        return ox3VarA;
    }

    public final void o() {
        int i = this.e * 2;
        this.e = i;
        this.g = (ug[]) Arrays.copyOf(this.g, i);
        ah2 ah2Var = this.m;
        ah2Var.T = (ox3[]) Arrays.copyOf((ox3[]) ah2Var.T, this.e);
        int i2 = this.e;
        this.i = new boolean[i2];
        this.f = i2;
        this.l = i2;
    }

    public final void p() {
        ta3 ta3Var = this.d;
        if (ta3Var.e()) {
            i();
            return;
        }
        if (!this.h) {
            q(ta3Var);
            return;
        }
        for (int i = 0; i < this.k; i++) {
            if (!this.g[i].e) {
                q(ta3Var);
                return;
            }
        }
        i();
    }

    public final void q(ta3 ta3Var) {
        for (int i = 0; i < this.k; i++) {
            ug ugVar = this.g[i];
            int i2 = 1;
            if (ugVar.a.c0 != 1) {
                float f = 0.0f;
                if (ugVar.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.k) {
                            ug ugVar2 = this.g[i6];
                            if (ugVar2.a.c0 != i2 && !ugVar2.e && ugVar2.b < f) {
                                int iD = ugVar2.d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    ox3 ox3VarE = ugVar2.d.e(i8);
                                    float fC = ugVar2.d.c(ox3VarE);
                                    if (fC > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = ox3VarE.X[i9] / fC;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = ox3VarE.S;
                                                i4 = i6;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            ug ugVar3 = this.g[i4];
                            ugVar3.a.T = -1;
                            ugVar3.g(((ox3[]) this.m.T)[i5]);
                            ox3 ox3Var = ugVar3.a;
                            ox3Var.T = i4;
                            ox3Var.e(this, ugVar3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.j / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                    break;
                }
            }
        }
        r(ta3Var);
        i();
    }

    public final void r(ug ugVar) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.j; i2++) {
            this.i[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            int i4 = 1;
            i3++;
            if (i3 >= this.j * 2) {
                return;
            }
            ox3 ox3Var = ugVar.a;
            if (ox3Var != null) {
                this.i[ox3Var.S] = true;
            }
            ox3 ox3VarD = ugVar.d(this.i);
            if (ox3VarD != null) {
                boolean[] zArr = this.i;
                int i5 = ox3VarD.S;
                if (zArr[i5]) {
                    return;
                } else {
                    zArr[i5] = true;
                }
            }
            if (ox3VarD != null) {
                float f = Float.MAX_VALUE;
                int i6 = i;
                int i7 = -1;
                while (i6 < this.k) {
                    ug ugVar2 = this.g[i6];
                    if (ugVar2.a.c0 != i4 && !ugVar2.e) {
                        lg lgVar = ugVar2.d;
                        int i8 = lgVar.h;
                        if (i8 == -1) {
                            z = false;
                            break;
                        }
                        int i9 = 0;
                        while (true) {
                            if (i8 == -1 || i9 >= lgVar.a) {
                                z = false;
                                break;
                            } else if (lgVar.e[i8] == ox3VarD.S) {
                                z = true;
                                break;
                            } else {
                                i8 = lgVar.f[i8];
                                i9++;
                            }
                        }
                        if (z) {
                            float fC = ugVar2.d.c(ox3VarD);
                            if (fC < 0.0f) {
                                float f2 = (-ugVar2.b) / fC;
                                if (f2 < f) {
                                    f = f2;
                                    i7 = i6;
                                }
                            }
                        }
                    }
                    i6++;
                    i4 = 1;
                }
                if (i7 > -1) {
                    ug ugVar3 = this.g[i7];
                    ugVar3.a.T = -1;
                    ugVar3.g(ox3VarD);
                    ox3 ox3Var2 = ugVar3.a;
                    ox3Var2.T = i7;
                    ox3Var2.e(this, ugVar3);
                }
            } else {
                z2 = true;
            }
            i = 0;
        }
    }

    public final void s() {
        for (int i = 0; i < this.k; i++) {
            ug ugVar = this.g[i];
            if (ugVar != null) {
                ((m83) this.m.R).b(ugVar);
            }
            this.g[i] = null;
        }
    }

    public final void t() {
        ah2 ah2Var;
        int i = 0;
        while (true) {
            ah2Var = this.m;
            ox3[] ox3VarArr = (ox3[]) ah2Var.T;
            if (i >= ox3VarArr.length) {
                break;
            }
            ox3 ox3Var = ox3VarArr[i];
            if (ox3Var != null) {
                ox3Var.c();
            }
            i++;
        }
        m83 m83Var = (m83) ah2Var.S;
        ox3[] ox3VarArr2 = this.n;
        int length = this.o;
        m83Var.getClass();
        if (length > ox3VarArr2.length) {
            length = ox3VarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            ox3 ox3Var2 = ox3VarArr2[i2];
            int i3 = m83Var.S;
            Object[] objArr = m83Var.R;
            if (i3 < objArr.length) {
                objArr[i3] = ox3Var2;
                m83Var.S = i3 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((ox3[]) ah2Var.T, (Object) null);
        this.c = 0;
        ta3 ta3Var = this.d;
        ta3Var.h = 0;
        ta3Var.b = 0.0f;
        this.j = 1;
        for (int i4 = 0; i4 < this.k; i4++) {
            ug ugVar = this.g[i4];
        }
        s();
        this.k = 0;
        this.p = new ug(ah2Var);
    }
}
