package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k2 implements e11 {
    public final /* synthetic */ int a;
    public final j70 b;
    public final jx2 c;
    public final String d;
    public final int e;
    public String f;
    public dj4 g;
    public int h;
    public int i;
    public boolean j;
    public long k;
    public mc1 l;
    public int m;
    public long n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k2() {
        this(null, 0, 0);
        this.a = 0;
    }

    /* JADX WARN: Code duplicated, block: B:180:0x0337  */
    /* JADX WARN: Code duplicated, block: B:202:0x0379  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e11
    public final void b(jx2 jx2Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        byte b;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        switch (this.a) {
            case 0:
                r26.h(this.g);
                while (jx2Var.a() > 0) {
                    int i18 = this.h;
                    jx2 jx2Var2 = this.c;
                    if (i18 == 0) {
                        while (jx2Var.a() > 0) {
                            if (this.j) {
                                int iU = jx2Var.u();
                                if (iU == 119) {
                                    this.j = false;
                                    this.h = 1;
                                    byte[] bArr = jx2Var2.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.i = 2;
                                }
                                this.j = iU == 11;
                            } else {
                                this.j = jx2Var.u() == 11;
                            }
                            break;
                        }
                    } else if (i18 == 1) {
                        byte[] bArr2 = jx2Var2.a;
                        int iMin = Math.min(jx2Var.a(), 128 - this.i);
                        jx2Var.e(this.i, bArr2, iMin);
                        int i19 = this.i + iMin;
                        this.i = i19;
                        if (i19 == 128) {
                            j70 j70Var = this.b;
                            j70Var.q(0);
                            int iG = j70Var.g();
                            j70Var.t(40);
                            Object[] objArr = j70Var.i(5) > 10;
                            j70Var.q(iG);
                            int[] iArr = kv.d;
                            int[] iArr2 = kv.b;
                            if (objArr == true) {
                                j70Var.t(16);
                                int i20 = j70Var.i(2);
                                if (i20 == 0) {
                                    b = 0;
                                } else if (i20 != 1) {
                                    b = i20 != 2 ? (byte) -1 : (byte) 2;
                                } else {
                                    b = 1;
                                }
                                j70Var.t(3);
                                i4 = (j70Var.i(11) + 1) * 2;
                                int i21 = j70Var.i(2);
                                if (i21 == 3) {
                                    i5 = kv.c[j70Var.i(2)];
                                    i7 = 3;
                                    i8 = 6;
                                } else {
                                    int i22 = j70Var.i(2);
                                    int i23 = kv.a[i22];
                                    i5 = iArr2[i21];
                                    i7 = i22;
                                    i8 = i23;
                                }
                                i6 = i8 * 256;
                                int i24 = (i4 * i5) / (i8 * 32);
                                int i25 = j70Var.i(3);
                                boolean zH = j70Var.h();
                                i3 = iArr[i25] + (zH ? 1 : 0);
                                j70Var.t(10);
                                if (j70Var.h()) {
                                    j70Var.t(8);
                                }
                                if (i25 == 0) {
                                    j70Var.t(5);
                                    if (j70Var.h()) {
                                        j70Var.t(8);
                                    }
                                }
                                if (b == 1 && j70Var.h()) {
                                    j70Var.t(16);
                                }
                                if (j70Var.h()) {
                                    if (i25 > 2) {
                                        j70Var.t(2);
                                    }
                                    if ((i25 & 1) == 0 || i25 <= 2) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                        j70Var.t(6);
                                    }
                                    if ((i25 & 4) != 0) {
                                        j70Var.t(i13);
                                    }
                                    if (zH && j70Var.h()) {
                                        j70Var.t(5);
                                    }
                                    if (b != 0) {
                                        i9 = i7;
                                    } else {
                                        if (j70Var.h()) {
                                            i14 = 6;
                                            j70Var.t(6);
                                        } else {
                                            i14 = 6;
                                        }
                                        if (i25 == 0 && j70Var.h()) {
                                            j70Var.t(i14);
                                        }
                                        if (j70Var.h()) {
                                            j70Var.t(i14);
                                        }
                                        int i26 = j70Var.i(2);
                                        if (i26 == 1) {
                                            j70Var.t(5);
                                            i16 = 2;
                                        } else {
                                            if (i26 == 2) {
                                                j70Var.t(12);
                                            } else if (i26 == 3) {
                                                int i27 = j70Var.i(5);
                                                if (j70Var.h()) {
                                                    j70Var.t(5);
                                                    if (j70Var.h()) {
                                                        i17 = 4;
                                                        j70Var.t(4);
                                                    } else {
                                                        i17 = 4;
                                                    }
                                                    if (j70Var.h()) {
                                                        j70Var.t(i17);
                                                    }
                                                    if (j70Var.h()) {
                                                        j70Var.t(i17);
                                                    }
                                                    if (j70Var.h()) {
                                                        j70Var.t(i17);
                                                    }
                                                    if (j70Var.h()) {
                                                        j70Var.t(i17);
                                                    }
                                                    if (j70Var.h()) {
                                                        j70Var.t(i17);
                                                    }
                                                    if (j70Var.h()) {
                                                        j70Var.t(i17);
                                                    }
                                                    if (j70Var.h()) {
                                                        if (j70Var.h()) {
                                                            j70Var.t(i17);
                                                        }
                                                        if (j70Var.h()) {
                                                            j70Var.t(i17);
                                                        }
                                                    }
                                                }
                                                if (j70Var.h()) {
                                                    j70Var.t(5);
                                                    if (j70Var.h()) {
                                                        j70Var.t(7);
                                                        if (j70Var.h()) {
                                                            i15 = 8;
                                                            j70Var.t(8);
                                                        } else {
                                                            i15 = 8;
                                                        }
                                                    } else {
                                                        i15 = 8;
                                                    }
                                                } else {
                                                    i15 = 8;
                                                }
                                                i16 = 2;
                                                j70Var.t((i27 + 2) * i15);
                                                j70Var.c();
                                            }
                                            i16 = 2;
                                        }
                                        if (i25 < i16) {
                                            if (j70Var.h()) {
                                                j70Var.t(14);
                                            }
                                            if (i25 == 0 && j70Var.h()) {
                                                j70Var.t(14);
                                            }
                                        }
                                        if (j70Var.h()) {
                                            i9 = i7;
                                            if (i9 == 0) {
                                                j70Var.t(5);
                                            } else {
                                                for (int i28 = 0; i28 < i8; i28++) {
                                                    if (j70Var.h()) {
                                                        j70Var.t(5);
                                                    }
                                                }
                                            }
                                        } else {
                                            i9 = i7;
                                        }
                                    }
                                } else {
                                    i9 = i7;
                                }
                                if (j70Var.h()) {
                                    j70Var.t(5);
                                    if (i25 == 2) {
                                        j70Var.t(4);
                                    }
                                    if (i25 >= 6) {
                                        j70Var.t(2);
                                    }
                                    if (j70Var.h()) {
                                        i12 = 8;
                                        j70Var.t(8);
                                    } else {
                                        i12 = 8;
                                    }
                                    if (i25 == 0 && j70Var.h()) {
                                        j70Var.t(i12);
                                    }
                                    i10 = 3;
                                    if (i21 < 3) {
                                        j70Var.s();
                                    }
                                } else {
                                    i10 = 3;
                                }
                                if (b == 0 && i9 != i10) {
                                    j70Var.s();
                                }
                                if (b == 2 && (i9 == i10 || j70Var.h())) {
                                    i11 = 6;
                                    j70Var.t(6);
                                } else {
                                    i11 = 6;
                                }
                                str = (j70Var.h() && j70Var.i(i11) == 1 && j70Var.i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                i = i24;
                            } else {
                                j70Var.t(32);
                                int i29 = j70Var.i(2);
                                String str2 = i29 == 3 ? null : "audio/ac3";
                                int i30 = j70Var.i(6);
                                i = kv.e[i30 / 2] * 1000;
                                int iC = kv.c(i29, i30);
                                j70Var.t(8);
                                int i31 = j70Var.i(3);
                                if ((i31 & 1) == 0 || i31 == 1) {
                                    i2 = 2;
                                } else {
                                    i2 = 2;
                                    j70Var.t(2);
                                }
                                if ((i31 & 4) != 0) {
                                    j70Var.t(i2);
                                }
                                if (i31 == i2) {
                                    j70Var.t(i2);
                                }
                                int i32 = i29 < 3 ? iArr2[i29] : -1;
                                i3 = iArr[i31] + (j70Var.h() ? 1 : 0);
                                i4 = iC;
                                i5 = i32;
                                i6 = 1536;
                                str = str2;
                            }
                            mc1 mc1Var = this.l;
                            if (mc1Var == null || i3 != mc1Var.A || i5 != mc1Var.B || !lw4.a(str, mc1Var.m)) {
                                lc1 lc1Var = new lc1();
                                lc1Var.a = this.f;
                                lc1Var.l = nl2.n(str);
                                lc1Var.z = i3;
                                lc1Var.A = i5;
                                lc1Var.d = this.d;
                                lc1Var.f = this.e;
                                lc1Var.h = i;
                                if ("audio/ac3".equals(str)) {
                                    lc1Var.g = i;
                                }
                                mc1 mc1Var2 = new mc1(lc1Var);
                                this.l = mc1Var2;
                                this.g.d(mc1Var2);
                            }
                            this.m = i4;
                            this.k = (((long) i6) * 1000000) / ((long) this.l.B);
                            jx2Var2.G(0);
                            this.g.b(jx2Var2, 128, 0);
                            this.h = 2;
                        }
                    } else if (i18 == 2) {
                        int iMin2 = Math.min(jx2Var.a(), this.m - this.i);
                        this.g.b(jx2Var, iMin2, 0);
                        int i33 = this.i + iMin2;
                        this.i = i33;
                        if (i33 == this.m) {
                            r26.g(this.n != -9223372036854775807L);
                            this.g.a(this.n, 1, this.m, 0, null);
                            this.n += this.k;
                            this.h = 0;
                        }
                    }
                }
                break;
            default:
                r26.h(this.g);
                while (jx2Var.a() > 0) {
                    int i34 = this.h;
                    jx2 jx2Var3 = this.c;
                    if (i34 == 0) {
                        while (jx2Var.a() > 0) {
                            if (this.j) {
                                int iU2 = jx2Var.u();
                                this.j = iU2 == 172;
                                if (iU2 == 64 || iU2 == 65) {
                                    Object[] objArr2 = iU2 == 65;
                                    this.h = 1;
                                    byte[] bArr3 = jx2Var3.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr2 == true ? 65 : 64);
                                    this.i = 2;
                                }
                            } else {
                                this.j = jx2Var.u() == 172;
                            }
                            break;
                        }
                    } else if (i34 == 1) {
                        byte[] bArr4 = jx2Var3.a;
                        int iMin3 = Math.min(jx2Var.a(), 16 - this.i);
                        jx2Var.e(this.i, bArr4, iMin3);
                        int i35 = this.i + iMin3;
                        this.i = i35;
                        if (i35 == 16) {
                            j70 j70Var2 = this.b;
                            j70Var2.q(0);
                            m2 m2VarD = xx.d(j70Var2);
                            int i36 = m2VarD.a;
                            mc1 mc1Var3 = this.l;
                            if (mc1Var3 == null || 2 != mc1Var3.A || i36 != mc1Var3.B || !"audio/ac4".equals(mc1Var3.m)) {
                                lc1 lc1Var2 = new lc1();
                                lc1Var2.a = this.f;
                                lc1Var2.l = nl2.n("audio/ac4");
                                lc1Var2.z = 2;
                                lc1Var2.A = i36;
                                lc1Var2.d = this.d;
                                lc1Var2.f = this.e;
                                mc1 mc1Var4 = new mc1(lc1Var2);
                                this.l = mc1Var4;
                                this.g.d(mc1Var4);
                            }
                            this.m = m2VarD.b;
                            this.k = (((long) m2VarD.c) * 1000000) / ((long) this.l.B);
                            jx2Var3.G(0);
                            this.g.b(jx2Var3, 16, 0);
                            this.h = 2;
                        }
                    } else if (i34 == 2) {
                        int iMin4 = Math.min(jx2Var.a(), this.m - this.i);
                        this.g.b(jx2Var, iMin4, 0);
                        int i37 = this.i + iMin4;
                        this.i = i37;
                        if (i37 == this.m) {
                            r26.g(this.n != -9223372036854775807L);
                            this.g.a(this.n, 1, this.m, 0, null);
                            this.n += this.k;
                            this.h = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.e11
    public final void d() {
        switch (this.a) {
            case 0:
                this.h = 0;
                this.i = 0;
                this.j = false;
                this.n = -9223372036854775807L;
                break;
            default:
                this.h = 0;
                this.i = 0;
                this.j = false;
                this.n = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
        int i = this.a;
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        switch (this.a) {
            case 0:
                this.n = j;
                break;
            default:
                this.n = j;
                break;
        }
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        switch (this.a) {
            case 0:
                cl4Var.a();
                cl4Var.b();
                this.f = cl4Var.e;
                cl4Var.b();
                this.g = w71Var.z(cl4Var.d, 1);
                break;
            default:
                cl4Var.a();
                cl4Var.b();
                this.f = cl4Var.e;
                cl4Var.b();
                this.g = w71Var.z(cl4Var.d, 1);
                break;
        }
    }

    public k2(String str, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                j70 j70Var = new j70(new byte[16], 16);
                this.b = j70Var;
                this.c = new jx2(j70Var.b);
                this.h = 0;
                this.i = 0;
                this.j = false;
                this.n = -9223372036854775807L;
                this.d = str;
                this.e = i;
                break;
            default:
                j70 j70Var2 = new j70(new byte[128], 128);
                this.b = j70Var2;
                this.c = new jx2(j70Var2.b);
                this.h = 0;
                this.n = -9223372036854775807L;
                this.d = str;
                this.e = i;
                break;
        }
    }

    private final void a(boolean z) {
    }

    private final void c(boolean z) {
    }
}
