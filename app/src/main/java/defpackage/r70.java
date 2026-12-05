package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r70 extends p45 {
    public final ArrayList k;
    public int l;

    public r70(ii0 ii0Var, int i) {
        ii0 ii0Var2;
        super(ii0Var);
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.f = i;
        ii0 ii0Var3 = this.b;
        ii0 ii0VarM = ii0Var3.m(i);
        while (true) {
            ii0Var2 = ii0Var3;
            ii0Var3 = ii0VarM;
            if (ii0Var3 == null) {
                break;
            } else {
                ii0VarM = ii0Var3.m(this.f);
            }
        }
        this.b = ii0Var2;
        int i2 = this.f;
        arrayList.add(i2 == 0 ? ii0Var2.d : i2 == 1 ? ii0Var2.e : null);
        ii0 ii0VarL = ii0Var2.l(this.f);
        while (ii0VarL != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? ii0VarL.d : i3 == 1 ? ii0VarL.e : null);
            ii0VarL = ii0VarL.l(this.f);
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            p45 p45Var = (p45) obj;
            int i5 = this.f;
            if (i5 == 0) {
                p45Var.b.b = this;
            } else if (i5 == 1) {
                p45Var.b.c = this;
            }
        }
        if (this.f == 0 && ((ji0) this.b.T).v0 && arrayList.size() > 1) {
            this.b = ((p45) t00.h(1, arrayList)).b;
        }
        this.l = this.f == 0 ? this.b.i0 : this.b.j0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0 A[ADDED_TO_REGION] */
    @Override // defpackage.ot0
    public final void a(ot0 ot0Var) {
        int i;
        int i2;
        boolean z;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f3;
        tt0 tt0Var = this.h;
        if (tt0Var.j) {
            tt0 tt0Var2 = this.i;
            if (tt0Var2.j) {
                ii0 ii0Var = this.b.T;
                boolean z2 = ii0Var instanceof ji0 ? ((ji0) ii0Var).v0 : false;
                int i13 = tt0Var2.g - tt0Var.g;
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i14 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i14 >= size) {
                        i14 = -1;
                        break;
                    } else if (((p45) arrayList.get(i14)).b.g0 != 8) {
                        break;
                    } else {
                        i14++;
                    }
                }
                int i15 = size - 1;
                for (int i16 = i15; i16 >= 0; i16--) {
                    if (((p45) arrayList.get(i16)).b.g0 != 8) {
                        i = i16;
                        break;
                    }
                }
                int i17 = 0;
                while (true) {
                    if (i17 >= 2) {
                        z = z2;
                        f = 0.0f;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        break;
                    }
                    f = 0.0f;
                    int i18 = 0;
                    i5 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    while (i18 < size) {
                        p45 p45Var = (p45) arrayList.get(i18);
                        ii0 ii0Var2 = p45Var.b;
                        boolean z3 = z2;
                        if (ii0Var2.g0 == i2) {
                            i11 = i17;
                        } else {
                            i20++;
                            if (i18 > 0 && i18 >= i14) {
                                i5 += p45Var.h.f;
                            }
                            ov0 ov0Var = p45Var.e;
                            int i21 = ov0Var.g;
                            i11 = i17;
                            boolean z4 = p45Var.d != 3;
                            if (z4) {
                                int i22 = this.f;
                                if (i22 == 0 && !ii0Var2.d.e.j) {
                                    return;
                                }
                                if (i22 == 1 && !ii0Var2.e.e.j) {
                                    return;
                                }
                            } else {
                                if (p45Var.a == 1 && i11 == 0) {
                                    i12 = ov0Var.m;
                                    i19++;
                                } else {
                                    if (ov0Var.j) {
                                        i12 = i21;
                                    }
                                    if (z4) {
                                        i5 += i12;
                                    } else {
                                        i19++;
                                        f3 = ii0Var2.k0[this.f];
                                        if (f3 >= 0.0f) {
                                            f += f3;
                                        }
                                    }
                                    if (i18 >= i15 && i18 < i) {
                                        i5 += -p45Var.i.f;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i19++;
                                    f3 = ii0Var2.k0[this.f];
                                    if (f3 >= 0.0f) {
                                        f += f3;
                                    }
                                } else {
                                    i5 += i12;
                                }
                                if (i18 >= i15) {
                                }
                            }
                            i12 = i21;
                            if (z4) {
                                i19++;
                                f3 = ii0Var2.k0[this.f];
                                if (f3 >= 0.0f) {
                                    f += f3;
                                }
                            } else {
                                i5 += i12;
                            }
                            if (i18 >= i15) {
                            }
                        }
                        i18++;
                        z2 = z3;
                        i17 = i11;
                        i2 = 8;
                    }
                    z = z2;
                    int i23 = i17;
                    if (i5 < i13 || i19 == 0) {
                        i3 = i19;
                        i4 = i20;
                        break;
                    } else {
                        i17 = i23 + 1;
                        z2 = z;
                        i2 = 8;
                    }
                }
                int i24 = tt0Var.g;
                if (z) {
                    i24 = tt0Var2.g;
                }
                float f4 = 0.5f;
                if (i5 > i13) {
                    i24 = z ? i24 + ((int) (((i5 - i13) / 2.0f) + 0.5f)) : i24 - ((int) (((i5 - i13) / 2.0f) + 0.5f));
                }
                if (i3 > 0) {
                    float f5 = i13 - i5;
                    int i25 = (int) ((f5 / i3) + 0.5f);
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < size) {
                        float f6 = f4;
                        p45 p45Var2 = (p45) arrayList.get(i26);
                        int i28 = i24;
                        ii0 ii0Var3 = p45Var2.b;
                        int i29 = i3;
                        ov0 ov0Var2 = p45Var2.e;
                        float f7 = f5;
                        int i30 = i25;
                        if (ii0Var3.g0 != 8 && p45Var2.d == 3 && !ov0Var2.j) {
                            int i31 = f > 0.0f ? (int) (((ii0Var3.k0[this.f] * f7) / f) + f6) : i30;
                            if (this.f == 0) {
                                i9 = ii0Var3.v;
                                i10 = ii0Var3.u;
                            } else {
                                i9 = ii0Var3.y;
                                i10 = ii0Var3.x;
                            }
                            int iMax = Math.max(i10, p45Var2.a == 1 ? Math.min(i31, ov0Var2.m) : i31);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != i31) {
                                i27++;
                                i31 = iMax;
                            }
                            ov0Var2.d(i31);
                        }
                        i26++;
                        i24 = i28;
                        f4 = f6;
                        i3 = i29;
                        f5 = f7;
                        i25 = i30;
                    }
                    i6 = i24;
                    f2 = f4;
                    int i32 = i3;
                    if (i27 > 0) {
                        i3 = i32 - i27;
                        i5 = 0;
                        for (int i33 = 0; i33 < size; i33++) {
                            p45 p45Var3 = (p45) arrayList.get(i33);
                            if (p45Var3.b.g0 != 8) {
                                if (i33 > 0 && i33 >= i14) {
                                    i5 += p45Var3.h.f;
                                }
                                i5 += p45Var3.e.g;
                                if (i33 < i15 && i33 < i) {
                                    i5 += -p45Var3.i.f;
                                }
                            }
                        }
                    } else {
                        i3 = i32;
                    }
                    i8 = 2;
                    if (this.l == 2 && i27 == 0) {
                        i7 = 0;
                        this.l = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    i6 = i24;
                    f2 = 0.5f;
                    i7 = 0;
                    i8 = 2;
                }
                if (i5 > i13) {
                    this.l = i8;
                }
                if (i4 > 0 && i3 == 0 && i14 == i) {
                    this.l = i8;
                }
                int i34 = this.l;
                if (i34 == 1) {
                    int i35 = i4 > 1 ? (i13 - i5) / (i4 - 1) : i4 == 1 ? (i13 - i5) / 2 : i7;
                    if (i3 > 0) {
                        i35 = i7;
                    }
                    int i36 = i6;
                    for (int i37 = i7; i37 < size; i37++) {
                        p45 p45Var4 = (p45) arrayList.get(z ? size - (i37 + 1) : i37);
                        ii0 ii0Var4 = p45Var4.b;
                        tt0 tt0Var3 = p45Var4.i;
                        tt0 tt0Var4 = p45Var4.h;
                        if (ii0Var4.g0 == 8) {
                            tt0Var4.d(i36);
                            tt0Var3.d(i36);
                        } else {
                            if (i37 > 0) {
                                i36 = z ? i36 - i35 : i36 + i35;
                            }
                            if (i37 > 0 && i37 >= i14) {
                                i36 = z ? i36 - tt0Var4.f : i36 + tt0Var4.f;
                            }
                            if (z) {
                                tt0Var3.d(i36);
                            } else {
                                tt0Var4.d(i36);
                            }
                            ov0 ov0Var3 = p45Var4.e;
                            int i38 = ov0Var3.g;
                            if (p45Var4.d == 3 && p45Var4.a == 1) {
                                i38 = ov0Var3.m;
                            }
                            i36 = z ? i36 - i38 : i36 + i38;
                            if (z) {
                                tt0Var4.d(i36);
                            } else {
                                tt0Var3.d(i36);
                            }
                            p45Var4.g = true;
                            if (i37 < i15 && i37 < i) {
                                i36 = z ? i36 - (-tt0Var3.f) : i36 + (-tt0Var3.f);
                            }
                        }
                    }
                    return;
                }
                if (i34 == 0) {
                    int i39 = (i13 - i5) / (i4 + 1);
                    if (i3 > 0) {
                        i39 = i7;
                    }
                    int i40 = i6;
                    for (int i41 = i7; i41 < size; i41++) {
                        p45 p45Var5 = (p45) arrayList.get(z ? size - (i41 + 1) : i41);
                        ii0 ii0Var5 = p45Var5.b;
                        tt0 tt0Var5 = p45Var5.i;
                        tt0 tt0Var6 = p45Var5.h;
                        if (ii0Var5.g0 == 8) {
                            tt0Var6.d(i40);
                            tt0Var5.d(i40);
                        } else {
                            int i42 = z ? i40 - i39 : i40 + i39;
                            if (i41 > 0 && i41 >= i14) {
                                i42 = z ? i42 - tt0Var6.f : i42 + tt0Var6.f;
                            }
                            if (z) {
                                tt0Var5.d(i42);
                            } else {
                                tt0Var6.d(i42);
                            }
                            ov0 ov0Var4 = p45Var5.e;
                            int iMin = ov0Var4.g;
                            if (p45Var5.d == 3 && p45Var5.a == 1) {
                                iMin = Math.min(iMin, ov0Var4.m);
                            }
                            i40 = z ? i42 - iMin : i42 + iMin;
                            if (z) {
                                tt0Var6.d(i40);
                            } else {
                                tt0Var5.d(i40);
                            }
                            if (i41 < i15 && i41 < i) {
                                i40 = z ? i40 - (-tt0Var5.f) : i40 + (-tt0Var5.f);
                            }
                        }
                    }
                    return;
                }
                if (i34 == 2) {
                    float f8 = this.f == 0 ? this.b.d0 : this.b.e0;
                    if (z) {
                        f8 = 1.0f - f8;
                    }
                    int i43 = (int) (((i13 - i5) * f8) + f2);
                    if (i43 < 0 || i3 > 0) {
                        i43 = i7;
                    }
                    int i44 = z ? i6 - i43 : i6 + i43;
                    for (int i45 = i7; i45 < size; i45++) {
                        p45 p45Var6 = (p45) arrayList.get(z ? size - (i45 + 1) : i45);
                        ii0 ii0Var6 = p45Var6.b;
                        tt0 tt0Var7 = p45Var6.i;
                        tt0 tt0Var8 = p45Var6.h;
                        if (ii0Var6.g0 == 8) {
                            tt0Var8.d(i44);
                            tt0Var7.d(i44);
                        } else {
                            if (i45 > 0 && i45 >= i14) {
                                i44 = z ? i44 - tt0Var8.f : i44 + tt0Var8.f;
                            }
                            if (z) {
                                tt0Var7.d(i44);
                            } else {
                                tt0Var8.d(i44);
                            }
                            ov0 ov0Var5 = p45Var6.e;
                            int i46 = ov0Var5.g;
                            if (p45Var6.d == 3 && p45Var6.a == 1) {
                                i46 = ov0Var5.m;
                            }
                            i44 = z ? i44 - i46 : i44 + i46;
                            if (z) {
                                tt0Var8.d(i44);
                            } else {
                                tt0Var7.d(i44);
                            }
                            if (i45 < i15 && i45 < i) {
                                i44 = z ? i44 - (-tt0Var7.f) : i44 + (-tt0Var7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.p45
    public final void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p45) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        ii0 ii0Var = ((p45) arrayList.get(0)).b;
        ii0 ii0Var2 = ((p45) arrayList.get(size2 - 1)).b;
        int i2 = this.f;
        tt0 tt0Var = this.i;
        tt0 tt0Var2 = this.h;
        if (i2 == 0) {
            oh0 oh0Var = ii0Var.I;
            oh0 oh0Var2 = ii0Var2.K;
            tt0 tt0VarI = p45.i(oh0Var, 0);
            int iE = oh0Var.e();
            ii0 ii0VarM = m();
            if (ii0VarM != null) {
                iE = ii0VarM.I.e();
            }
            if (tt0VarI != null) {
                p45.b(tt0Var2, tt0VarI, iE);
            }
            tt0 tt0VarI2 = p45.i(oh0Var2, 0);
            int iE2 = oh0Var2.e();
            ii0 ii0VarN = n();
            if (ii0VarN != null) {
                iE2 = ii0VarN.K.e();
            }
            if (tt0VarI2 != null) {
                p45.b(tt0Var, tt0VarI2, -iE2);
            }
        } else {
            oh0 oh0Var3 = ii0Var.J;
            oh0 oh0Var4 = ii0Var2.L;
            tt0 tt0VarI3 = p45.i(oh0Var3, 1);
            int iE3 = oh0Var3.e();
            ii0 ii0VarM2 = m();
            if (ii0VarM2 != null) {
                iE3 = ii0VarM2.J.e();
            }
            if (tt0VarI3 != null) {
                p45.b(tt0Var2, tt0VarI3, iE3);
            }
            tt0 tt0VarI4 = p45.i(oh0Var4, 1);
            int iE4 = oh0Var4.e();
            ii0 ii0VarN2 = n();
            if (ii0VarN2 != null) {
                iE4 = ii0VarN2.L.e();
            }
            if (tt0VarI4 != null) {
                p45.b(tt0Var, tt0VarI4, -iE4);
            }
        }
        tt0Var2.a = this;
        tt0Var.a = this;
    }

    @Override // defpackage.p45
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((p45) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // defpackage.p45
    public final void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p45) obj).f();
        }
    }

    @Override // defpackage.p45
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            p45 p45Var = (p45) arrayList.get(i);
            j = ((long) p45Var.i.f) + p45Var.j() + j + ((long) p45Var.h.f);
        }
        return j;
    }

    @Override // defpackage.p45
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((p45) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final ii0 m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            ii0 ii0Var = ((p45) arrayList.get(i)).b;
            if (ii0Var.g0 != 8) {
                return ii0Var;
            }
            i++;
        }
    }

    public final ii0 n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ii0 ii0Var = ((p45) arrayList.get(size)).b;
            if (ii0Var.g0 != 8) {
                return ii0Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((p45) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
