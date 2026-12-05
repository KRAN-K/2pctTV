package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class st0 {
    public ji0 a;
    public boolean b;
    public boolean c;
    public ji0 d;
    public ArrayList e;
    public yc3 f;
    public ht g;
    public ArrayList h;

    public final void a(tt0 tt0Var, int i, ArrayList arrayList, wn3 wn3Var) {
        p45 p45Var = tt0Var.d;
        wn3 wn3Var2 = p45Var.c;
        tt0 tt0Var2 = p45Var.i;
        tt0 tt0Var3 = p45Var.h;
        if (wn3Var2 == null) {
            ji0 ji0Var = this.a;
            if (p45Var == ji0Var.d || p45Var == ji0Var.e) {
                return;
            }
            if (wn3Var == null) {
                wn3Var = new wn3();
                wn3Var.a = null;
                wn3Var.b = new ArrayList();
                wn3Var.a = p45Var;
                arrayList.add(wn3Var);
            }
            p45Var.c = wn3Var;
            wn3Var.b.add(p45Var);
            ArrayList arrayList2 = tt0Var3.k;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ot0 ot0Var = (ot0) obj;
                if (ot0Var instanceof tt0) {
                    a((tt0) ot0Var, i, arrayList, wn3Var);
                }
            }
            ArrayList arrayList3 = tt0Var2.k;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                ot0 ot0Var2 = (ot0) obj2;
                if (ot0Var2 instanceof tt0) {
                    a((tt0) ot0Var2, i, arrayList, wn3Var);
                }
            }
            if (i == 1 && (p45Var instanceof px4)) {
                ArrayList arrayList4 = ((px4) p45Var).k.k;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList4.get(i5);
                    i5++;
                    ot0 ot0Var3 = (ot0) obj3;
                    if (ot0Var3 instanceof tt0) {
                        a((tt0) ot0Var3, i, arrayList, wn3Var);
                    }
                }
            }
            ArrayList arrayList5 = tt0Var3.l;
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList5.get(i6);
                i6++;
                a((tt0) obj4, i, arrayList, wn3Var);
            }
            ArrayList arrayList6 = tt0Var2.l;
            int size5 = arrayList6.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                a((tt0) obj5, i, arrayList, wn3Var);
            }
            if (i == 1 && (p45Var instanceof px4)) {
                ArrayList arrayList7 = ((px4) p45Var).k.l;
                int size6 = arrayList7.size();
                while (i2 < size6) {
                    Object obj6 = arrayList7.get(i2);
                    i2++;
                    a((tt0) obj6, i, arrayList, wn3Var);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01de  */
    /* JADX WARN: Code duplicated, block: B:114:0x0207  */
    /* JADX WARN: Code duplicated, block: B:116:0x020a  */
    /* JADX WARN: Code duplicated, block: B:117:0x021f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0224  */
    /* JADX WARN: Code duplicated, block: B:121:0x0228  */
    /* JADX WARN: Code duplicated, block: B:126:0x025f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0269  */
    /* JADX WARN: Code duplicated, block: B:134:0x029a  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x02a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:149:0x0306  */
    /* JADX WARN: Code duplicated, block: B:152:0x0311  */
    /* JADX WARN: Code duplicated, block: B:155:0x0324  */
    /* JADX WARN: Code duplicated, block: B:156:0x0337  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1 A[PHI: r0
  0x00d1: PHI (r0v22 int) = (r0v20 int), (r0v99 int) binds: [B:68:0x00c9, B:62:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x012c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0131  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
    /* JADX WARN: Code duplicated, block: B:87:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x014b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0182  */
    /* JADX WARN: Code duplicated, block: B:97:0x018c  */
    public final void b(ji0 ji0Var) {
        int i;
        int i2;
        int iQ;
        int iK;
        int i3;
        int iK2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f;
        int i16;
        int i17;
        ArrayList arrayList = ji0Var.q0;
        int[] iArr = ji0Var.p0;
        int size = arrayList.size();
        char c = 0;
        int i18 = 0;
        while (i18 < size) {
            Object obj = arrayList.get(i18);
            i18++;
            ii0 ii0Var = (ii0) obj;
            int[] iArr2 = ii0Var.p0;
            oh0[] oh0VarArr = ii0Var.Q;
            oh0 oh0Var = ii0Var.L;
            oh0 oh0Var2 = ii0Var.J;
            oh0 oh0Var3 = ii0Var.K;
            oh0 oh0Var4 = ii0Var.I;
            int i19 = iArr2[c];
            int i20 = iArr2[1];
            c = c;
            if (ii0Var.g0 == 8) {
                ii0Var.a = true;
            } else {
                float f2 = ii0Var.w;
                if (f2 < 1.0f && i19 == 3) {
                    ii0Var.r = 2;
                }
                float f3 = ii0Var.z;
                if (f3 < 1.0f && i20 == 3) {
                    ii0Var.s = 2;
                }
                if (ii0Var.W > 0.0f) {
                    if (i19 == 3) {
                        i17 = 2;
                        if (i20 == 2 || i20 == 1) {
                            i = 3;
                            ii0Var.r = 3;
                        } else {
                            i = 3;
                        }
                    } else {
                        i = 3;
                        i17 = 2;
                    }
                    if (i20 == i && (i19 == i17 || i19 == 1)) {
                        ii0Var.s = i;
                    } else if (i19 == i && i20 == i) {
                        if (ii0Var.r == 0) {
                            ii0Var.r = i;
                        }
                        if (ii0Var.s == 0) {
                            ii0Var.s = i;
                        }
                    }
                } else {
                    i = 3;
                }
                if (i19 == i && ii0Var.r == 1 && (oh0Var4.f == null || oh0Var3.f == null)) {
                    i19 = 2;
                }
                if (i20 == 3 && ii0Var.s == 1 && (oh0Var2.f == null || oh0Var.f == null)) {
                    i20 = 2;
                }
                hn1 hn1Var = ii0Var.d;
                hn1Var.d = i19;
                int i21 = ii0Var.r;
                hn1Var.a = i21;
                px4 px4Var = ii0Var.e;
                px4Var.d = i20;
                ArrayList arrayList2 = arrayList;
                int i22 = ii0Var.s;
                px4Var.a = i22;
                if (i19 == 4 || i19 == 1) {
                    if (i20 == 4) {
                        i2 = 1;
                    } else if (i20 != 1) {
                        i4 = 2;
                        if (i20 == 2) {
                            i2 = 1;
                        } else {
                            if (i19 != 3) {
                                i5 = i4;
                                i6 = i20;
                                i7 = 1;
                            } else if (i20 == i4 && i20 != 1) {
                                i5 = i4;
                                i8 = 3;
                                i6 = i20;
                                i7 = 1;
                                if (i6 != i8) {
                                    if (i19 == i5 && i19 != i7) {
                                        i12 = i8;
                                        i9 = i19;
                                        i10 = i5;
                                    } else if (i22 == i8) {
                                        if (i19 == i5) {
                                            f(i5, 0, i5, 0, ii0Var);
                                        }
                                        int iQ2 = ii0Var.q();
                                        f = ii0Var.W;
                                        if (ii0Var.X == -1) {
                                            f = 1.0f / f;
                                        }
                                        f(i7, iQ2, i7, (int) ((iQ2 * f) + 0.5f), ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    } else if (i22 == 1) {
                                        f(i19, 0, i5, 0, ii0Var);
                                        ii0Var.e.e.m = ii0Var.k();
                                    } else {
                                        i13 = i5;
                                        i14 = i19;
                                        if (i22 == 2) {
                                            i15 = iArr[1];
                                            if (i15 != i7 || i15 == 4) {
                                                f(i14, ii0Var.q(), i7, (int) ((f3 * ji0Var.k()) + 0.5f), ii0Var);
                                                ii0Var.d.e.d(ii0Var.q());
                                                ii0Var.e.e.d(ii0Var.k());
                                                ii0Var.a = true;
                                            } else {
                                                i9 = i14;
                                                i10 = i13;
                                                i12 = 3;
                                            }
                                        } else {
                                            i9 = i14;
                                            if (oh0VarArr[2].f != null || oh0VarArr[3].f == null) {
                                                f(i13, 0, i6, 0, ii0Var);
                                                ii0Var.d.e.d(ii0Var.q());
                                                ii0Var.e.e.d(ii0Var.k());
                                                ii0Var.a = true;
                                            } else {
                                                i10 = i13;
                                            }
                                        }
                                    }
                                    i7 = i7;
                                    i11 = 1;
                                    if (i9 == i12 && i6 == i12) {
                                        if (i21 != i11 || i22 == i11) {
                                            f(i10, 0, i10, 0, ii0Var);
                                            ii0Var.d.e.m = ii0Var.q();
                                            ii0Var.e.e.m = ii0Var.k();
                                        } else if (i22 == 2 && i21 == 2 && iArr[c] == i7 && iArr[i11] == i7) {
                                            f(i7, (int) ((f2 * ji0Var.q()) + 0.5f), i7, (int) ((f3 * ji0Var.k()) + 0.5f), ii0Var);
                                            ii0Var.d.e.d(ii0Var.q());
                                            ii0Var.e.e.d(ii0Var.k());
                                            ii0Var.a = true;
                                        }
                                    }
                                } else {
                                    i9 = i19;
                                    i10 = i5;
                                }
                                i11 = 1;
                                i12 = 3;
                                if (i9 == i12) {
                                    if (i21 != i11) {
                                        f(i10, 0, i10, 0, ii0Var);
                                        ii0Var.d.e.m = ii0Var.q();
                                        ii0Var.e.e.m = ii0Var.k();
                                    } else {
                                        f(i10, 0, i10, 0, ii0Var);
                                        ii0Var.d.e.m = ii0Var.q();
                                        ii0Var.e.e.m = ii0Var.k();
                                    }
                                }
                            } else if (i21 == 3) {
                                if (i20 == i4) {
                                    f(i4, 0, i4, 0, ii0Var);
                                }
                                int iK3 = ii0Var.k();
                                f(1, (int) ((iK3 * ii0Var.W) + 0.5f), 1, iK3, ii0Var);
                                ii0Var.d.e.d(ii0Var.q());
                                ii0Var.e.e.d(ii0Var.k());
                                ii0Var.a = true;
                            } else {
                                i5 = i4;
                                if (i21 == 1) {
                                    f(i5, 0, i20, 0, ii0Var);
                                    ii0Var.d.e.m = ii0Var.q();
                                } else if (i21 == 2) {
                                    i16 = iArr[c];
                                    if (i16 != 1 || i16 == 4) {
                                        f(1, (int) ((f2 * ji0Var.q()) + 0.5f), i20, ii0Var.k(), ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    } else {
                                        i6 = i20;
                                        i7 = 1;
                                    }
                                } else {
                                    i6 = i20;
                                    i7 = 1;
                                    if (oh0VarArr[c].f != null || oh0VarArr[1].f == null) {
                                        f(i5, 0, i6, 0, ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    }
                                }
                            }
                            i8 = 3;
                            if (i6 != i8) {
                                i9 = i19;
                                i10 = i5;
                            } else if (i19 == i5) {
                                if (i22 == i8) {
                                    if (i19 == i5) {
                                        f(i5, 0, i5, 0, ii0Var);
                                    }
                                    int iQ3 = ii0Var.q();
                                    f = ii0Var.W;
                                    if (ii0Var.X == -1) {
                                        f = 1.0f / f;
                                    }
                                    f(i7, iQ3, i7, (int) ((iQ3 * f) + 0.5f), ii0Var);
                                    ii0Var.d.e.d(ii0Var.q());
                                    ii0Var.e.e.d(ii0Var.k());
                                    ii0Var.a = true;
                                } else if (i22 == 1) {
                                    f(i19, 0, i5, 0, ii0Var);
                                    ii0Var.e.e.m = ii0Var.k();
                                } else {
                                    i13 = i5;
                                    i14 = i19;
                                    if (i22 == 2) {
                                        i15 = iArr[1];
                                        if (i15 != i7) {
                                        }
                                        f(i14, ii0Var.q(), i7, (int) ((f3 * ji0Var.k()) + 0.5f), ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    } else {
                                        i9 = i14;
                                        if (oh0VarArr[2].f != null) {
                                        }
                                        f(i13, 0, i6, 0, ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    }
                                }
                            } else if (i22 == i8) {
                                if (i19 == i5) {
                                    f(i5, 0, i5, 0, ii0Var);
                                }
                                int iQ4 = ii0Var.q();
                                f = ii0Var.W;
                                if (ii0Var.X == -1) {
                                    f = 1.0f / f;
                                }
                                f(i7, iQ4, i7, (int) ((iQ4 * f) + 0.5f), ii0Var);
                                ii0Var.d.e.d(ii0Var.q());
                                ii0Var.e.e.d(ii0Var.k());
                                ii0Var.a = true;
                            } else if (i22 == 1) {
                                f(i19, 0, i5, 0, ii0Var);
                                ii0Var.e.e.m = ii0Var.k();
                            } else {
                                i13 = i5;
                                i14 = i19;
                                if (i22 == 2) {
                                    i15 = iArr[1];
                                    if (i15 != i7) {
                                    }
                                    f(i14, ii0Var.q(), i7, (int) ((f3 * ji0Var.k()) + 0.5f), ii0Var);
                                    ii0Var.d.e.d(ii0Var.q());
                                    ii0Var.e.e.d(ii0Var.k());
                                    ii0Var.a = true;
                                } else {
                                    i9 = i14;
                                    if (oh0VarArr[2].f != null) {
                                    }
                                    f(i13, 0, i6, 0, ii0Var);
                                    ii0Var.d.e.d(ii0Var.q());
                                    ii0Var.e.e.d(ii0Var.k());
                                    ii0Var.a = true;
                                }
                            }
                            i11 = 1;
                            i12 = 3;
                            if (i9 == i12) {
                                if (i21 != i11) {
                                    f(i10, 0, i10, 0, ii0Var);
                                    ii0Var.d.e.m = ii0Var.q();
                                    ii0Var.e.e.m = ii0Var.k();
                                } else {
                                    f(i10, 0, i10, 0, ii0Var);
                                    ii0Var.d.e.m = ii0Var.q();
                                    ii0Var.e.e.m = ii0Var.k();
                                }
                            }
                        }
                    } else {
                        i2 = 1;
                    }
                    iQ = ii0Var.q();
                    if (i19 == 4) {
                        iQ = (ji0Var.q() - oh0Var4.g) - oh0Var3.g;
                        i19 = i2;
                    }
                    iK = ii0Var.k();
                    if (i20 == 4) {
                        i3 = i2;
                        iK2 = (ji0Var.k() - oh0Var2.g) - oh0Var.g;
                    } else {
                        i3 = i20;
                        iK2 = iK;
                    }
                    f(i19, iQ, i3, iK2, ii0Var);
                    ii0Var.d.e.d(ii0Var.q());
                    ii0Var.e.e.d(ii0Var.k());
                    ii0Var.a = true;
                } else {
                    i4 = 2;
                    if (i19 == 2) {
                        if (i20 == 4) {
                            i2 = 1;
                        } else if (i20 != 1) {
                            i4 = 2;
                            if (i20 == 2) {
                                i2 = 1;
                            } else {
                                if (i19 != 3) {
                                    if (i20 == i4) {
                                    }
                                    if (i21 == 3) {
                                        if (i20 == i4) {
                                            f(i4, 0, i4, 0, ii0Var);
                                        }
                                        int iK4 = ii0Var.k();
                                        f(1, (int) ((iK4 * ii0Var.W) + 0.5f), 1, iK4, ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    } else {
                                        i5 = i4;
                                        if (i21 == 1) {
                                            f(i5, 0, i20, 0, ii0Var);
                                            ii0Var.d.e.m = ii0Var.q();
                                        } else if (i21 == 2) {
                                            i16 = iArr[c];
                                            if (i16 != 1) {
                                            }
                                            f(1, (int) ((f2 * ji0Var.q()) + 0.5f), i20, ii0Var.k(), ii0Var);
                                            ii0Var.d.e.d(ii0Var.q());
                                            ii0Var.e.e.d(ii0Var.k());
                                            ii0Var.a = true;
                                        } else {
                                            i6 = i20;
                                            i7 = 1;
                                            if (oh0VarArr[c].f != null) {
                                            }
                                            f(i5, 0, i6, 0, ii0Var);
                                            ii0Var.d.e.d(ii0Var.q());
                                            ii0Var.e.e.d(ii0Var.k());
                                            ii0Var.a = true;
                                        }
                                    }
                                } else {
                                    i5 = i4;
                                    i6 = i20;
                                    i7 = 1;
                                }
                                i8 = 3;
                                if (i6 != i8) {
                                    i9 = i19;
                                    i10 = i5;
                                } else if (i19 == i5) {
                                    if (i22 == i8) {
                                        if (i19 == i5) {
                                            f(i5, 0, i5, 0, ii0Var);
                                        }
                                        int iQ5 = ii0Var.q();
                                        f = ii0Var.W;
                                        if (ii0Var.X == -1) {
                                            f = 1.0f / f;
                                        }
                                        f(i7, iQ5, i7, (int) ((iQ5 * f) + 0.5f), ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    } else if (i22 == 1) {
                                        f(i19, 0, i5, 0, ii0Var);
                                        ii0Var.e.e.m = ii0Var.k();
                                    } else {
                                        i13 = i5;
                                        i14 = i19;
                                        if (i22 == 2) {
                                            i15 = iArr[1];
                                            if (i15 != i7) {
                                            }
                                            f(i14, ii0Var.q(), i7, (int) ((f3 * ji0Var.k()) + 0.5f), ii0Var);
                                            ii0Var.d.e.d(ii0Var.q());
                                            ii0Var.e.e.d(ii0Var.k());
                                            ii0Var.a = true;
                                        } else {
                                            i9 = i14;
                                            if (oh0VarArr[2].f != null) {
                                            }
                                            f(i13, 0, i6, 0, ii0Var);
                                            ii0Var.d.e.d(ii0Var.q());
                                            ii0Var.e.e.d(ii0Var.k());
                                            ii0Var.a = true;
                                        }
                                    }
                                } else if (i22 == i8) {
                                    if (i19 == i5) {
                                        f(i5, 0, i5, 0, ii0Var);
                                    }
                                    int iQ6 = ii0Var.q();
                                    f = ii0Var.W;
                                    if (ii0Var.X == -1) {
                                        f = 1.0f / f;
                                    }
                                    f(i7, iQ6, i7, (int) ((iQ6 * f) + 0.5f), ii0Var);
                                    ii0Var.d.e.d(ii0Var.q());
                                    ii0Var.e.e.d(ii0Var.k());
                                    ii0Var.a = true;
                                } else if (i22 == 1) {
                                    f(i19, 0, i5, 0, ii0Var);
                                    ii0Var.e.e.m = ii0Var.k();
                                } else {
                                    i13 = i5;
                                    i14 = i19;
                                    if (i22 == 2) {
                                        i15 = iArr[1];
                                        if (i15 != i7) {
                                        }
                                        f(i14, ii0Var.q(), i7, (int) ((f3 * ji0Var.k()) + 0.5f), ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    } else {
                                        i9 = i14;
                                        if (oh0VarArr[2].f != null) {
                                        }
                                        f(i13, 0, i6, 0, ii0Var);
                                        ii0Var.d.e.d(ii0Var.q());
                                        ii0Var.e.e.d(ii0Var.k());
                                        ii0Var.a = true;
                                    }
                                }
                                i11 = 1;
                                i12 = 3;
                                if (i9 == i12) {
                                    if (i21 != i11) {
                                        f(i10, 0, i10, 0, ii0Var);
                                        ii0Var.d.e.m = ii0Var.q();
                                        ii0Var.e.e.m = ii0Var.k();
                                    } else {
                                        f(i10, 0, i10, 0, ii0Var);
                                        ii0Var.d.e.m = ii0Var.q();
                                        ii0Var.e.e.m = ii0Var.k();
                                    }
                                }
                            }
                        } else {
                            i2 = 1;
                        }
                        iQ = ii0Var.q();
                        if (i19 == 4) {
                            iQ = (ji0Var.q() - oh0Var4.g) - oh0Var3.g;
                            i19 = i2;
                        }
                        iK = ii0Var.k();
                        if (i20 == 4) {
                            i3 = i2;
                            iK2 = (ji0Var.k() - oh0Var2.g) - oh0Var.g;
                        } else {
                            i3 = i20;
                            iK2 = iK;
                        }
                        f(i19, iQ, i3, iK2, ii0Var);
                        ii0Var.d.e.d(ii0Var.q());
                        ii0Var.e.e.d(ii0Var.k());
                        ii0Var.a = true;
                    } else {
                        if (i19 != 3) {
                            if (i20 == i4) {
                            }
                            if (i21 == 3) {
                                if (i20 == i4) {
                                    f(i4, 0, i4, 0, ii0Var);
                                }
                                int iK5 = ii0Var.k();
                                f(1, (int) ((iK5 * ii0Var.W) + 0.5f), 1, iK5, ii0Var);
                                ii0Var.d.e.d(ii0Var.q());
                                ii0Var.e.e.d(ii0Var.k());
                                ii0Var.a = true;
                            } else {
                                i5 = i4;
                                if (i21 == 1) {
                                    f(i5, 0, i20, 0, ii0Var);
                                    ii0Var.d.e.m = ii0Var.q();
                                } else if (i21 == 2) {
                                    i16 = iArr[c];
                                    if (i16 != 1) {
                                    }
                                    f(1, (int) ((f2 * ji0Var.q()) + 0.5f), i20, ii0Var.k(), ii0Var);
                                    ii0Var.d.e.d(ii0Var.q());
                                    ii0Var.e.e.d(ii0Var.k());
                                    ii0Var.a = true;
                                } else {
                                    i6 = i20;
                                    i7 = 1;
                                    if (oh0VarArr[c].f != null) {
                                    }
                                    f(i5, 0, i6, 0, ii0Var);
                                    ii0Var.d.e.d(ii0Var.q());
                                    ii0Var.e.e.d(ii0Var.k());
                                    ii0Var.a = true;
                                }
                            }
                        } else {
                            i5 = i4;
                            i6 = i20;
                            i7 = 1;
                        }
                        i8 = 3;
                        if (i6 != i8) {
                            i9 = i19;
                            i10 = i5;
                        } else if (i19 == i5) {
                            if (i22 == i8) {
                                if (i19 == i5) {
                                    f(i5, 0, i5, 0, ii0Var);
                                }
                                int iQ7 = ii0Var.q();
                                f = ii0Var.W;
                                if (ii0Var.X == -1) {
                                    f = 1.0f / f;
                                }
                                f(i7, iQ7, i7, (int) ((iQ7 * f) + 0.5f), ii0Var);
                                ii0Var.d.e.d(ii0Var.q());
                                ii0Var.e.e.d(ii0Var.k());
                                ii0Var.a = true;
                            } else if (i22 == 1) {
                                f(i19, 0, i5, 0, ii0Var);
                                ii0Var.e.e.m = ii0Var.k();
                            } else {
                                i13 = i5;
                                i14 = i19;
                                if (i22 == 2) {
                                    i15 = iArr[1];
                                    if (i15 != i7) {
                                    }
                                    f(i14, ii0Var.q(), i7, (int) ((f3 * ji0Var.k()) + 0.5f), ii0Var);
                                    ii0Var.d.e.d(ii0Var.q());
                                    ii0Var.e.e.d(ii0Var.k());
                                    ii0Var.a = true;
                                } else {
                                    i9 = i14;
                                    if (oh0VarArr[2].f != null) {
                                    }
                                    f(i13, 0, i6, 0, ii0Var);
                                    ii0Var.d.e.d(ii0Var.q());
                                    ii0Var.e.e.d(ii0Var.k());
                                    ii0Var.a = true;
                                }
                            }
                        } else if (i22 == i8) {
                            if (i19 == i5) {
                                f(i5, 0, i5, 0, ii0Var);
                            }
                            int iQ8 = ii0Var.q();
                            f = ii0Var.W;
                            if (ii0Var.X == -1) {
                                f = 1.0f / f;
                            }
                            f(i7, iQ8, i7, (int) ((iQ8 * f) + 0.5f), ii0Var);
                            ii0Var.d.e.d(ii0Var.q());
                            ii0Var.e.e.d(ii0Var.k());
                            ii0Var.a = true;
                        } else if (i22 == 1) {
                            f(i19, 0, i5, 0, ii0Var);
                            ii0Var.e.e.m = ii0Var.k();
                        } else {
                            i13 = i5;
                            i14 = i19;
                            if (i22 == 2) {
                                i15 = iArr[1];
                                if (i15 != i7) {
                                }
                                f(i14, ii0Var.q(), i7, (int) ((f3 * ji0Var.k()) + 0.5f), ii0Var);
                                ii0Var.d.e.d(ii0Var.q());
                                ii0Var.e.e.d(ii0Var.k());
                                ii0Var.a = true;
                            } else {
                                i9 = i14;
                                if (oh0VarArr[2].f != null) {
                                }
                                f(i13, 0, i6, 0, ii0Var);
                                ii0Var.d.e.d(ii0Var.q());
                                ii0Var.e.e.d(ii0Var.k());
                                ii0Var.a = true;
                            }
                        }
                        i11 = 1;
                        i12 = 3;
                        if (i9 == i12) {
                            if (i21 != i11) {
                                f(i10, 0, i10, 0, ii0Var);
                                ii0Var.d.e.m = ii0Var.q();
                                ii0Var.e.e.m = ii0Var.k();
                            } else {
                                f(i10, 0, i10, 0, ii0Var);
                                ii0Var.d.e.m = ii0Var.q();
                                ii0Var.e.e.m = ii0Var.k();
                            }
                        }
                    }
                }
                arrayList = arrayList2;
            }
        }
    }

    public final void c() {
        ji0 ji0Var = this.a;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.e;
        arrayList2.clear();
        ji0 ji0Var2 = this.d;
        ji0Var2.d.f();
        ji0Var2.e.f();
        arrayList2.add(ji0Var2.d);
        arrayList2.add(ji0Var2.e);
        ArrayList arrayList3 = ji0Var2.q0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ii0 ii0Var = (ii0) obj;
            if (ii0Var instanceof fj1) {
                gj1 gj1Var = new gj1(ii0Var);
                ii0Var.d.f();
                ii0Var.e.f();
                gj1Var.f = ((fj1) ii0Var).u0;
                arrayList2.add(gj1Var);
            } else {
                if (ii0Var.x()) {
                    if (ii0Var.b == null) {
                        ii0Var.b = new r70(ii0Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(ii0Var.b);
                } else {
                    arrayList2.add(ii0Var.d);
                }
                if (ii0Var.y()) {
                    if (ii0Var.c == null) {
                        ii0Var.c = new r70(ii0Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(ii0Var.c);
                } else {
                    arrayList2.add(ii0Var.e);
                }
                if (ii0Var instanceof xk1) {
                    arrayList2.add(new wk1(ii0Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            ((p45) obj2).f();
        }
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            p45 p45Var = (p45) obj3;
            if (p45Var.b != ji0Var2) {
                p45Var.d();
            }
        }
        arrayList.clear();
        e(ji0Var.d, 0, arrayList);
        e(ji0Var.e, 1, arrayList);
        this.b = false;
    }

    public final int d(ji0 ji0Var, int i) {
        ArrayList arrayList;
        int i2;
        long j;
        float f;
        long j2;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        long j3 = 0;
        int i3 = 0;
        long jMax = 0;
        while (i3 < size) {
            p45 p45Var = ((wn3) arrayList2.get(i3)).a;
            if (!(p45Var instanceof r70) ? !(i != 0 ? (p45Var instanceof px4) : (p45Var instanceof hn1)) : ((r70) p45Var).f != i) {
                tt0 tt0Var = (i == 0 ? ji0Var.d : ji0Var.e).h;
                tt0 tt0Var2 = (i == 0 ? ji0Var.d : ji0Var.e).i;
                tt0 tt0Var3 = p45Var.h;
                tt0 tt0Var4 = p45Var.i;
                boolean zContains = tt0Var3.l.contains(tt0Var);
                boolean zContains2 = tt0Var4.l.contains(tt0Var2);
                long j4 = p45Var.j();
                if (zContains && zContains2) {
                    long jB = wn3.b(tt0Var3, j3);
                    long jA = wn3.a(tt0Var4, j3);
                    long j5 = jB - j4;
                    int i4 = tt0Var4.f;
                    arrayList = arrayList2;
                    i2 = size;
                    if (j5 >= (-i4)) {
                        j5 += (long) i4;
                    }
                    long j6 = tt0Var3.f;
                    long j7 = ((-jA) - j4) - j6;
                    if (j7 >= j6) {
                        j7 -= j6;
                    }
                    ii0 ii0Var = p45Var.b;
                    if (i == 0) {
                        f = ii0Var.d0;
                    } else if (i == 1) {
                        f = ii0Var.e0;
                    } else {
                        ii0Var.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j2 = (long) ((j5 / (1.0f - f)) + (j7 / f));
                    } else {
                        j2 = 0;
                    }
                    float f2 = j2;
                    j = (((long) tt0Var3.f) + ((((long) ((f2 * f) + 0.5f)) + j4) + ((long) sc0.b(1.0f, f, f2, 0.5f)))) - ((long) tt0Var4.f);
                } else {
                    arrayList = arrayList2;
                    i2 = size;
                    if (zContains) {
                        j = Math.max(wn3.b(tt0Var3, tt0Var3.f), ((long) tt0Var3.f) + j4);
                    } else if (zContains2) {
                        j = Math.max(-wn3.a(tt0Var4, tt0Var4.f), ((long) (-tt0Var4.f)) + j4);
                    } else {
                        j = (p45Var.j() + ((long) tt0Var3.f)) - ((long) tt0Var4.f);
                    }
                }
            } else {
                arrayList = arrayList2;
                i2 = size;
                j = j3;
            }
            jMax = Math.max(jMax, j);
            i3++;
            arrayList2 = arrayList;
            size = i2;
            j3 = 0;
        }
        return (int) jMax;
    }

    public final void e(p45 p45Var, int i, ArrayList arrayList) {
        tt0 tt0Var = p45Var.h;
        tt0 tt0Var2 = p45Var.i;
        ArrayList arrayList2 = tt0Var.k;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            ot0 ot0Var = (ot0) obj;
            if (ot0Var instanceof tt0) {
                a((tt0) ot0Var, i, arrayList, null);
            } else if (ot0Var instanceof p45) {
                a(((p45) ot0Var).h, i, arrayList, null);
            }
        }
        ArrayList arrayList3 = tt0Var2.k;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            ot0 ot0Var2 = (ot0) obj2;
            if (ot0Var2 instanceof tt0) {
                a((tt0) ot0Var2, i, arrayList, null);
            } else if (ot0Var2 instanceof p45) {
                a(((p45) ot0Var2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            ArrayList arrayList4 = ((px4) p45Var).k.k;
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj3 = arrayList4.get(i2);
                i2++;
                ot0 ot0Var3 = (ot0) obj3;
                if (ot0Var3 instanceof tt0) {
                    a((tt0) ot0Var3, i, arrayList, null);
                }
            }
        }
    }

    public final void f(int i, int i2, int i3, int i4, ii0 ii0Var) {
        ht htVar = this.g;
        htVar.a = i;
        htVar.b = i3;
        htVar.c = i2;
        htVar.d = i4;
        this.f.d(ii0Var, htVar);
        ii0Var.O(htVar.e);
        ii0Var.L(htVar.f);
        ii0Var.E = htVar.h;
        ii0Var.I(htVar.g);
    }

    public final void g() {
        ft ftVar;
        st0 st0Var = this;
        ArrayList arrayList = st0Var.a.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ii0 ii0Var = (ii0) arrayList.get(i);
            if (!ii0Var.a) {
                int[] iArr = ii0Var.p0;
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = ii0Var.r;
                int i6 = ii0Var.s;
                boolean z = i3 == 2 || (i3 == 3 && i5 == 1);
                boolean z2 = i4 == 2 || (i4 == 3 && i6 == 1);
                ov0 ov0Var = ii0Var.d.e;
                boolean z3 = ov0Var.j;
                ov0 ov0Var2 = ii0Var.e.e;
                boolean z4 = ov0Var2.j;
                boolean z5 = z;
                if (z3 && z4) {
                    st0Var.f(1, ov0Var.g, 1, ov0Var2.g, ii0Var);
                    ii0Var.a = true;
                } else if (z3 && z2) {
                    f(1, ov0Var.g, 2, ov0Var2.g, ii0Var);
                    if (i4 == 3) {
                        ii0Var.e.e.m = ii0Var.k();
                    } else {
                        ii0Var.e.e.d(ii0Var.k());
                        ii0Var.a = true;
                    }
                } else if (z4 && z5) {
                    f(2, ov0Var.g, 1, ov0Var2.g, ii0Var);
                    if (i3 == 3) {
                        ii0Var.d.e.m = ii0Var.q();
                    } else {
                        ii0Var.d.e.d(ii0Var.q());
                        ii0Var.a = true;
                    }
                }
                if (ii0Var.a && (ftVar = ii0Var.e.l) != null) {
                    ftVar.d(ii0Var.a0);
                }
                st0Var = this;
            }
            i = i2;
        }
    }
}
