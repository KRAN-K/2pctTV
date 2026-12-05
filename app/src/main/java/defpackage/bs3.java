package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bs3 {
    /* JADX WARN: Code duplicated, block: B:188:0x0292  */
    /* JADX WARN: Code duplicated, block: B:205:0x02db  */
    /* JADX WARN: Code duplicated, block: B:207:0x02de  */
    /* JADX WARN: Code duplicated, block: B:209:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:232:0x0376  */
    /* JADX WARN: Code duplicated, block: B:234:0x0392  */
    /* JADX WARN: Code duplicated, block: B:236:0x0397  */
    /* JADX WARN: Code duplicated, block: B:240:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:251:0x042b  */
    /* JADX WARN: Code duplicated, block: B:406:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:409:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:410:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:413:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:414:0x06be  */
    /* JADX WARN: Code duplicated, block: B:416:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:418:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:421:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:423:0x06d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:433:0x06f2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x0114  */
    public static void a(ji0 ji0Var, p32 p32Var, ArrayList arrayList, int i) {
        int i2;
        q70[] q70VarArr;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        int i5;
        ii0 ii0Var;
        p32 p32Var2;
        ox3 ox3Var;
        oh0 oh0Var;
        ox3 ox3Var2;
        ii0 ii0Var2;
        int i6;
        oh0 oh0Var2;
        ox3 ox3Var3;
        ii0 ii0Var3;
        int i7;
        oh0[] oh0VarArr;
        int i8;
        oh0 oh0Var3;
        oh0 oh0Var4;
        ox3 ox3Var4;
        oh0 oh0Var5;
        ox3 ox3Var5;
        int size;
        ArrayList arrayList2;
        int i9;
        float f;
        ox3 ox3Var6;
        ox3 ox3Var7;
        ox3 ox3Var8;
        ox3 ox3Var9;
        ug ugVarL;
        float f2;
        oh0 oh0Var6;
        ii0 ii0Var4;
        int i10;
        int i11;
        ii0 ii0Var5;
        ji0 ji0Var2 = ji0Var;
        if (i == 0) {
            i2 = ji0Var2.z0;
            q70VarArr = ji0Var2.C0;
            i3 = 0;
        } else {
            i2 = ji0Var2.A0;
            q70VarArr = ji0Var2.B0;
            i3 = 2;
        }
        int i12 = i2;
        q70[] q70VarArr2 = q70VarArr;
        int i13 = 0;
        while (i13 < i12) {
            q70 q70Var = q70VarArr2[i13];
            boolean z4 = q70Var.q;
            ii0 ii0Var6 = q70Var.a;
            oh0[] oh0VarArr2 = ii0Var6.Q;
            int i14 = 3;
            int i15 = 8;
            float f3 = 0.0f;
            if (z4) {
                i4 = i13;
            } else {
                int i16 = q70Var.l;
                int i17 = i16 * 2;
                ii0 ii0Var7 = ii0Var6;
                ii0 ii0Var8 = ii0Var7;
                boolean z5 = false;
                while (!z5) {
                    q70Var.i++;
                    ii0[] ii0VarArr = ii0Var7.m0;
                    oh0[] oh0VarArr3 = ii0Var7.Q;
                    ii0VarArr[i16] = null;
                    ii0Var7.l0[i16] = null;
                    if (ii0Var7.g0 != i15) {
                        ii0Var7.j(i16);
                        oh0VarArr3[i17].e();
                        int i18 = i17 + 1;
                        oh0VarArr3[i18].e();
                        oh0VarArr3[i17].e();
                        oh0VarArr3[i18].e();
                        if (q70Var.b == null) {
                            q70Var.b = ii0Var7;
                        }
                        q70Var.d = ii0Var7;
                        int i19 = ii0Var7.p0[i16];
                        if (i19 == i14) {
                            int i20 = ii0Var7.t[i16];
                            if (i20 == 0 || i20 == i14 || i20 == 2) {
                                q70Var.j++;
                                float f4 = ii0Var7.k0[i16];
                                if (f4 > 0.0f) {
                                    q70Var.k += f4;
                                }
                                i11 = i16;
                                if (ii0Var7.g0 != 8 && i19 == 3 && (i20 == 0 || i20 == 3)) {
                                    if (f4 < 0.0f) {
                                        q70Var.n = true;
                                    } else {
                                        q70Var.o = true;
                                    }
                                    if (q70Var.h == null) {
                                        q70Var.h = new ArrayList();
                                    }
                                    q70Var.h.add(ii0Var7);
                                }
                                if (q70Var.f == null) {
                                    q70Var.f = ii0Var7;
                                }
                                ii0 ii0Var9 = q70Var.g;
                                if (ii0Var9 != null) {
                                    ii0Var9.l0[i11] = ii0Var7;
                                }
                                q70Var.g = ii0Var7;
                            } else {
                                i13 = i13;
                                i11 = i16;
                            }
                            if (i11 == 0) {
                                if (ii0Var7.r == 0 && ii0Var7.u == 0) {
                                    int i21 = ii0Var7.v;
                                }
                            } else if (ii0Var7.s == 0 && ii0Var7.x == 0) {
                                int i22 = ii0Var7.y;
                            }
                        } else {
                            i13 = i13;
                            i11 = i16;
                        }
                    } else {
                        i13 = i13;
                        i11 = i16;
                    }
                    ii0 ii0Var10 = ii0Var8;
                    if (ii0Var10 != ii0Var7) {
                        ii0Var10.m0[i11] = ii0Var7;
                    }
                    oh0 oh0Var7 = oh0VarArr3[i17 + 1].f;
                    if (oh0Var7 != null) {
                        ii0Var5 = oh0Var7.d;
                        oh0 oh0Var8 = ii0Var5.Q[i17].f;
                        if (oh0Var8 == null || oh0Var8.d != ii0Var7) {
                            ii0Var5 = null;
                        }
                    } else {
                        ii0Var5 = null;
                    }
                    if (ii0Var5 == null) {
                        ii0Var5 = ii0Var7;
                        z5 = true;
                    }
                    ii0Var8 = ii0Var7;
                    i16 = i11;
                    i14 = 3;
                    i15 = 8;
                    ii0Var7 = ii0Var5;
                    i13 = i13;
                }
                i4 = i13;
                int i23 = i16;
                ii0 ii0Var11 = q70Var.b;
                if (ii0Var11 != null) {
                    ii0Var11.Q[i17].e();
                }
                ii0 ii0Var12 = q70Var.d;
                if (ii0Var12 != null) {
                    ii0Var12.Q[i17 + 1].e();
                }
                q70Var.c = ii0Var7;
                if (i23 == 0 && q70Var.m) {
                    q70Var.e = ii0Var7;
                } else {
                    q70Var.e = ii0Var6;
                }
                q70Var.p = q70Var.o && q70Var.n;
            }
            q70Var.q = true;
            if (arrayList == 0 || arrayList.contains(ii0Var6)) {
                ii0 ii0Var13 = q70Var.c;
                ii0 ii0Var14 = q70Var.b;
                ii0 ii0Var15 = q70Var.d;
                ii0 ii0Var16 = q70Var.e;
                float f5 = q70Var.k;
                int[] iArr = ji0Var2.p0;
                oh0[] oh0VarArr4 = ji0Var2.Q;
                boolean z6 = iArr[i] == 2;
                if (i == 0) {
                    int i24 = ii0Var16.i0;
                    boolean z7 = i24 == 0;
                    boolean z8 = i24 == 1;
                    z = i24 == 2;
                    z3 = z8;
                    z2 = z7;
                } else {
                    int i25 = ii0Var16.j0;
                    boolean z9 = i25 == 0;
                    boolean z10 = i25 == 1;
                    z = i25 == 2;
                    z2 = z9;
                    z3 = z10;
                }
                boolean z11 = false;
                while (!z11) {
                    oh0[] oh0VarArr5 = ii0Var6.Q;
                    int[] iArr2 = ii0Var6.p0;
                    oh0 oh0Var9 = oh0VarArr5[i3];
                    int i26 = z ? 1 : 4;
                    int iE = oh0Var9.e();
                    boolean z12 = z6;
                    boolean z13 = z;
                    boolean z14 = iArr2[i] == 3 && ii0Var6.t[i] == 0;
                    oh0 oh0Var10 = oh0Var9.f;
                    if (oh0Var10 != null && ii0Var6 != ii0Var6) {
                        iE = oh0Var10.e() + iE;
                    }
                    int i27 = iE;
                    if (z13 && ii0Var6 != ii0Var6 && ii0Var6 != ii0Var14) {
                        i26 = 8;
                    }
                    ii0 ii0Var17 = ii0Var6;
                    oh0 oh0Var11 = oh0Var9.f;
                    if (oh0Var11 != null) {
                        if (ii0Var6 == ii0Var14) {
                            p32Var.f(oh0Var9.i, oh0Var11.i, i27, 6);
                        } else {
                            p32Var.f(oh0Var9.i, oh0Var11.i, i27, 8);
                        }
                        if (z14 && !z13) {
                            i26 = 5;
                        }
                        p32Var.e(oh0Var9.i, oh0Var9.f.i, i27, (ii0Var6 == ii0Var14 && z13 && ii0Var6.S[i]) ? 5 : i26);
                    }
                    if (z12) {
                        if (ii0Var6.g0 == 8 || iArr2[i] != 3) {
                            i10 = 0;
                        } else {
                            i10 = 0;
                            p32Var.f(oh0VarArr5[i3 + 1].i, oh0VarArr5[i3].i, 0, 5);
                        }
                        p32Var.f(oh0VarArr5[i3].i, oh0VarArr4[i3].i, i10, 8);
                    }
                    oh0 oh0Var12 = oh0VarArr5[i3 + 1].f;
                    if (oh0Var12 != null) {
                        ii0Var4 = oh0Var12.d;
                        oh0 oh0Var13 = ii0Var4.Q[i3].f;
                        if (oh0Var13 == null || oh0Var13.d != ii0Var6) {
                            ii0Var4 = null;
                        }
                    } else {
                        ii0Var4 = null;
                    }
                    if (ii0Var4 != null) {
                        ii0Var6 = ii0Var4;
                    } else {
                        z11 = true;
                    }
                    ii0Var6 = ii0Var17;
                    z6 = z12;
                    z = z13;
                }
                boolean z15 = z6;
                boolean z16 = z;
                if (ii0Var15 != null) {
                    int i28 = i3 + 1;
                    if (ii0Var13.Q[i28].f != null) {
                        oh0 oh0Var14 = ii0Var15.Q[i28];
                        if (ii0Var15.p0[i] == 3 && ii0Var15.t[i] == 0 && !z16) {
                            oh0 oh0Var15 = oh0Var14.f;
                            if (oh0Var15.d == ji0Var2) {
                                p32Var.e(oh0Var14.i, oh0Var15.i, -oh0Var14.e(), 5);
                            } else if (z16) {
                                oh0Var6 = oh0Var14.f;
                                if (oh0Var6.d == ji0Var2) {
                                    p32Var.e(oh0Var14.i, oh0Var6.i, -oh0Var14.e(), 4);
                                }
                            }
                        } else if (z16) {
                            oh0Var6 = oh0Var14.f;
                            if (oh0Var6.d == ji0Var2) {
                                p32Var.e(oh0Var14.i, oh0Var6.i, -oh0Var14.e(), 4);
                            }
                        }
                        p32Var.g(oh0Var14.i, ii0Var13.Q[i28].f.i, -oh0Var14.e(), 6);
                    }
                }
                if (z15) {
                    int i29 = i3 + 1;
                    ox3 ox3Var10 = oh0VarArr4[i29].i;
                    oh0 oh0Var16 = ii0Var13.Q[i29];
                    p32Var.f(ox3Var10, oh0Var16.i, oh0Var16.e(), 8);
                }
                ArrayList arrayList3 = q70Var.h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (q70Var.n && !q70Var.p) {
                        f5 = q70Var.j;
                    }
                    ii0 ii0Var18 = null;
                    float f6 = 0.0f;
                    int i30 = 0;
                    while (i30 < size) {
                        ii0 ii0Var19 = (ii0) arrayList3.get(i30);
                        float[] fArr = ii0Var19.k0;
                        oh0[] oh0VarArr6 = ii0Var19.Q;
                        float f7 = fArr[i];
                        if (f7 >= f3) {
                            arrayList2 = arrayList3;
                            i9 = size;
                            if (f7 == f3) {
                                p32Var.e(oh0VarArr6[i3 + 1].i, oh0VarArr6[i3].i, 0, 8);
                                i30 = i30;
                                f = f3;
                                f6 = f6;
                                i12 = i12;
                            } else {
                                float f8 = f6;
                                if (ii0Var18 != null) {
                                    oh0[] oh0VarArr7 = ii0Var18.Q;
                                    ox3Var6 = oh0VarArr7[i3].i;
                                    int i31 = i3 + 1;
                                    ox3Var7 = oh0VarArr7[i31].i;
                                    ox3Var8 = oh0VarArr6[i3].i;
                                    ox3Var9 = oh0VarArr6[i31].i;
                                    ugVarL = p32Var.l();
                                    f2 = f3;
                                    ugVarL.b = f2;
                                    f = f2;
                                    if (f5 != f2 || f8 == f7) {
                                        ugVarL.d.g(ox3Var6, 1.0f);
                                        ugVarL.d.g(ox3Var7, -1.0f);
                                        ugVarL.d.g(ox3Var9, 1.0f);
                                        ugVarL.d.g(ox3Var8, -1.0f);
                                    } else if (f8 == f) {
                                        ugVarL.d.g(ox3Var6, 1.0f);
                                        ugVarL.d.g(ox3Var7, -1.0f);
                                    } else if (f7 == f3) {
                                        ugVarL.d.g(ox3Var8, 1.0f);
                                        ugVarL.d.g(ox3Var9, -1.0f);
                                    } else {
                                        float f9 = (f8 / f5) / (f7 / f5);
                                        ugVarL.d.g(ox3Var6, 1.0f);
                                        ugVarL.d.g(ox3Var7, -1.0f);
                                        ugVarL.d.g(ox3Var9, f9);
                                        ugVarL.d.g(ox3Var8, -f9);
                                    }
                                    p32Var.c(ugVarL);
                                } else {
                                    i30 = i30;
                                    f = f3;
                                    i12 = i12;
                                }
                                f6 = f7;
                                ii0Var18 = ii0Var19;
                            }
                        } else {
                            if (q70Var.p) {
                                arrayList2 = arrayList3;
                                i9 = size;
                                p32Var.e(oh0VarArr6[i3 + 1].i, oh0VarArr6[i3].i, 0, 4);
                            } else {
                                f7 = 1.0f;
                                arrayList2 = arrayList3;
                                i9 = size;
                                if (f7 == f3) {
                                    p32Var.e(oh0VarArr6[i3 + 1].i, oh0VarArr6[i3].i, 0, 8);
                                } else {
                                    float f10 = f6;
                                    if (ii0Var18 != null) {
                                        oh0[] oh0VarArr8 = ii0Var18.Q;
                                        ox3Var6 = oh0VarArr8[i3].i;
                                        int i32 = i3 + 1;
                                        ox3Var7 = oh0VarArr8[i32].i;
                                        ox3Var8 = oh0VarArr6[i3].i;
                                        ox3Var9 = oh0VarArr6[i32].i;
                                        ugVarL = p32Var.l();
                                        f2 = f3;
                                        ugVarL.b = f2;
                                        f = f2;
                                        if (f5 != f2) {
                                            ugVarL.d.g(ox3Var6, 1.0f);
                                            ugVarL.d.g(ox3Var7, -1.0f);
                                            ugVarL.d.g(ox3Var9, 1.0f);
                                            ugVarL.d.g(ox3Var8, -1.0f);
                                        } else {
                                            ugVarL.d.g(ox3Var6, 1.0f);
                                            ugVarL.d.g(ox3Var7, -1.0f);
                                            ugVarL.d.g(ox3Var9, 1.0f);
                                            ugVarL.d.g(ox3Var8, -1.0f);
                                        }
                                        p32Var.c(ugVarL);
                                    } else {
                                        i30 = i30;
                                        f = f3;
                                        i12 = i12;
                                    }
                                    f6 = f7;
                                    ii0Var18 = ii0Var19;
                                }
                            }
                            i30 = i30;
                            f = f3;
                            f6 = f6;
                            i12 = i12;
                        }
                        i30++;
                        i12 = i12;
                        arrayList3 = arrayList2;
                        size = i9;
                        f3 = f;
                    }
                }
                i5 = i12;
                if (ii0Var14 == null || !(ii0Var14 == ii0Var15 || z16)) {
                    ii0Var = ii0Var15;
                    if (!z2 || ii0Var14 == null) {
                        int i33 = 8;
                        if (z3 && ii0Var14 != null) {
                            int i34 = q70Var.j;
                            boolean z17 = i34 > 0 && q70Var.i == i34;
                            ii0 ii0Var20 = ii0Var14;
                            ii0 ii0Var21 = ii0Var20;
                            while (ii0Var21 != null) {
                                oh0[] oh0VarArr9 = ii0Var21.Q;
                                ii0 ii0Var22 = ii0Var21.m0[i];
                                while (ii0Var22 != null && ii0Var22.g0 == i33) {
                                    ii0Var22 = ii0Var22.m0[i];
                                }
                                if (ii0Var21 == ii0Var14 || ii0Var21 == ii0Var || ii0Var22 == null) {
                                    ii0Var20 = ii0Var20;
                                } else {
                                    if (ii0Var22 == ii0Var) {
                                        ii0Var22 = null;
                                    }
                                    oh0 oh0Var17 = oh0VarArr9[i3];
                                    ox3 ox3Var11 = oh0Var17.i;
                                    int i35 = i3 + 1;
                                    ox3 ox3Var12 = ii0Var20.Q[i35].i;
                                    int iE2 = oh0Var17.e();
                                    int iE3 = oh0VarArr9[i35].e();
                                    if (ii0Var22 != null) {
                                        oh0Var = ii0Var22.Q[i3];
                                        ox3Var2 = oh0Var.i;
                                        oh0 oh0Var18 = oh0Var.f;
                                        ox3Var = oh0Var18 != null ? oh0Var18.i : null;
                                    } else {
                                        oh0 oh0Var19 = ii0Var.Q[i3];
                                        ox3 ox3Var13 = oh0Var19 != null ? oh0Var19.i : null;
                                        ox3Var = oh0VarArr9[i35].i;
                                        oh0Var = oh0Var19;
                                        ox3Var2 = ox3Var13;
                                    }
                                    if (oh0Var != null) {
                                        iE3 += oh0Var.e();
                                    }
                                    int iE4 = iE2 + ii0Var20.Q[i35].e();
                                    ii0 ii0Var23 = ii0Var22;
                                    ox3 ox3Var14 = ox3Var2;
                                    int i36 = z17 ? 8 : 4;
                                    if (ox3Var11 == null || ox3Var12 == null || ox3Var14 == null || ox3Var == null) {
                                        ii0Var2 = ii0Var23;
                                    } else {
                                        ii0Var2 = ii0Var23;
                                        p32Var.b(ox3Var11, ox3Var12, iE4, 0.5f, ox3Var14, ox3Var, iE3, i36);
                                    }
                                    ii0Var22 = ii0Var2;
                                }
                                if (ii0Var21.g0 != 8) {
                                    ii0Var20 = ii0Var21;
                                }
                                ii0Var21 = ii0Var22;
                                ii0Var20 = ii0Var20;
                                i33 = 8;
                            }
                            p32Var2 = p32Var;
                            oh0 oh0Var20 = ii0Var14.Q[i3];
                            oh0 oh0Var21 = oh0VarArr2[i3].f;
                            int i37 = i3 + 1;
                            oh0 oh0Var22 = ii0Var.Q[i37];
                            oh0 oh0Var23 = ii0Var13.Q[i37].f;
                            if (oh0Var21 != null) {
                                if (ii0Var14 != ii0Var) {
                                    p32Var2.e(oh0Var20.i, oh0Var21.i, oh0Var20.e(), 5);
                                } else if (oh0Var23 != null) {
                                    p32Var2.b(oh0Var20.i, oh0Var21.i, oh0Var20.e(), 0.5f, oh0Var22.i, oh0Var23.i, oh0Var22.e(), 5);
                                }
                            }
                            if (oh0Var23 != null && ii0Var14 != ii0Var) {
                                p32Var2.e(oh0Var22.i, oh0Var23.i, -oh0Var22.e(), 5);
                            }
                        }
                        if ((z2 || z3) && ii0Var14 != null && ii0Var14 != ii0Var) {
                            oh0VarArr = ii0Var14.Q;
                            oh0 oh0Var24 = oh0VarArr[i3];
                            if (ii0Var == null) {
                                ii0Var = ii0Var14;
                            }
                            oh0[] oh0VarArr10 = ii0Var.Q;
                            i8 = i3 + 1;
                            oh0Var3 = oh0VarArr10[i8];
                            oh0Var4 = oh0Var24.f;
                            if (oh0Var4 != null) {
                                ox3Var4 = oh0Var4.i;
                            } else {
                                ox3Var4 = null;
                            }
                            oh0Var5 = oh0Var3.f;
                            if (oh0Var5 != null) {
                                ox3Var5 = oh0Var5.i;
                            } else {
                                ox3Var5 = null;
                            }
                            if (ii0Var13 != ii0Var) {
                                oh0 oh0Var25 = ii0Var13.Q[i8].f;
                                ox3Var5 = oh0Var25 != null ? oh0Var25.i : null;
                            }
                            if (ii0Var14 == ii0Var) {
                                oh0Var3 = oh0VarArr[i8];
                            }
                            if (ox3Var4 == null && ox3Var5 != null) {
                                p32Var2.b(oh0Var24.i, ox3Var4, oh0Var24.e(), 0.5f, ox3Var5, oh0Var3.i, oh0VarArr10[i8].e(), 5);
                            }
                        }
                    } else {
                        int i38 = q70Var.j;
                        boolean z18 = i38 > 0 && q70Var.i == i38;
                        ii0 ii0Var24 = ii0Var14;
                        ii0 ii0Var25 = ii0Var24;
                        while (ii0Var24 != null) {
                            oh0[] oh0VarArr11 = ii0Var24.Q;
                            ii0 ii0Var26 = ii0Var24.m0[i];
                            while (true) {
                                if (ii0Var26 == null) {
                                    i6 = 8;
                                    break;
                                }
                                i6 = 8;
                                if (ii0Var26.g0 != 8) {
                                    break;
                                } else {
                                    ii0Var26 = ii0Var26.m0[i];
                                }
                            }
                            if (ii0Var26 != null || ii0Var24 == ii0Var) {
                                oh0 oh0Var26 = oh0VarArr11[i3];
                                ox3 ox3Var15 = oh0Var26.i;
                                oh0 oh0Var27 = oh0Var26.f;
                                ox3 ox3Var16 = oh0Var27 != null ? oh0Var27.i : null;
                                if (ii0Var25 != ii0Var24) {
                                    ox3Var16 = ii0Var25.Q[i3 + 1].i;
                                } else if (ii0Var24 == ii0Var14) {
                                    oh0 oh0Var28 = oh0VarArr2[i3].f;
                                    ox3Var16 = oh0Var28 != null ? oh0Var28.i : null;
                                }
                                int iE5 = oh0Var26.e();
                                int i39 = i3 + 1;
                                int iE6 = oh0VarArr11[i39].e();
                                if (ii0Var26 != null) {
                                    oh0Var2 = ii0Var26.Q[i3];
                                    ox3Var3 = oh0Var2.i;
                                } else {
                                    oh0Var2 = ii0Var13.Q[i39].f;
                                    ox3Var3 = oh0Var2 != null ? oh0Var2.i : null;
                                }
                                ox3 ox3Var17 = oh0VarArr11[i39].i;
                                if (oh0Var2 != null) {
                                    iE6 += oh0Var2.e();
                                }
                                int iE7 = ii0Var25.Q[i39].e() + iE5;
                                if (ox3Var15 == null || ox3Var16 == null || ox3Var3 == null || ox3Var17 == null) {
                                    ii0Var3 = ii0Var26;
                                    i7 = 8;
                                } else {
                                    if (ii0Var24 == ii0Var14) {
                                        iE7 = ii0Var14.Q[i3].e();
                                    }
                                    if (ii0Var24 == ii0Var) {
                                        iE6 = ii0Var.Q[i39].e();
                                    }
                                    ii0Var3 = ii0Var26;
                                    i7 = 8;
                                    p32Var.b(ox3Var15, ox3Var16, iE7, 0.5f, ox3Var3, ox3Var17, iE6, z18 ? 8 : 5);
                                }
                            } else {
                                ii0Var3 = ii0Var26;
                                i7 = i6;
                            }
                            if (ii0Var24.g0 != i7) {
                                ii0Var25 = ii0Var24;
                            }
                            ii0Var24 = ii0Var3;
                            ii0Var25 = ii0Var25;
                            oh0VarArr2 = oh0VarArr2;
                        }
                    }
                } else {
                    oh0 oh0Var29 = oh0VarArr2[i3];
                    int i40 = i3 + 1;
                    oh0 oh0Var30 = ii0Var13.Q[i40];
                    oh0 oh0Var31 = oh0Var29.f;
                    ox3 ox3Var18 = oh0Var31 != null ? oh0Var31.i : null;
                    oh0 oh0Var32 = oh0Var30.f;
                    ox3 ox3Var19 = oh0Var32 != null ? oh0Var32.i : null;
                    oh0 oh0Var33 = ii0Var14.Q[i3];
                    if (ii0Var15 != null) {
                        oh0Var30 = ii0Var15.Q[i40];
                    }
                    if (ox3Var18 == null || ox3Var19 == null) {
                        ii0Var = ii0Var15;
                    } else {
                        float f11 = i == 0 ? ii0Var16.d0 : ii0Var16.e0;
                        int iE8 = oh0Var33.e();
                        int iE9 = oh0Var30.e();
                        ox3 ox3Var20 = oh0Var33.i;
                        ox3 ox3Var21 = oh0Var30.i;
                        ox3 ox3Var22 = ox3Var18;
                        ii0Var = ii0Var15;
                        p32Var.b(ox3Var20, ox3Var22, iE8, f11, ox3Var19, ox3Var21, iE9, 7);
                    }
                }
                p32Var2 = p32Var;
                if (z2) {
                    oh0VarArr = ii0Var14.Q;
                    oh0 oh0Var210 = oh0VarArr[i3];
                    if (ii0Var == null) {
                        ii0Var = ii0Var14;
                    }
                    oh0[] oh0VarArr12 = ii0Var.Q;
                    i8 = i3 + 1;
                    oh0Var3 = oh0VarArr12[i8];
                    oh0Var4 = oh0Var210.f;
                    if (oh0Var4 != null) {
                        ox3Var4 = oh0Var4.i;
                    } else {
                        ox3Var4 = null;
                    }
                    oh0Var5 = oh0Var3.f;
                    if (oh0Var5 != null) {
                        ox3Var5 = oh0Var5.i;
                    } else {
                        ox3Var5 = null;
                    }
                    if (ii0Var13 != ii0Var) {
                        oh0 oh0Var211 = ii0Var13.Q[i8].f;
                        ox3Var5 = oh0Var211 != null ? oh0Var211.i : null;
                    }
                    if (ii0Var14 == ii0Var) {
                        oh0Var3 = oh0VarArr[i8];
                    }
                    if (ox3Var4 == null) {
                    }
                } else {
                    oh0VarArr = ii0Var14.Q;
                    oh0 oh0Var212 = oh0VarArr[i3];
                    if (ii0Var == null) {
                        ii0Var = ii0Var14;
                    }
                    oh0[] oh0VarArr13 = ii0Var.Q;
                    i8 = i3 + 1;
                    oh0Var3 = oh0VarArr13[i8];
                    oh0Var4 = oh0Var212.f;
                    if (oh0Var4 != null) {
                        ox3Var4 = oh0Var4.i;
                    } else {
                        ox3Var4 = null;
                    }
                    oh0Var5 = oh0Var3.f;
                    if (oh0Var5 != null) {
                        ox3Var5 = oh0Var5.i;
                    } else {
                        ox3Var5 = null;
                    }
                    if (ii0Var13 != ii0Var) {
                        oh0 oh0Var213 = ii0Var13.Q[i8].f;
                        ox3Var5 = oh0Var213 != null ? oh0Var213.i : null;
                    }
                    if (ii0Var14 == ii0Var) {
                        oh0Var3 = oh0VarArr[i8];
                    }
                    if (ox3Var4 == null) {
                    }
                }
            } else {
                i5 = i12;
            }
            i13 = i4 + 1;
            ji0Var2 = ji0Var;
            i12 = i5;
        }
    }
}
