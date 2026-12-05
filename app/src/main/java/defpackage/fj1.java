package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fj1 extends ii0 {
    public float q0 = -1.0f;
    public int r0 = -1;
    public int s0 = -1;
    public oh0 t0 = this.J;
    public int u0 = 0;
    public boolean v0;

    public fj1() {
        this.R.clear();
        this.R.add(this.t0);
        int length = this.Q.length;
        for (int i = 0; i < length; i++) {
            this.Q[i] = this.t0;
        }
    }

    @Override // defpackage.ii0
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.ii0
    public final boolean B() {
        return this.v0;
    }

    @Override // defpackage.ii0
    public final void Q(p32 p32Var, boolean z) {
        if (this.T == null) {
            return;
        }
        oh0 oh0Var = this.t0;
        p32Var.getClass();
        int iN = p32.n(oh0Var);
        if (this.u0 == 1) {
            this.Y = iN;
            this.Z = 0;
            L(this.T.k());
            O(0);
            return;
        }
        this.Y = 0;
        this.Z = iN;
        O(this.T.q());
        L(0);
    }

    public final void R(int i) {
        this.t0.l(i);
        this.v0 = true;
    }

    public final void S(int i) {
        if (this.u0 == i) {
            return;
        }
        this.u0 = i;
        ArrayList arrayList = this.R;
        arrayList.clear();
        if (this.u0 == 1) {
            this.t0 = this.I;
        } else {
            this.t0 = this.J;
        }
        arrayList.add(this.t0);
        oh0[] oh0VarArr = this.Q;
        int length = oh0VarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            oh0VarArr[i2] = this.t0;
        }
    }

    @Override // defpackage.ii0
    public final void b(p32 p32Var, boolean z) {
        ji0 ji0Var = (ji0) this.T;
        if (ji0Var == null) {
            return;
        }
        Object objI = ji0Var.i(2);
        Object objI2 = ji0Var.i(4);
        ii0 ii0Var = this.T;
        boolean z2 = ii0Var != null && ii0Var.p0[0] == 2;
        if (this.u0 == 0) {
            objI = ji0Var.i(3);
            objI2 = ji0Var.i(5);
            ii0 ii0Var2 = this.T;
            z2 = ii0Var2 != null && ii0Var2.p0[1] == 2;
        }
        if (this.v0) {
            oh0 oh0Var = this.t0;
            if (oh0Var.c) {
                ox3 ox3VarK = p32Var.k(oh0Var);
                p32Var.d(ox3VarK, this.t0.d());
                if (this.r0 != -1) {
                    if (z2) {
                        p32Var.f(p32Var.k(objI2), ox3VarK, 0, 5);
                    }
                } else if (this.s0 != -1 && z2) {
                    ox3 ox3VarK2 = p32Var.k(objI2);
                    p32Var.f(ox3VarK, p32Var.k(objI), 0, 5);
                    p32Var.f(ox3VarK2, ox3VarK, 0, 5);
                }
                this.v0 = false;
                return;
            }
        }
        if (this.r0 != -1) {
            ox3 ox3VarK3 = p32Var.k(this.t0);
            p32Var.e(ox3VarK3, p32Var.k(objI), this.r0, 8);
            if (z2) {
                p32Var.f(p32Var.k(objI2), ox3VarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.s0 != -1) {
            ox3 ox3VarK4 = p32Var.k(this.t0);
            ox3 ox3VarK5 = p32Var.k(objI2);
            p32Var.e(ox3VarK4, ox3VarK5, -this.s0, 8);
            if (z2) {
                p32Var.f(ox3VarK4, p32Var.k(objI), 0, 5);
                p32Var.f(ox3VarK5, ox3VarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.q0 != -1.0f) {
            ox3 ox3VarK6 = p32Var.k(this.t0);
            ox3 ox3VarK7 = p32Var.k(objI2);
            float f = this.q0;
            ug ugVarL = p32Var.l();
            ugVarL.d.g(ox3VarK6, -1.0f);
            ugVarL.d.g(ox3VarK7, f);
            p32Var.c(ugVarL);
        }
    }

    @Override // defpackage.ii0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ii0
    public final oh0 i(int i) {
        int iB = t00.B(i);
        if (iB != 1) {
            if (iB != 2) {
                if (iB != 3) {
                    if (iB != 4) {
                        return null;
                    }
                }
            }
            if (this.u0 == 0) {
                return this.t0;
            }
            return null;
        }
        if (this.u0 == 1) {
            return this.t0;
        }
        return null;
    }
}
