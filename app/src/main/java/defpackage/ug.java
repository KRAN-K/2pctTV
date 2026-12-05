package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ug {
    public final lg d;
    public ox3 a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public ug(ah2 ah2Var) {
        this.d = new lg(this, ah2Var);
    }

    public final void a(p32 p32Var, int i) {
        this.d.g(p32Var.j(i), 1.0f);
        this.d.g(p32Var.j(i), -1.0f);
    }

    public final void b(ox3 ox3Var, ox3 ox3Var2, ox3 ox3Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.g(ox3Var, 1.0f);
            this.d.g(ox3Var2, -1.0f);
            this.d.g(ox3Var3, -1.0f);
        } else {
            this.d.g(ox3Var, -1.0f);
            this.d.g(ox3Var2, 1.0f);
            this.d.g(ox3Var3, 1.0f);
        }
    }

    public final void c(ox3 ox3Var, ox3 ox3Var2, ox3 ox3Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.g(ox3Var, 1.0f);
            this.d.g(ox3Var2, -1.0f);
            this.d.g(ox3Var3, 1.0f);
        } else {
            this.d.g(ox3Var, -1.0f);
            this.d.g(ox3Var2, 1.0f);
            this.d.g(ox3Var3, -1.0f);
        }
    }

    public ox3 d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.d() == 0;
    }

    public final ox3 f(boolean[] zArr, ox3 ox3Var) {
        int i;
        int iD = this.d.d();
        ox3 ox3Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            float f2 = this.d.f(i2);
            if (f2 < 0.0f) {
                ox3 ox3VarE = this.d.e(i2);
                if ((zArr == null || !zArr[ox3VarE.S]) && ox3VarE != ox3Var && (((i = ox3VarE.c0) == 3 || i == 4) && f2 < f)) {
                    f = f2;
                    ox3Var2 = ox3VarE;
                }
            }
        }
        return ox3Var2;
    }

    public final void g(ox3 ox3Var) {
        ox3 ox3Var2 = this.a;
        if (ox3Var2 != null) {
            this.d.g(ox3Var2, -1.0f);
            this.a.T = -1;
            this.a = null;
        }
        float fH = this.d.h(ox3Var, true) * (-1.0f);
        this.a = ox3Var;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        lg lgVar = this.d;
        int i = lgVar.h;
        for (int i2 = 0; i != -1 && i2 < lgVar.a; i2++) {
            float[] fArr = lgVar.g;
            fArr[i] = fArr[i] / fH;
            i = lgVar.f[i];
        }
    }

    public final void h(p32 p32Var, ox3 ox3Var, boolean z) {
        if (ox3Var.W) {
            float fC = this.d.c(ox3Var);
            this.b = (ox3Var.V * fC) + this.b;
            this.d.h(ox3Var, z);
            if (z) {
                ox3Var.b(this);
            }
            if (this.d.d() == 0) {
                this.e = true;
                p32Var.b = true;
            }
        }
    }

    public void i(p32 p32Var, ug ugVar, boolean z) {
        lg lgVar = this.d;
        lgVar.getClass();
        float fC = lgVar.c(ugVar.a);
        lgVar.h(ugVar.a, z);
        lg lgVar2 = ugVar.d;
        int iD = lgVar2.d();
        for (int i = 0; i < iD; i++) {
            ox3 ox3VarE = lgVar2.e(i);
            lgVar.a(ox3VarE, lgVar2.c(ox3VarE) * fC, z);
        }
        this.b = (ugVar.b * fC) + this.b;
        if (z) {
            ugVar.a.b(this);
        }
        if (this.a == null || this.d.d() != 0) {
            return;
        }
        this.e = true;
        p32Var.b = true;
    }

    public String toString() {
        boolean z;
        String strP = t00.p(this.a == null ? "0" : "" + this.a, " = ");
        if (this.b != 0.0f) {
            strP = strP + this.b;
            z = true;
        } else {
            z = false;
        }
        int iD = this.d.d();
        for (int i = 0; i < iD; i++) {
            ox3 ox3VarE = this.d.e(i);
            if (ox3VarE != null) {
                float f = this.d.f(i);
                if (f != 0.0f) {
                    String string = ox3VarE.toString();
                    if (z) {
                        if (f > 0.0f) {
                            strP = t00.p(strP, " + ");
                        } else {
                            strP = t00.p(strP, " - ");
                            f *= -1.0f;
                        }
                    } else if (f < 0.0f) {
                        strP = t00.p(strP, "- ");
                        f *= -1.0f;
                    }
                    strP = f == 1.0f ? t00.p(strP, string) : strP + f + " " + string;
                    z = true;
                }
            }
        }
        return !z ? t00.p(strP, "0.0") : strP;
    }
}
