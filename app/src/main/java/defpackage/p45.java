package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class p45 implements ot0 {
    public int a;
    public ii0 b;
    public wn3 c;
    public int d;
    public final ov0 e = new ov0(this);
    public int f = 0;
    public boolean g = false;
    public final tt0 h = new tt0(this);
    public final tt0 i = new tt0(this);
    public int j = 1;

    public p45(ii0 ii0Var) {
        this.b = ii0Var;
    }

    public static void b(tt0 tt0Var, tt0 tt0Var2, int i) {
        tt0Var.l.add(tt0Var2);
        tt0Var.f = i;
        tt0Var2.k.add(tt0Var);
    }

    public static tt0 h(oh0 oh0Var) {
        oh0 oh0Var2 = oh0Var.f;
        if (oh0Var2 == null) {
            return null;
        }
        ii0 ii0Var = oh0Var2.d;
        int iB = t00.B(oh0Var2.e);
        if (iB == 1) {
            return ii0Var.d.h;
        }
        if (iB == 2) {
            return ii0Var.e.h;
        }
        if (iB == 3) {
            return ii0Var.d.i;
        }
        if (iB == 4) {
            return ii0Var.e.i;
        }
        if (iB != 5) {
            return null;
        }
        return ii0Var.e.k;
    }

    public static tt0 i(oh0 oh0Var, int i) {
        oh0 oh0Var2 = oh0Var.f;
        if (oh0Var2 == null) {
            return null;
        }
        ii0 ii0Var = oh0Var2.d;
        p45 p45Var = i == 0 ? ii0Var.d : ii0Var.e;
        int iB = t00.B(oh0Var2.e);
        if (iB == 1 || iB == 2) {
            return p45Var.h;
        }
        if (iB == 3 || iB == 4) {
            return p45Var.i;
        }
        return null;
    }

    public final void c(tt0 tt0Var, tt0 tt0Var2, int i, ov0 ov0Var) {
        tt0Var.l.add(tt0Var2);
        tt0Var.l.add(this.e);
        tt0Var.h = i;
        tt0Var.i = ov0Var;
        tt0Var2.k.add(tt0Var);
        ov0Var.k.add(tt0Var);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        if (i2 == 0) {
            ii0 ii0Var = this.b;
            int i3 = ii0Var.v;
            int iMax = Math.max(ii0Var.u, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            ii0 ii0Var2 = this.b;
            int i4 = ii0Var2.y;
            int iMax2 = Math.max(ii0Var2.x, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public long j() {
        ov0 ov0Var = this.e;
        if (ov0Var.j) {
            return ov0Var.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    public final void l(oh0 oh0Var, oh0 oh0Var2, int i) {
        ov0 ov0Var;
        float f;
        int i2;
        tt0 tt0VarH = h(oh0Var);
        tt0 tt0VarH2 = h(oh0Var2);
        if (tt0VarH.j && tt0VarH2.j) {
            int iE = oh0Var.e() + tt0VarH.g;
            int iE2 = tt0VarH2.g - oh0Var2.e();
            int i3 = iE2 - iE;
            ov0 ov0Var2 = this.e;
            if (!ov0Var2.j && this.d == 3) {
                int i4 = this.a;
                if (i4 == 0) {
                    ov0Var2.d(g(i3, i));
                } else if (i4 == 1) {
                    ov0Var2.d(Math.min(g(ov0Var2.m, i), i3));
                } else if (i4 == 2) {
                    ii0 ii0Var = this.b;
                    ii0 ii0Var2 = ii0Var.T;
                    if (ii0Var2 != null) {
                        ov0 ov0Var3 = (i == 0 ? ii0Var2.d : ii0Var2.e).e;
                        if (ov0Var3.j) {
                            ov0Var2.d(g((int) ((ov0Var3.g * (i == 0 ? ii0Var.w : ii0Var.z)) + 0.5f), i));
                        }
                    }
                } else if (i4 == 3) {
                    ii0 ii0Var3 = this.b;
                    p45 p45Var = ii0Var3.d;
                    if (p45Var.d == 3 && p45Var.a == 3) {
                        px4 px4Var = ii0Var3.e;
                        if (px4Var.d != 3 || px4Var.a != 3) {
                            if (i == 0) {
                                p45Var = ii0Var3.e;
                            }
                            ov0Var = p45Var.e;
                            if (ov0Var.j) {
                                f = ii0Var3.W;
                                if (i == 1) {
                                    i2 = (int) ((ov0Var.g / f) + 0.5f);
                                } else {
                                    i2 = (int) ((f * ov0Var.g) + 0.5f);
                                }
                                ov0Var2.d(i2);
                            }
                        }
                    } else {
                        if (i == 0) {
                            p45Var = ii0Var3.e;
                        }
                        ov0Var = p45Var.e;
                        if (ov0Var.j) {
                            f = ii0Var3.W;
                            if (i == 1) {
                                i2 = (int) ((ov0Var.g / f) + 0.5f);
                            } else {
                                i2 = (int) ((f * ov0Var.g) + 0.5f);
                            }
                            ov0Var2.d(i2);
                        }
                    }
                }
            }
            if (ov0Var2.j) {
                int i5 = ov0Var2.g;
                tt0 tt0Var = this.i;
                tt0 tt0Var2 = this.h;
                if (i5 == i3) {
                    tt0Var2.d(iE);
                    tt0Var.d(iE2);
                    return;
                }
                float f2 = i == 0 ? this.b.d0 : this.b.e0;
                if (tt0VarH == tt0VarH2) {
                    iE = tt0VarH.g;
                    iE2 = tt0VarH2.g;
                    f2 = 0.5f;
                }
                tt0Var2.d((int) ((((iE2 - iE) - i5) * f2) + iE + 0.5f));
                tt0Var.d(tt0Var2.g + ov0Var2.g);
            }
        }
    }
}
