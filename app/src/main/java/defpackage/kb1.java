package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kb1 extends xk1 {
    public int A0;
    public ht B0;
    public yc3 C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public float O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public ArrayList W0;
    public ii0[] X0;
    public ii0[] Y0;
    public int[] Z0;
    public ii0[] a1;
    public int b1;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public boolean y0;
    public int z0;

    @Override // defpackage.xk1
    public final void S() {
        for (int i = 0; i < this.r0; i++) {
            ii0 ii0Var = this.q0[i];
            if (ii0Var != null) {
                ii0Var.F = true;
            }
        }
    }

    public final int T(ii0 ii0Var, int i) {
        ii0 ii0Var2;
        if (ii0Var != null) {
            int[] iArr = ii0Var.p0;
            if (iArr[1] == 3) {
                int i2 = ii0Var.s;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (ii0Var.z * i);
                        if (i3 != ii0Var.k()) {
                            ii0Var.g = true;
                            V(iArr[0], ii0Var.q(), 1, i3, ii0Var);
                        }
                        return i3;
                    }
                    ii0Var2 = ii0Var;
                    if (i2 == 1) {
                        return ii0Var2.k();
                    }
                    if (i2 == 3) {
                        return (int) ((ii0Var2.q() * ii0Var2.W) + 0.5f);
                    }
                }
            } else {
                ii0Var2 = ii0Var;
            }
            return ii0Var2.k();
        }
        return 0;
    }

    public final int U(ii0 ii0Var, int i) {
        ii0 ii0Var2;
        if (ii0Var != null) {
            int[] iArr = ii0Var.p0;
            if (iArr[0] == 3) {
                int i2 = ii0Var.r;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (ii0Var.w * i);
                        if (i3 != ii0Var.q()) {
                            ii0Var.g = true;
                            V(1, i3, iArr[1], ii0Var.k(), ii0Var);
                        }
                        return i3;
                    }
                    ii0Var2 = ii0Var;
                    if (i2 == 1) {
                        return ii0Var2.q();
                    }
                    if (i2 == 3) {
                        return (int) ((ii0Var2.k() * ii0Var2.W) + 0.5f);
                    }
                }
            } else {
                ii0Var2 = ii0Var;
            }
            return ii0Var2.q();
        }
        return 0;
    }

    public final void V(int i, int i2, int i3, int i4, ii0 ii0Var) {
        yc3 yc3Var;
        ii0 ii0Var2;
        ht htVar = this.B0;
        while (true) {
            yc3Var = this.C0;
            if (yc3Var != null || (ii0Var2 = this.T) == null) {
                break;
            } else {
                this.C0 = ((ji0) ii0Var2).u0;
            }
        }
        htVar.a = i;
        htVar.b = i3;
        htVar.c = i2;
        htVar.d = i4;
        yc3Var.d(ii0Var, htVar);
        ii0Var.O(htVar.e);
        ii0Var.L(htVar.f);
        ii0Var.E = htVar.h;
        ii0Var.I(htVar.g);
    }

    @Override // defpackage.ii0
    public final void b(p32 p32Var, boolean z) {
        ii0 ii0Var;
        float f;
        int i;
        ArrayList arrayList = this.W0;
        super.b(p32Var, z);
        ii0 ii0Var2 = this.T;
        boolean z2 = ii0Var2 != null && ((ji0) ii0Var2).v0;
        int i2 = this.T0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((ib1) arrayList.get(i3)).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((ib1) arrayList.get(i4)).b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.Z0 != null && this.Y0 != null && this.X0 != null) {
                for (int i5 = 0; i5 < this.b1; i5++) {
                    this.a1[i5].D();
                }
                int[] iArr = this.Z0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.J0;
                ii0 ii0Var3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.J0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    ii0 ii0Var4 = this.Y0[i];
                    if (ii0Var4 != null) {
                        oh0 oh0Var = ii0Var4.I;
                        if (ii0Var4.g0 != 8) {
                            if (i8 == 0) {
                                ii0Var4.f(oh0Var, this.I, this.w0);
                                ii0Var4.i0 = this.D0;
                                ii0Var4.d0 = f;
                            }
                            if (i8 == i6 - 1) {
                                ii0Var4.f(ii0Var4.K, this.K, this.x0);
                            }
                            if (i8 > 0 && ii0Var3 != null) {
                                oh0 oh0Var2 = ii0Var3.K;
                                ii0Var4.f(oh0Var, oh0Var2, this.P0);
                                ii0Var3.f(oh0Var2, oh0Var, 0);
                            }
                            ii0Var3 = ii0Var4;
                        }
                    }
                    i8++;
                    f2 = f;
                }
                for (int i9 = 0; i9 < i7; i9++) {
                    ii0 ii0Var5 = this.X0[i9];
                    if (ii0Var5 != null) {
                        oh0 oh0Var3 = ii0Var5.J;
                        if (ii0Var5.g0 != 8) {
                            if (i9 == 0) {
                                ii0Var5.f(oh0Var3, this.J, this.s0);
                                ii0Var5.j0 = this.E0;
                                ii0Var5.e0 = this.K0;
                            }
                            if (i9 == i7 - 1) {
                                ii0Var5.f(ii0Var5.L, this.L, this.t0);
                            }
                            if (i9 > 0 && ii0Var3 != null) {
                                oh0 oh0Var4 = ii0Var3.L;
                                ii0Var5.f(oh0Var3, oh0Var4, this.Q0);
                                ii0Var3.f(oh0Var4, oh0Var3, 0);
                            }
                            ii0Var3 = ii0Var5;
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (int i11 = 0; i11 < i7; i11++) {
                        int i12 = (i11 * i6) + i10;
                        if (this.V0 == 1) {
                            i12 = (i10 * i7) + i11;
                        }
                        ii0[] ii0VarArr = this.a1;
                        if (i12 < ii0VarArr.length && (ii0Var = ii0VarArr[i12]) != null && ii0Var.g0 != 8) {
                            ii0 ii0Var6 = this.Y0[i10];
                            ii0 ii0Var7 = this.X0[i11];
                            if (ii0Var != ii0Var6) {
                                ii0Var.f(ii0Var.I, ii0Var6.I, 0);
                                ii0Var.f(ii0Var.K, ii0Var6.K, 0);
                            }
                            if (ii0Var != ii0Var7) {
                                ii0Var.f(ii0Var.J, ii0Var7.J, 0);
                                ii0Var.f(ii0Var.L, ii0Var7.L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((ib1) arrayList.get(0)).b(0, z2, true);
        }
        this.y0 = false;
    }
}
