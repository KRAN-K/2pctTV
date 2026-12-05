package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class px4 extends p45 {
    public tt0 k;
    public ft l;

    @Override // defpackage.ot0
    public final void a(ot0 ot0Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (t00.B(this.j) == 3) {
            ii0 ii0Var = this.b;
            l(ii0Var.J, ii0Var.L, 1);
            return;
        }
        ov0 ov0Var = this.e;
        if (ov0Var.c && !ov0Var.j && this.d == 3) {
            ii0 ii0Var2 = this.b;
            int i2 = ii0Var2.s;
            if (i2 == 2) {
                ii0 ii0Var3 = ii0Var2.T;
                if (ii0Var3 != null) {
                    ov0 ov0Var2 = ii0Var3.e.e;
                    if (ov0Var2.j) {
                        ov0Var.d((int) ((ov0Var2.g * ii0Var2.z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                ov0 ov0Var3 = ii0Var2.d.e;
                if (ov0Var3.j) {
                    int i3 = ii0Var2.X;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f3 = ov0Var3.g * ii0Var2.W;
                            i = (int) (f3 + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        } else {
                            f = ov0Var3.g;
                            f2 = ii0Var2.W;
                        }
                        ov0Var.d(i);
                    } else {
                        f = ov0Var3.g;
                        f2 = ii0Var2.W;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    ov0Var.d(i);
                }
            }
        }
        tt0 tt0Var = this.h;
        boolean z = tt0Var.c;
        ArrayList arrayList = tt0Var.l;
        if (z) {
            tt0 tt0Var2 = this.i;
            boolean z2 = tt0Var2.c;
            ArrayList arrayList2 = tt0Var2.l;
            if (z2) {
                if (tt0Var.j && tt0Var2.j && ov0Var.j) {
                    return;
                }
                if (!ov0Var.j && this.d == 3) {
                    ii0 ii0Var4 = this.b;
                    if (ii0Var4.r == 0 && !ii0Var4.y()) {
                        tt0 tt0Var3 = (tt0) arrayList.get(0);
                        tt0 tt0Var4 = (tt0) arrayList2.get(0);
                        int i4 = tt0Var3.g + tt0Var.f;
                        int i5 = tt0Var4.g + tt0Var2.f;
                        tt0Var.d(i4);
                        tt0Var2.d(i5);
                        ov0Var.d(i5 - i4);
                        return;
                    }
                }
                if (!ov0Var.j && this.d == 3 && this.a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    tt0 tt0Var5 = (tt0) arrayList.get(0);
                    int i6 = (((tt0) arrayList2.get(0)).g + tt0Var2.f) - (tt0Var5.g + tt0Var.f);
                    int i7 = ov0Var.m;
                    if (i6 < i7) {
                        ov0Var.d(i6);
                    } else {
                        ov0Var.d(i7);
                    }
                }
                if (ov0Var.j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    tt0 tt0Var6 = (tt0) arrayList.get(0);
                    tt0 tt0Var7 = (tt0) arrayList2.get(0);
                    int i8 = tt0Var6.g;
                    int i9 = tt0Var.f + i8;
                    int i10 = tt0Var7.g;
                    int i11 = tt0Var2.f + i10;
                    float f4 = this.b.e0;
                    if (tt0Var6 == tt0Var7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    tt0Var.d((int) ((((i10 - i8) - ov0Var.g) * f4) + i8 + 0.5f));
                    tt0Var2.d(tt0Var.g + ov0Var.g);
                }
            }
        }
    }

    @Override // defpackage.p45
    public final void d() {
        ii0 ii0Var;
        ii0 ii0Var2;
        ii0 ii0Var3;
        ii0 ii0Var4;
        tt0 tt0Var = this.k;
        ii0 ii0Var5 = this.b;
        boolean z = ii0Var5.a;
        ov0 ov0Var = this.e;
        if (z) {
            ov0Var.d(ii0Var5.k());
        }
        boolean z2 = ov0Var.j;
        ArrayList arrayList = ov0Var.k;
        ArrayList arrayList2 = ov0Var.l;
        tt0 tt0Var2 = this.i;
        tt0 tt0Var3 = this.h;
        if (!z2) {
            ii0 ii0Var6 = this.b;
            this.d = ii0Var6.p0[1];
            if (ii0Var6.E) {
                this.l = new ft(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (ii0Var4 = this.b.T) != null && ii0Var4.p0[1] == 1) {
                    int iK = (ii0Var4.k() - this.b.J.e()) - this.b.L.e();
                    p45.b(tt0Var3, ii0Var4.e.h, this.b.J.e());
                    p45.b(tt0Var2, ii0Var4.e.i, -this.b.L.e());
                    ov0Var.d(iK);
                    return;
                }
                if (i == 1) {
                    ov0Var.d(this.b.k());
                }
            }
        } else if (this.d == 4 && (ii0Var2 = (ii0Var = this.b).T) != null && ii0Var2.p0[1] == 1) {
            p45.b(tt0Var3, ii0Var2.e.h, ii0Var.J.e());
            p45.b(tt0Var2, ii0Var2.e.i, -this.b.L.e());
            return;
        }
        boolean z3 = ov0Var.j;
        if (z3) {
            ii0 ii0Var7 = this.b;
            if (ii0Var7.a) {
                oh0[] oh0VarArr = ii0Var7.Q;
                oh0 oh0Var = oh0VarArr[2];
                oh0 oh0Var2 = oh0Var.f;
                if (oh0Var2 != null && oh0VarArr[3].f != null) {
                    if (ii0Var7.y()) {
                        tt0Var3.f = this.b.Q[2].e();
                        tt0Var2.f = -this.b.Q[3].e();
                    } else {
                        tt0 tt0VarH = p45.h(this.b.Q[2]);
                        if (tt0VarH != null) {
                            p45.b(tt0Var3, tt0VarH, this.b.Q[2].e());
                        }
                        tt0 tt0VarH2 = p45.h(this.b.Q[3]);
                        if (tt0VarH2 != null) {
                            p45.b(tt0Var2, tt0VarH2, -this.b.Q[3].e());
                        }
                        tt0Var3.b = true;
                        tt0Var2.b = true;
                    }
                    ii0 ii0Var8 = this.b;
                    if (ii0Var8.E) {
                        p45.b(tt0Var, tt0Var3, ii0Var8.a0);
                        return;
                    }
                    return;
                }
                if (oh0Var2 != null) {
                    tt0 tt0VarH3 = p45.h(oh0Var);
                    if (tt0VarH3 != null) {
                        p45.b(tt0Var3, tt0VarH3, this.b.Q[2].e());
                        p45.b(tt0Var2, tt0Var3, ov0Var.g);
                        ii0 ii0Var9 = this.b;
                        if (ii0Var9.E) {
                            p45.b(tt0Var, tt0Var3, ii0Var9.a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                oh0 oh0Var3 = oh0VarArr[3];
                if (oh0Var3.f != null) {
                    tt0 tt0VarH4 = p45.h(oh0Var3);
                    if (tt0VarH4 != null) {
                        p45.b(tt0Var2, tt0VarH4, -this.b.Q[3].e());
                        p45.b(tt0Var3, tt0Var2, -ov0Var.g);
                    }
                    ii0 ii0Var10 = this.b;
                    if (ii0Var10.E) {
                        p45.b(tt0Var, tt0Var3, ii0Var10.a0);
                        return;
                    }
                    return;
                }
                oh0 oh0Var4 = oh0VarArr[4];
                if (oh0Var4.f != null) {
                    tt0 tt0VarH5 = p45.h(oh0Var4);
                    if (tt0VarH5 != null) {
                        p45.b(tt0Var, tt0VarH5, 0);
                        p45.b(tt0Var3, tt0Var, -this.b.a0);
                        p45.b(tt0Var2, tt0Var3, ov0Var.g);
                        return;
                    }
                    return;
                }
                if ((ii0Var7 instanceof xk1) || ii0Var7.T == null || ii0Var7.i(7).f != null) {
                    return;
                }
                ii0 ii0Var11 = this.b;
                p45.b(tt0Var3, ii0Var11.T.e.h, ii0Var11.s());
                p45.b(tt0Var2, tt0Var3, ov0Var.g);
                ii0 ii0Var12 = this.b;
                if (ii0Var12.E) {
                    p45.b(tt0Var, tt0Var3, ii0Var12.a0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != 3) {
            ov0Var.b(this);
        } else {
            ii0 ii0Var13 = this.b;
            int i2 = ii0Var13.s;
            if (i2 == 2) {
                ii0 ii0Var14 = ii0Var13.T;
                if (ii0Var14 != null) {
                    ov0 ov0Var2 = ii0Var14.e.e;
                    arrayList2.add(ov0Var2);
                    ov0Var2.k.add(ov0Var);
                    ov0Var.b = true;
                    arrayList.add(tt0Var3);
                    arrayList.add(tt0Var2);
                }
            } else if (i2 == 3 && !ii0Var13.y()) {
                ii0 ii0Var15 = this.b;
                if (ii0Var15.r != 3) {
                    ov0 ov0Var3 = ii0Var15.d.e;
                    arrayList2.add(ov0Var3);
                    ov0Var3.k.add(ov0Var);
                    ov0Var.b = true;
                    arrayList.add(tt0Var3);
                    arrayList.add(tt0Var2);
                }
            }
        }
        ii0 ii0Var16 = this.b;
        oh0[] oh0VarArr2 = ii0Var16.Q;
        oh0 oh0Var5 = oh0VarArr2[2];
        oh0 oh0Var6 = oh0Var5.f;
        if (oh0Var6 != null && oh0VarArr2[3].f != null) {
            if (ii0Var16.y()) {
                tt0Var3.f = this.b.Q[2].e();
                tt0Var2.f = -this.b.Q[3].e();
            } else {
                tt0 tt0VarH6 = p45.h(this.b.Q[2]);
                tt0 tt0VarH7 = p45.h(this.b.Q[3]);
                if (tt0VarH6 != null) {
                    tt0VarH6.b(this);
                }
                if (tt0VarH7 != null) {
                    tt0VarH7.b(this);
                }
                this.j = 4;
            }
            if (this.b.E) {
                c(tt0Var, tt0Var3, 1, this.l);
            }
        } else if (oh0Var6 != null) {
            tt0 tt0VarH8 = p45.h(oh0Var5);
            if (tt0VarH8 != null) {
                p45.b(tt0Var3, tt0VarH8, this.b.Q[2].e());
                c(tt0Var2, tt0Var3, 1, ov0Var);
                if (this.b.E) {
                    c(tt0Var, tt0Var3, 1, this.l);
                }
                if (this.d == 3) {
                    ii0 ii0Var17 = this.b;
                    if (ii0Var17.W > 0.0f) {
                        hn1 hn1Var = ii0Var17.d;
                        if (hn1Var.d == 3) {
                            hn1Var.e.k.add(ov0Var);
                            arrayList2.add(this.b.d.e);
                            ov0Var.a = this;
                        }
                    }
                }
            }
        } else {
            oh0 oh0Var7 = oh0VarArr2[3];
            if (oh0Var7.f != null) {
                tt0 tt0VarH9 = p45.h(oh0Var7);
                if (tt0VarH9 != null) {
                    p45.b(tt0Var2, tt0VarH9, -this.b.Q[3].e());
                    c(tt0Var3, tt0Var2, -1, ov0Var);
                    if (this.b.E) {
                        c(tt0Var, tt0Var3, 1, this.l);
                    }
                }
            } else {
                oh0 oh0Var8 = oh0VarArr2[4];
                if (oh0Var8.f != null) {
                    tt0 tt0VarH10 = p45.h(oh0Var8);
                    if (tt0VarH10 != null) {
                        p45.b(tt0Var, tt0VarH10, 0);
                        c(tt0Var3, tt0Var, -1, this.l);
                        c(tt0Var2, tt0Var3, 1, ov0Var);
                    }
                } else if (!(ii0Var16 instanceof xk1) && (ii0Var3 = ii0Var16.T) != null) {
                    p45.b(tt0Var3, ii0Var3.e.h, ii0Var16.s());
                    c(tt0Var2, tt0Var3, 1, ov0Var);
                    if (this.b.E) {
                        c(tt0Var, tt0Var3, 1, this.l);
                    }
                    if (this.d == 3) {
                        ii0 ii0Var18 = this.b;
                        if (ii0Var18.W > 0.0f) {
                            hn1 hn1Var2 = ii0Var18.d;
                            if (hn1Var2.d == 3) {
                                hn1Var2.e.k.add(ov0Var);
                                arrayList2.add(this.b.d.e);
                                ov0Var.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            ov0Var.c = true;
        }
    }

    @Override // defpackage.p45
    public final void e() {
        tt0 tt0Var = this.h;
        if (tt0Var.j) {
            this.b.Z = tt0Var.g;
        }
    }

    @Override // defpackage.p45
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.p45
    public final boolean k() {
        return this.d != 3 || this.b.s == 0;
    }

    public final void m() {
        this.g = false;
        tt0 tt0Var = this.h;
        tt0Var.c();
        tt0Var.j = false;
        tt0 tt0Var2 = this.i;
        tt0Var2.c();
        tt0Var2.j = false;
        tt0 tt0Var3 = this.k;
        tt0Var3.c();
        tt0Var3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.h0;
    }
}
