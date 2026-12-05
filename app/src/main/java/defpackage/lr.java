package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lr extends xk1 {
    public int s0;
    public boolean t0;
    public int u0;
    public boolean v0;

    @Override // defpackage.ii0
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.ii0
    public final boolean B() {
        return this.v0;
    }

    public final boolean T() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.r0;
            if (i4 >= i) {
                break;
            }
            ii0 ii0Var = this.q0[i4];
            if ((this.t0 || ii0Var.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && !ii0Var.A()) || (((i3 = this.s0) == 2 || i3 == 3) && !ii0Var.B()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.r0; i5++) {
            ii0 ii0Var2 = this.q0[i5];
            if (this.t0 || ii0Var2.c()) {
                if (!z2) {
                    int i6 = this.s0;
                    if (i6 == 0) {
                        iMax = ii0Var2.i(2).d();
                    } else if (i6 == 1) {
                        iMax = ii0Var2.i(4).d();
                    } else if (i6 == 2) {
                        iMax = ii0Var2.i(3).d();
                    } else if (i6 == 3) {
                        iMax = ii0Var2.i(5).d();
                    }
                    z2 = true;
                }
                int i7 = this.s0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, ii0Var2.i(2).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, ii0Var2.i(4).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, ii0Var2.i(3).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, ii0Var2.i(5).d());
                }
            }
        }
        int i8 = iMax + this.u0;
        int i9 = this.s0;
        if (i9 == 0 || i9 == 1) {
            J(i8, i8);
        } else {
            K(i8, i8);
        }
        this.v0 = true;
        return true;
    }

    public final int U() {
        int i = this.s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.ii0
    public final void b(p32 p32Var, boolean z) {
        boolean z2;
        int i;
        int i2;
        oh0[] oh0VarArr = this.Q;
        oh0 oh0Var = this.I;
        oh0VarArr[0] = oh0Var;
        int i3 = 2;
        oh0 oh0Var2 = this.J;
        oh0VarArr[2] = oh0Var2;
        oh0 oh0Var3 = this.K;
        oh0VarArr[1] = oh0Var3;
        oh0 oh0Var4 = this.L;
        oh0VarArr[3] = oh0Var4;
        for (oh0 oh0Var5 : oh0VarArr) {
            oh0Var5.i = p32Var.k(oh0Var5);
        }
        int i4 = this.s0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        oh0 oh0Var6 = oh0VarArr[i4];
        if (!this.v0) {
            T();
        }
        if (this.v0) {
            this.v0 = false;
            int i5 = this.s0;
            if (i5 == 0 || i5 == 1) {
                p32Var.d(oh0Var.i, this.Y);
                p32Var.d(oh0Var3.i, this.Y);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    p32Var.d(oh0Var2.i, this.Z);
                    p32Var.d(oh0Var4.i, this.Z);
                    return;
                }
                return;
            }
        }
        int i6 = 0;
        while (true) {
            if (i6 >= this.r0) {
                z2 = false;
                break;
            }
            ii0 ii0Var = this.q0[i6];
            if ((this.t0 || ii0Var.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && ii0Var.p0[0] == 3 && ii0Var.I.f != null && ii0Var.K.f != null) || ((i2 == 2 || i2 == 3) && ii0Var.p0[1] == 3 && ii0Var.J.f != null && ii0Var.L.f != null))) {
                z2 = true;
                break;
            }
            i6++;
        }
        boolean z3 = oh0Var.g() || oh0Var3.g();
        boolean z4 = oh0Var2.g() || oh0Var4.g();
        int i7 = !(!z2 && (((i = this.s0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.r0) {
            ii0 ii0Var2 = this.q0[i8];
            if (this.t0 || ii0Var2.c()) {
                ox3 ox3VarK = p32Var.k(ii0Var2.Q[this.s0]);
                oh0[] oh0VarArr2 = ii0Var2.Q;
                int i9 = this.s0;
                oh0 oh0Var7 = oh0VarArr2[i9];
                oh0Var7.i = ox3VarK;
                oh0 oh0Var8 = oh0Var7.f;
                int i10 = (oh0Var8 == null || oh0Var8.d != this) ? 0 : oh0Var7.g;
                if (i9 == 0 || i9 == i3) {
                    ox3 ox3Var = oh0Var6.i;
                    int i11 = this.u0 - i10;
                    ug ugVarL = p32Var.l();
                    ox3 ox3VarM = p32Var.m();
                    ox3VarM.U = 0;
                    ugVarL.c(ox3Var, ox3VarK, ox3VarM, i11);
                    p32Var.c(ugVarL);
                } else {
                    ox3 ox3Var2 = oh0Var6.i;
                    int i12 = this.u0 + i10;
                    ug ugVarL2 = p32Var.l();
                    ox3 ox3VarM2 = p32Var.m();
                    ox3VarM2.U = 0;
                    ugVarL2.b(ox3Var2, ox3VarK, ox3VarM2, i12);
                    p32Var.c(ugVarL2);
                }
                p32Var.e(oh0Var6.i, ox3VarK, this.u0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.s0;
        if (i13 == 0) {
            p32Var.e(oh0Var3.i, oh0Var.i, 0, 8);
            p32Var.e(oh0Var.i, this.T.K.i, 0, 4);
            p32Var.e(oh0Var.i, this.T.I.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            p32Var.e(oh0Var.i, oh0Var3.i, 0, 8);
            p32Var.e(oh0Var.i, this.T.I.i, 0, 4);
            p32Var.e(oh0Var.i, this.T.K.i, 0, 0);
        } else if (i13 == 2) {
            p32Var.e(oh0Var4.i, oh0Var2.i, 0, 8);
            p32Var.e(oh0Var2.i, this.T.L.i, 0, 4);
            p32Var.e(oh0Var2.i, this.T.J.i, 0, 0);
        } else if (i13 == 3) {
            p32Var.e(oh0Var2.i, oh0Var4.i, 0, 8);
            p32Var.e(oh0Var2.i, this.T.J.i, 0, 4);
            p32Var.e(oh0Var2.i, this.T.L.i, 0, 0);
        }
    }

    @Override // defpackage.ii0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.ii0
    public final String toString() {
        String strI = sc0.i(new StringBuilder("[Barrier] "), this.h0, " {");
        for (int i = 0; i < this.r0; i++) {
            ii0 ii0Var = this.q0[i];
            if (i > 0) {
                strI = t00.p(strI, ", ");
            }
            strI = strI + ii0Var.h0;
        }
        return t00.p(strI, "}");
    }
}
