package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ib1 {
    public int a;
    public oh0 d;
    public oh0 e;
    public oh0 f;
    public oh0 g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ kb1 r;
    public ii0 b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public ib1(kb1 kb1Var, int i, oh0 oh0Var, oh0 oh0Var2, oh0 oh0Var3, oh0 oh0Var4, int i2) {
        this.r = kb1Var;
        this.a = i;
        this.d = oh0Var;
        this.e = oh0Var2;
        this.f = oh0Var3;
        this.g = oh0Var4;
        this.h = kb1Var.w0;
        this.i = kb1Var.s0;
        this.j = kb1Var.x0;
        this.k = kb1Var.t0;
        this.q = i2;
    }

    public final void a(ii0 ii0Var) {
        int i = this.a;
        kb1 kb1Var = this.r;
        if (i == 0) {
            int iU = kb1Var.U(ii0Var, this.q);
            if (ii0Var.p0[0] == 3) {
                this.p++;
                iU = 0;
            }
            this.l = iU + (ii0Var.g0 != 8 ? kb1Var.P0 : 0) + this.l;
            int iT = kb1Var.T(ii0Var, this.q);
            if (this.b == null || this.c < iT) {
                this.b = ii0Var;
                this.c = iT;
                this.m = iT;
            }
        } else {
            int iU2 = kb1Var.U(ii0Var, this.q);
            int iT2 = kb1Var.T(ii0Var, this.q);
            if (ii0Var.p0[1] == 3) {
                this.p++;
                iT2 = 0;
            }
            this.m = iT2 + (ii0Var.g0 != 8 ? kb1Var.Q0 : 0) + this.m;
            if (this.b == null || this.c < iU2) {
                this.b = ii0Var;
                this.c = iU2;
                this.l = iU2;
            }
        }
        this.o++;
    }

    public final void b(int i, boolean z, boolean z2) {
        kb1 kb1Var;
        int i2;
        int i3;
        ii0 ii0Var;
        boolean z3;
        char c;
        float f;
        float f2;
        int i4;
        float f3;
        float f4;
        int i5;
        int i6 = this.o;
        int i7 = 0;
        while (true) {
            kb1Var = this.r;
            if (i7 >= i6 || (i5 = this.n + i7) >= kb1Var.b1) {
                break;
            }
            ii0 ii0Var2 = kb1Var.a1[i5];
            if (ii0Var2 != null) {
                ii0Var2.D();
            }
            i7++;
        }
        if (i6 == 0 || this.b == null) {
            return;
        }
        boolean z4 = z2 && i == 0;
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = this.n + (z ? (i6 - 1) - i10 : i10);
            if (i11 >= kb1Var.b1) {
                break;
            }
            ii0 ii0Var3 = kb1Var.a1[i11];
            if (ii0Var3 != null && ii0Var3.g0 == 0) {
                if (i8 == -1) {
                    i8 = i10;
                }
                i9 = i10;
            }
        }
        if (this.a == 0) {
            ii0 ii0Var4 = this.b;
            ii0Var4.j0 = kb1Var.E0;
            oh0 oh0Var = ii0Var4.L;
            oh0 oh0Var2 = ii0Var4.J;
            int i12 = this.i;
            if (i > 0) {
                i12 += kb1Var.Q0;
            }
            oh0Var2.a(this.e, i12);
            if (z2) {
                oh0Var.a(this.g, this.k);
            }
            if (i > 0) {
                this.e.d.L.a(oh0Var2, 0);
            }
            if (kb1Var.S0 != 3 || ii0Var4.E) {
                ii0Var = ii0Var4;
                break;
            }
            int i13 = 0;
            while (true) {
                if (i13 < i6) {
                    int i14 = this.n + (z ? (i6 - 1) - i13 : i13);
                    if (i14 < kb1Var.b1) {
                        ii0Var = kb1Var.a1[i14];
                        if (ii0Var.E) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
                ii0Var = ii0Var4;
                break;
            }
            int i15 = 0;
            ii0 ii0Var5 = null;
            while (i15 < i6) {
                int i16 = z ? (i6 - 1) - i15 : i15;
                int i17 = this.n + i16;
                if (i17 >= kb1Var.b1) {
                    return;
                }
                ii0 ii0Var6 = kb1Var.a1[i17];
                if (ii0Var6 == null) {
                    i6 = i6;
                    z3 = z4;
                    i9 = i9;
                    c = 3;
                } else {
                    oh0 oh0Var3 = ii0Var6.L;
                    oh0 oh0Var4 = ii0Var6.J;
                    oh0 oh0Var5 = ii0Var6.I;
                    z3 = z4;
                    if (i15 == 0) {
                        ii0Var6.f(oh0Var5, this.d, this.h);
                    }
                    if (i16 == 0) {
                        int i18 = kb1Var.D0;
                        if (z) {
                            f = 1.0f;
                            f2 = 1.0f - kb1Var.J0;
                        } else {
                            f = 1.0f;
                            f2 = kb1Var.J0;
                        }
                        if (this.n != 0 || (i4 = kb1Var.F0) == -1) {
                            if (!z2 || (i4 = kb1Var.H0) == -1) {
                                i4 = i18;
                                f3 = f2;
                            } else if (z) {
                                f4 = kb1Var.N0;
                                f3 = f - f4;
                            } else {
                                f3 = kb1Var.N0;
                            }
                        } else if (z) {
                            f4 = kb1Var.L0;
                            f3 = f - f4;
                        } else {
                            f3 = kb1Var.L0;
                        }
                        ii0Var6.i0 = i4;
                        ii0Var6.d0 = f3;
                    }
                    if (i15 == i6 - 1) {
                        ii0Var6.f(ii0Var6.K, this.f, this.j);
                    }
                    if (ii0Var5 != null) {
                        oh0 oh0Var6 = ii0Var5.K;
                        oh0Var5.a(oh0Var6, kb1Var.P0);
                        if (i15 == i8) {
                            int i19 = this.h;
                            if (oh0Var5.h()) {
                                oh0Var5.h = i19;
                            }
                        }
                        oh0Var6.a(oh0Var5, 0);
                        if (i15 == i9 + 1) {
                            int i20 = this.j;
                            if (oh0Var6.h()) {
                                oh0Var6.h = i20;
                            }
                        }
                    }
                    if (ii0Var6 != ii0Var4) {
                        int i21 = kb1Var.S0;
                        c = 3;
                        if (i21 == 3 && ii0Var.E && ii0Var6 != ii0Var && ii0Var6.E) {
                            ii0Var6.M.a(ii0Var.M, 0);
                        } else if (i21 == 0) {
                            oh0Var4.a(oh0Var2, 0);
                        } else if (i21 == 1) {
                            oh0Var3.a(oh0Var, 0);
                        } else if (z3) {
                            oh0Var4.a(this.e, this.i);
                            oh0Var3.a(this.g, this.k);
                        } else {
                            oh0Var4.a(oh0Var2, 0);
                            oh0Var3.a(oh0Var, 0);
                        }
                    } else {
                        c = 3;
                    }
                    ii0Var5 = ii0Var6;
                }
                i15++;
                z4 = z3;
                i9 = i9;
                i6 = i6;
            }
            return;
        }
        int i22 = i6;
        boolean z5 = z4;
        int i23 = i9;
        ii0 ii0Var7 = this.b;
        ii0Var7.i0 = kb1Var.D0;
        oh0 oh0Var7 = ii0Var7.I;
        oh0 oh0Var8 = ii0Var7.K;
        int i24 = this.h;
        if (i > 0) {
            i24 += kb1Var.P0;
        }
        if (z) {
            oh0Var8.a(this.f, i24);
            if (z2) {
                oh0Var7.a(this.d, this.j);
            }
            if (i > 0) {
                this.f.d.I.a(oh0Var8, 0);
            }
        } else {
            oh0Var7.a(this.d, i24);
            if (z2) {
                oh0Var8.a(this.f, this.j);
            }
            if (i > 0) {
                this.d.d.K.a(oh0Var7, 0);
            }
        }
        int i25 = 0;
        ii0 ii0Var8 = null;
        while (true) {
            int i26 = i22;
            if (i25 >= i26 || (i2 = this.n + i25) >= kb1Var.b1) {
                return;
            }
            ii0 ii0Var9 = kb1Var.a1[i2];
            if (ii0Var9 == null) {
                i22 = i26;
            } else {
                oh0 oh0Var9 = ii0Var9.J;
                oh0 oh0Var10 = ii0Var9.K;
                oh0 oh0Var11 = ii0Var9.I;
                if (i25 == 0) {
                    ii0Var9.f(oh0Var9, this.e, this.i);
                    int i27 = kb1Var.E0;
                    float f5 = kb1Var.K0;
                    if (this.n == 0) {
                        int i28 = kb1Var.G0;
                        i22 = i26;
                        i3 = -1;
                        if (i28 != -1) {
                            f5 = kb1Var.M0;
                        }
                        i27 = i28;
                        ii0Var9.j0 = i27;
                        ii0Var9.e0 = f5;
                    } else {
                        i22 = i26;
                        i3 = -1;
                    }
                    if (z2 && (i28 = kb1Var.I0) != i3) {
                        f5 = kb1Var.O0;
                        i27 = i28;
                    }
                    ii0Var9.j0 = i27;
                    ii0Var9.e0 = f5;
                } else {
                    i22 = i26;
                }
                if (i25 == i22 - 1) {
                    ii0Var9.f(ii0Var9.L, this.g, this.k);
                }
                if (ii0Var8 != null) {
                    oh0 oh0Var12 = ii0Var8.L;
                    oh0Var9.a(oh0Var12, kb1Var.Q0);
                    if (i25 == i8) {
                        int i29 = this.i;
                        if (oh0Var9.h()) {
                            oh0Var9.h = i29;
                        }
                    }
                    oh0Var12.a(oh0Var9, 0);
                    if (i25 == i23 + 1) {
                        int i30 = this.k;
                        if (oh0Var12.h()) {
                            oh0Var12.h = i30;
                        }
                    }
                }
                if (ii0Var9 != ii0Var7) {
                    if (z) {
                        int i31 = kb1Var.R0;
                        if (i31 == 0) {
                            oh0Var10.a(oh0Var8, 0);
                        } else if (i31 == 1) {
                            oh0Var11.a(oh0Var7, 0);
                        } else if (i31 == 2) {
                            oh0Var11.a(oh0Var7, 0);
                            oh0Var10.a(oh0Var8, 0);
                        }
                    } else {
                        int i32 = kb1Var.R0;
                        if (i32 == 0) {
                            oh0Var11.a(oh0Var7, 0);
                        } else if (i32 == 1) {
                            oh0Var10.a(oh0Var8, 0);
                        } else if (i32 == 2) {
                            if (z5) {
                                oh0Var11.a(this.d, this.h);
                                oh0Var10.a(this.f, this.j);
                            } else {
                                oh0Var11.a(oh0Var7, 0);
                                oh0Var10.a(oh0Var8, 0);
                            }
                        }
                    }
                }
                ii0Var8 = ii0Var9;
            }
            i25++;
        }
    }

    public final int c() {
        return this.a == 1 ? this.m - this.r.Q0 : this.m;
    }

    public final int d() {
        return this.a == 0 ? this.l - this.r.P0 : this.l;
    }

    public final void e(int i) {
        kb1 kb1Var;
        int i2;
        int i3 = this.p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            kb1Var = this.r;
            if (i6 >= i4 || (i2 = this.n + i6) >= kb1Var.b1) {
                break;
            }
            ii0 ii0Var = kb1Var.a1[i2];
            if (this.a == 0) {
                if (ii0Var != null) {
                    int[] iArr = ii0Var.p0;
                    if (iArr[0] == 3 && ii0Var.r == 0) {
                        kb1Var.V(1, i5, iArr[1], ii0Var.k(), ii0Var);
                    }
                }
            } else if (ii0Var != null) {
                int[] iArr2 = ii0Var.p0;
                if (iArr2[1] == 3 && ii0Var.s == 0) {
                    int i7 = i5;
                    kb1Var.V(iArr2[0], ii0Var.q(), 1, i7, ii0Var);
                    i5 = i7;
                }
            }
            i6++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i8 = this.o;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.n + i9;
            if (i10 >= kb1Var.b1) {
                return;
            }
            ii0 ii0Var2 = kb1Var.a1[i10];
            if (this.a == 0) {
                int iQ = ii0Var2.q();
                int i11 = kb1Var.P0;
                if (ii0Var2.g0 == 8) {
                    i11 = 0;
                }
                this.l = iQ + i11 + this.l;
                int iT = kb1Var.T(ii0Var2, this.q);
                if (this.b == null || this.c < iT) {
                    this.b = ii0Var2;
                    this.c = iT;
                    this.m = iT;
                }
            } else {
                int iU = kb1Var.U(ii0Var2, this.q);
                int iT2 = kb1Var.T(ii0Var2, this.q);
                int i12 = kb1Var.Q0;
                if (ii0Var2.g0 == 8) {
                    i12 = 0;
                }
                this.m = iT2 + i12 + this.m;
                if (this.b == null || this.c < iU) {
                    this.b = ii0Var2;
                    this.c = iU;
                    this.l = iU;
                }
            }
        }
    }

    public final void f(int i, oh0 oh0Var, oh0 oh0Var2, oh0 oh0Var3, oh0 oh0Var4, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.d = oh0Var;
        this.e = oh0Var2;
        this.f = oh0Var3;
        this.g = oh0Var4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
