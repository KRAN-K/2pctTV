package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ta3 extends ug {
    public ox3[] f;
    public ox3[] g;
    public int h;
    public rt0 i;

    @Override // defpackage.ug
    public final ox3 d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            ox3[] ox3VarArr = this.f;
            ox3 ox3Var = ox3VarArr[i2];
            if (!zArr[ox3Var.S]) {
                rt0 rt0Var = this.i;
                rt0Var.S = ox3Var;
                int i3 = 8;
                if (i != -1) {
                    ox3 ox3Var2 = ox3VarArr[i];
                    while (i3 >= 0) {
                        float f = ox3Var2.Y[i3];
                        float f2 = ((ox3) rt0Var.S).Y[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = ((ox3) rt0Var.S).Y[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.ug
    public final boolean e() {
        return this.h == 0;
    }

    @Override // defpackage.ug
    public final void i(p32 p32Var, ug ugVar, boolean z) {
        ox3 ox3Var = ugVar.a;
        if (ox3Var == null) {
            return;
        }
        float[] fArr = ox3Var.Y;
        lg lgVar = ugVar.d;
        int iD = lgVar.d();
        for (int i = 0; i < iD; i++) {
            ox3 ox3VarE = lgVar.e(i);
            float f = lgVar.f(i);
            rt0 rt0Var = this.i;
            rt0Var.S = ox3VarE;
            if (ox3VarE.R) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((ox3) rt0Var.S).Y;
                    float f2 = (fArr[i2] * f) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((ox3) rt0Var.S).Y[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((ta3) rt0Var.T).k((ox3) rt0Var.S);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((ox3) rt0Var.S).Y[i3] = f4;
                    } else {
                        ((ox3) rt0Var.S).Y[i3] = 0.0f;
                    }
                }
                j(ox3VarE);
            }
            this.b = (ugVar.b * f) + this.b;
        }
        k(ox3Var);
    }

    public final void j(ox3 ox3Var) {
        int i;
        int i2 = this.h + 1;
        ox3[] ox3VarArr = this.f;
        if (i2 > ox3VarArr.length) {
            ox3[] ox3VarArr2 = (ox3[]) Arrays.copyOf(ox3VarArr, ox3VarArr.length * 2);
            this.f = ox3VarArr2;
            this.g = (ox3[]) Arrays.copyOf(ox3VarArr2, ox3VarArr2.length * 2);
        }
        ox3[] ox3VarArr3 = this.f;
        int i3 = this.h;
        ox3VarArr3[i3] = ox3Var;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && ox3VarArr3[i3].S > ox3Var.S) {
            int i5 = 0;
            while (true) {
                i = this.h;
                if (i5 >= i) {
                    break;
                }
                this.g[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(this.g, 0, i, new p42(12));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        ox3Var.R = true;
        ox3Var.a(this);
    }

    public final void k(ox3 ox3Var) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == ox3Var) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        ox3Var.R = false;
                        return;
                    } else {
                        ox3[] ox3VarArr = this.f;
                        int i3 = i + 1;
                        ox3VarArr[i] = ox3VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.ug
    public final String toString() {
        rt0 rt0Var = this.i;
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            rt0Var.S = this.f[i];
            str = str + rt0Var + " ";
        }
        return str;
    }
}
