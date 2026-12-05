package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hn1 extends p45 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0268  */
    /* JADX WARN: Code duplicated, block: B:118:0x0278  */
    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // defpackage.ot0
    public final void a(ot0 ot0Var) {
        float f;
        int iG;
        int i;
        int iG2;
        float f2;
        float f3;
        float f4;
        int i2;
        if (t00.B(this.j) == 3) {
            ii0 ii0Var = this.b;
            l(ii0Var.I, ii0Var.K, 0);
            return;
        }
        ov0 ov0Var = this.e;
        boolean z = ov0Var.j;
        tt0 tt0Var = this.h;
        tt0 tt0Var2 = this.i;
        if (z || this.d != 3) {
            f = 0.5f;
        } else {
            ii0 ii0Var2 = this.b;
            int i3 = ii0Var2.r;
            if (i3 == 2) {
                f = 0.5f;
                ii0 ii0Var3 = ii0Var2.T;
                if (ii0Var3 != null) {
                    ov0 ov0Var2 = ii0Var3.d.e;
                    if (ov0Var2.j) {
                        ov0Var.d((int) ((ov0Var2.g * ii0Var2.w) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = ii0Var2.s;
                if (i4 == 0 || i4 == 3) {
                    px4 px4Var = ii0Var2.e;
                    tt0 tt0Var3 = px4Var.h;
                    tt0 tt0Var4 = px4Var.i;
                    boolean z2 = ii0Var2.I.f != null;
                    boolean z3 = ii0Var2.J.f != null;
                    boolean z4 = ii0Var2.K.f != null;
                    boolean z5 = ii0Var2.L.f != null;
                    f = 0.5f;
                    int i5 = ii0Var2.X;
                    if (z2 && z3 && z4 && z5) {
                        float f5 = ii0Var2.W;
                        boolean z6 = tt0Var3.j;
                        ArrayList arrayList = tt0Var3.l;
                        int[] iArr = k;
                        if (z6 && tt0Var4.j) {
                            if (tt0Var.c && tt0Var2.c) {
                                m(iArr, ((tt0) tt0Var.l.get(0)).g + tt0Var.f, ((tt0) tt0Var2.l.get(0)).g - tt0Var2.f, tt0Var3.g + tt0Var3.f, tt0Var4.g - tt0Var4.f, f5, i5);
                                ov0Var.d(iArr[0]);
                                this.b.e.e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (tt0Var.j && tt0Var2.j) {
                            if (!tt0Var3.c || !tt0Var4.c) {
                                return;
                            }
                            m(iArr, tt0Var.g + tt0Var.f, tt0Var2.g - tt0Var2.f, ((tt0) arrayList.get(0)).g + tt0Var3.f, ((tt0) tt0Var4.l.get(0)).g - tt0Var4.f, f5, i5);
                            ov0Var.d(iArr[0]);
                            this.b.e.e.d(iArr[1]);
                        }
                        if (!tt0Var.c || !tt0Var2.c || !tt0Var3.c || !tt0Var4.c) {
                            return;
                        }
                        m(iArr, ((tt0) tt0Var.l.get(0)).g + tt0Var.f, ((tt0) tt0Var2.l.get(0)).g - tt0Var2.f, ((tt0) arrayList.get(0)).g + tt0Var3.f, ((tt0) tt0Var4.l.get(0)).g - tt0Var4.f, f5, i5);
                        ov0Var.d(iArr[0]);
                        this.b.e.e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!tt0Var.c || !tt0Var2.c) {
                            return;
                        }
                        float f6 = ii0Var2.W;
                        int i6 = ((tt0) tt0Var.l.get(0)).g + tt0Var.f;
                        int i7 = ((tt0) tt0Var2.l.get(0)).g - tt0Var2.f;
                        if (i5 == -1 || i5 == 0) {
                            int iG3 = g(i7 - i6, 0);
                            int i8 = (int) ((iG3 * f6) + 0.5f);
                            int iG4 = g(i8, 1);
                            if (i8 != iG4) {
                                iG3 = (int) ((iG4 / f6) + 0.5f);
                            }
                            ov0Var.d(iG3);
                            this.b.e.e.d(iG4);
                        } else if (i5 == 1) {
                            int iG5 = g(i7 - i6, 0);
                            int i9 = (int) ((iG5 / f6) + 0.5f);
                            int iG6 = g(i9, 1);
                            if (i9 != iG6) {
                                iG5 = (int) ((iG6 * f6) + 0.5f);
                            }
                            ov0Var.d(iG5);
                            this.b.e.e.d(iG6);
                        }
                    } else if (z3 && z5) {
                        if (!tt0Var3.c || !tt0Var4.c) {
                            return;
                        }
                        float f7 = ii0Var2.W;
                        int i10 = ((tt0) tt0Var3.l.get(0)).g + tt0Var3.f;
                        int i11 = ((tt0) tt0Var4.l.get(0)).g - tt0Var4.f;
                        if (i5 == -1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            ov0Var.d(iG2);
                            this.b.e.e.d(iG);
                        } else if (i5 == 0) {
                            int iG7 = g(i11 - i10, 1);
                            int i12 = (int) ((iG7 * f7) + 0.5f);
                            int iG8 = g(i12, 0);
                            if (i12 != iG8) {
                                iG7 = (int) ((iG8 / f7) + 0.5f);
                            }
                            ov0Var.d(iG8);
                            this.b.e.e.d(iG7);
                        } else if (i5 == 1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            ov0Var.d(iG2);
                            this.b.e.e.d(iG);
                        }
                    }
                } else {
                    int i13 = ii0Var2.X;
                    if (i13 != -1) {
                        if (i13 == 0) {
                            f4 = ii0Var2.e.e.g / ii0Var2.W;
                            i2 = (int) (f4 + 0.5f);
                        } else if (i13 != 1) {
                            i2 = 0;
                        } else {
                            f2 = ii0Var2.e.e.g;
                            f3 = ii0Var2.W;
                        }
                        ov0Var.d(i2);
                        f = 0.5f;
                    } else {
                        f2 = ii0Var2.e.e.g;
                        f3 = ii0Var2.W;
                    }
                    f4 = f2 * f3;
                    i2 = (int) (f4 + 0.5f);
                    ov0Var.d(i2);
                    f = 0.5f;
                }
            } else {
                f = 0.5f;
            }
        }
        boolean z7 = tt0Var.c;
        ArrayList arrayList2 = tt0Var.l;
        if (z7) {
            boolean z8 = tt0Var2.c;
            ArrayList arrayList3 = tt0Var2.l;
            if (z8) {
                if (tt0Var.j && tt0Var2.j && ov0Var.j) {
                    return;
                }
                if (!ov0Var.j && this.d == 3) {
                    ii0 ii0Var4 = this.b;
                    if (ii0Var4.r == 0 && !ii0Var4.x()) {
                        tt0 tt0Var5 = (tt0) arrayList2.get(0);
                        tt0 tt0Var6 = (tt0) arrayList3.get(0);
                        int i14 = tt0Var5.g + tt0Var.f;
                        int i15 = tt0Var6.g + tt0Var2.f;
                        tt0Var.d(i14);
                        tt0Var2.d(i15);
                        ov0Var.d(i15 - i14);
                        return;
                    }
                }
                if (!ov0Var.j && this.d == 3 && this.a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((tt0) arrayList3.get(0)).g + tt0Var2.f) - (((tt0) arrayList2.get(0)).g + tt0Var.f), ov0Var.m);
                    ii0 ii0Var5 = this.b;
                    int i16 = ii0Var5.v;
                    int iMax = Math.max(ii0Var5.u, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    ov0Var.d(iMax);
                }
                if (ov0Var.j) {
                    tt0 tt0Var7 = (tt0) arrayList2.get(0);
                    tt0 tt0Var8 = (tt0) arrayList3.get(0);
                    int i17 = tt0Var7.g;
                    int i18 = tt0Var.f + i17;
                    int i19 = tt0Var8.g;
                    int i20 = tt0Var2.f + i19;
                    float f8 = this.b.d0;
                    if (tt0Var7 == tt0Var8) {
                        f8 = f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    tt0Var.d((int) ((((i19 - i17) - ov0Var.g) * f8) + i17 + f));
                    tt0Var2.d(tt0Var.g + ov0Var.g);
                }
            }
        }
    }

    @Override // defpackage.p45
    public final void d() {
        ii0 ii0Var;
        ii0 ii0Var2;
        int i;
        ii0 ii0Var3;
        ii0 ii0Var4;
        int i2;
        ii0 ii0Var5 = this.b;
        boolean z = ii0Var5.a;
        ov0 ov0Var = this.e;
        if (z) {
            ov0Var.d(ii0Var5.q());
        }
        boolean z2 = ov0Var.j;
        ArrayList arrayList = ov0Var.k;
        ArrayList arrayList2 = ov0Var.l;
        tt0 tt0Var = this.i;
        tt0 tt0Var2 = this.h;
        if (!z2) {
            ii0 ii0Var6 = this.b;
            int i3 = ii0Var6.p0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (ii0Var4 = ii0Var6.T) != null && ((i2 = ii0Var4.p0[0]) == 1 || i2 == 4)) {
                    int iQ = (ii0Var4.q() - this.b.I.e()) - this.b.K.e();
                    p45.b(tt0Var2, ii0Var4.d.h, this.b.I.e());
                    p45.b(tt0Var, ii0Var4.d.i, -this.b.K.e());
                    ov0Var.d(iQ);
                    return;
                }
                if (i3 == 1) {
                    ov0Var.d(ii0Var6.q());
                }
            }
        } else if (this.d == 4 && (ii0Var2 = (ii0Var = this.b).T) != null && ((i = ii0Var2.p0[0]) == 1 || i == 4)) {
            p45.b(tt0Var2, ii0Var2.d.h, ii0Var.I.e());
            p45.b(tt0Var, ii0Var2.d.i, -this.b.K.e());
            return;
        }
        if (ov0Var.j) {
            ii0 ii0Var7 = this.b;
            if (ii0Var7.a) {
                oh0[] oh0VarArr = ii0Var7.Q;
                oh0 oh0Var = oh0VarArr[0];
                oh0 oh0Var2 = oh0Var.f;
                if (oh0Var2 != null && oh0VarArr[1].f != null) {
                    if (ii0Var7.x()) {
                        tt0Var2.f = this.b.Q[0].e();
                        tt0Var.f = -this.b.Q[1].e();
                        return;
                    }
                    tt0 tt0VarH = p45.h(this.b.Q[0]);
                    if (tt0VarH != null) {
                        p45.b(tt0Var2, tt0VarH, this.b.Q[0].e());
                    }
                    tt0 tt0VarH2 = p45.h(this.b.Q[1]);
                    if (tt0VarH2 != null) {
                        p45.b(tt0Var, tt0VarH2, -this.b.Q[1].e());
                    }
                    tt0Var2.b = true;
                    tt0Var.b = true;
                    return;
                }
                if (oh0Var2 != null) {
                    tt0 tt0VarH3 = p45.h(oh0Var);
                    if (tt0VarH3 != null) {
                        p45.b(tt0Var2, tt0VarH3, this.b.Q[0].e());
                        p45.b(tt0Var, tt0Var2, ov0Var.g);
                        return;
                    }
                    return;
                }
                oh0 oh0Var3 = oh0VarArr[1];
                if (oh0Var3.f != null) {
                    tt0 tt0VarH4 = p45.h(oh0Var3);
                    if (tt0VarH4 != null) {
                        p45.b(tt0Var, tt0VarH4, -this.b.Q[1].e());
                        p45.b(tt0Var2, tt0Var, -ov0Var.g);
                        return;
                    }
                    return;
                }
                if ((ii0Var7 instanceof xk1) || ii0Var7.T == null || ii0Var7.i(7).f != null) {
                    return;
                }
                ii0 ii0Var8 = this.b;
                p45.b(tt0Var2, ii0Var8.T.d.h, ii0Var8.r());
                p45.b(tt0Var, tt0Var2, ov0Var.g);
                return;
            }
        }
        if (this.d == 3) {
            ii0 ii0Var9 = this.b;
            int i4 = ii0Var9.r;
            if (i4 == 2) {
                ii0 ii0Var10 = ii0Var9.T;
                if (ii0Var10 != null) {
                    ov0 ov0Var2 = ii0Var10.e.e;
                    arrayList2.add(ov0Var2);
                    ov0Var2.k.add(ov0Var);
                    ov0Var.b = true;
                    arrayList.add(tt0Var2);
                    arrayList.add(tt0Var);
                }
            } else if (i4 == 3) {
                if (ii0Var9.s == 3) {
                    tt0Var2.a = this;
                    tt0Var.a = this;
                    px4 px4Var = ii0Var9.e;
                    px4Var.h.a = this;
                    px4Var.i.a = this;
                    ov0Var.a = this;
                    if (ii0Var9.y()) {
                        arrayList2.add(this.b.e.e);
                        this.b.e.e.k.add(ov0Var);
                        px4 px4Var2 = this.b.e;
                        px4Var2.e.a = this;
                        arrayList2.add(px4Var2.h);
                        arrayList2.add(this.b.e.i);
                        this.b.e.h.k.add(ov0Var);
                        this.b.e.i.k.add(ov0Var);
                    } else if (this.b.x()) {
                        this.b.e.e.l.add(ov0Var);
                        arrayList.add(this.b.e.e);
                    } else {
                        this.b.e.e.l.add(ov0Var);
                    }
                } else {
                    ov0 ov0Var3 = ii0Var9.e.e;
                    arrayList2.add(ov0Var3);
                    ov0Var3.k.add(ov0Var);
                    this.b.e.h.k.add(ov0Var);
                    this.b.e.i.k.add(ov0Var);
                    ov0Var.b = true;
                    arrayList.add(tt0Var2);
                    arrayList.add(tt0Var);
                    tt0Var2.l.add(ov0Var);
                    tt0Var.l.add(ov0Var);
                }
            }
        }
        ii0 ii0Var11 = this.b;
        oh0[] oh0VarArr2 = ii0Var11.Q;
        oh0 oh0Var4 = oh0VarArr2[0];
        oh0 oh0Var5 = oh0Var4.f;
        if (oh0Var5 != null && oh0VarArr2[1].f != null) {
            if (ii0Var11.x()) {
                tt0Var2.f = this.b.Q[0].e();
                tt0Var.f = -this.b.Q[1].e();
                return;
            }
            tt0 tt0VarH5 = p45.h(this.b.Q[0]);
            tt0 tt0VarH6 = p45.h(this.b.Q[1]);
            if (tt0VarH5 != null) {
                tt0VarH5.b(this);
            }
            if (tt0VarH6 != null) {
                tt0VarH6.b(this);
            }
            this.j = 4;
            return;
        }
        if (oh0Var5 != null) {
            tt0 tt0VarH7 = p45.h(oh0Var4);
            if (tt0VarH7 != null) {
                p45.b(tt0Var2, tt0VarH7, this.b.Q[0].e());
                c(tt0Var, tt0Var2, 1, ov0Var);
                return;
            }
            return;
        }
        oh0 oh0Var6 = oh0VarArr2[1];
        if (oh0Var6.f != null) {
            tt0 tt0VarH8 = p45.h(oh0Var6);
            if (tt0VarH8 != null) {
                p45.b(tt0Var, tt0VarH8, -this.b.Q[1].e());
                c(tt0Var2, tt0Var, -1, ov0Var);
                return;
            }
            return;
        }
        if ((ii0Var11 instanceof xk1) || (ii0Var3 = ii0Var11.T) == null) {
            return;
        }
        p45.b(tt0Var2, ii0Var3.d.h, ii0Var11.r());
        c(tt0Var, tt0Var2, 1, ov0Var);
    }

    @Override // defpackage.p45
    public final void e() {
        tt0 tt0Var = this.h;
        if (tt0Var.j) {
            this.b.Y = tt0Var.g;
        }
    }

    @Override // defpackage.p45
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.p45
    public final boolean k() {
        return this.d != 3 || this.b.r == 0;
    }

    public final void n() {
        this.g = false;
        tt0 tt0Var = this.h;
        tt0Var.c();
        tt0Var.j = false;
        tt0 tt0Var2 = this.i;
        tt0Var2.c();
        tt0Var2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.h0;
    }
}
