package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rj1 implements e11 {
    public final mr3 a;
    public String b;
    public dj4 c;
    public qj1 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final k71 g = new k71(32);
    public final k71 h = new k71(33);
    public final k71 i = new k71(34);
    public final k71 j = new k71(39);
    public final k71 k = new k71(40);
    public long m = -9223372036854775807L;
    public final jx2 n = new jx2();

    public rj1(mr3 mr3Var) {
        this.a = mr3Var;
    }

    public final void a(int i, byte[] bArr, int i2) {
        qj1 qj1Var = this.d;
        if (qj1Var.f) {
            int i3 = qj1Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                qj1Var.g = (bArr[i4] & 128) != 0;
                qj1Var.f = false;
            } else {
                qj1Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(i, bArr, i2);
            this.h.a(i, bArr, i2);
            this.i.a(i, bArr, i2);
        }
        this.j.a(i, bArr, i2);
        this.k.a(i, bArr, i2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x016b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0182  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x0203  */
    /* JADX WARN: Code duplicated, block: B:75:0x0209  */
    /* JADX WARN: Code duplicated, block: B:78:0x020e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0213  */
    /* JADX WARN: Code duplicated, block: B:84:0x021a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e11
    public final void b(jx2 jx2Var) {
        boolean z;
        k71 k71Var;
        k71 k71Var2;
        k71 k71Var3;
        k71 k71Var4;
        boolean zE;
        jx2 jx2Var2;
        k71 k71Var5;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        r26.h(this.c);
        int i2 = lw4.a;
        while (jx2Var.a() > 0) {
            int i3 = jx2Var.b;
            int i4 = jx2Var.c;
            byte[] bArr = jx2Var.a;
            this.l += (long) jx2Var.a();
            int i5 = 0;
            this.c.b(jx2Var, jx2Var.a(), 0);
            while (i3 < i4) {
                int iD = jj5.d(bArr, i3, i4, this.f);
                if (iD == i4) {
                    a(i3, bArr, i4);
                    return;
                }
                int i6 = iD + 3;
                int i7 = (bArr[i6] & 126) >> 1;
                int i8 = iD - i3;
                if (i8 > 0) {
                    a(i3, bArr, iD);
                }
                int i9 = i4 - iD;
                long j = this.l - ((long) i9);
                int i10 = i8 < 0 ? -i8 : i5;
                long j2 = this.m;
                dj4[] dj4VarArr = this.a.c;
                qj1 qj1Var = this.d;
                boolean z5 = this.e;
                if (qj1Var.j && qj1Var.g) {
                    qj1Var.m = qj1Var.c;
                    qj1Var.j = false;
                } else {
                    if (qj1Var.h || qj1Var.g) {
                        if (z5 && qj1Var.i) {
                            qj1Var.a(((int) (j - qj1Var.b)) + i9);
                        }
                        qj1Var.k = qj1Var.b;
                        qj1Var.l = qj1Var.e;
                        qj1Var.m = qj1Var.c;
                        qj1Var.i = true;
                    }
                    z = this.e;
                    k71Var = this.g;
                    k71Var2 = this.h;
                    k71Var3 = this.i;
                    if (!z) {
                        k71Var.e(i10);
                        k71Var2.e(i10);
                        k71Var3.e(i10);
                        if (!k71Var.e && k71Var2.e && k71Var3.e) {
                            dj4 dj4Var = this.c;
                            String str = this.b;
                            int i11 = k71Var.c;
                            byte[] bArr2 = new byte[k71Var2.c + i11 + k71Var3.c];
                            System.arraycopy((byte[]) k71Var.f, 0, bArr2, 0, i11);
                            System.arraycopy((byte[]) k71Var2.f, 0, bArr2, k71Var.c, k71Var2.c);
                            System.arraycopy((byte[]) k71Var3.f, 0, bArr2, k71Var.c + k71Var2.c, k71Var3.c);
                            ap2 ap2VarF = jj5.f(3, (byte[]) k71Var2.f, k71Var2.c);
                            String strA = t72.a(ap2VarF.a, ap2VarF.b, ap2VarF.c, ap2VarF.d, ap2VarF.g, ap2VarF.h);
                            lc1 lc1Var = new lc1();
                            lc1Var.a = str;
                            lc1Var.l = nl2.n("video/hevc");
                            lc1Var.i = strA;
                            lc1Var.r = ap2VarF.i;
                            lc1Var.s = ap2VarF.j;
                            lc1Var.y = new rc0(ap2VarF.m, ap2VarF.n, ap2VarF.o, ap2VarF.e + 8, ap2VarF.f + 8, null);
                            lc1Var.v = ap2VarF.k;
                            lc1Var.n = ap2VarF.l;
                            lc1Var.o = Collections.singletonList(bArr2);
                            cd2.x(lc1Var, dj4Var);
                            this.e = true;
                        }
                    }
                    k71Var4 = this.j;
                    zE = k71Var4.e(i10);
                    jx2Var2 = this.n;
                    if (zE) {
                        jx2Var2.E(jj5.j(k71Var4.c, (byte[]) k71Var4.f), (byte[]) k71Var4.f);
                        jx2Var2.H(5);
                        j66.a(j2, jx2Var2, dj4VarArr);
                    }
                    k71Var5 = this.k;
                    if (k71Var5.e(i10)) {
                        jx2Var2.E(jj5.j(k71Var5.c, (byte[]) k71Var5.f), (byte[]) k71Var5.f);
                        jx2Var2.H(5);
                        j66.a(j2, jx2Var2, dj4VarArr);
                    }
                    long j3 = this.m;
                    qj1 qj1Var2 = this.d;
                    boolean z6 = this.e;
                    qj1Var2.g = false;
                    qj1Var2.h = false;
                    qj1Var2.e = j3;
                    qj1Var2.d = 0;
                    qj1Var2.b = j;
                    if (i7 >= 32 || i7 == 40) {
                        i = 0;
                    } else {
                        if (!qj1Var2.i || qj1Var2.j) {
                            i = 0;
                        } else {
                            if (z6) {
                                qj1Var2.a(i9);
                            }
                            i = 0;
                            qj1Var2.i = false;
                        }
                        if ((32 <= i7 && i7 <= 35) || i7 == 39) {
                            z2 = true;
                            qj1Var2.h = !qj1Var2.j;
                            qj1Var2.j = true;
                        }
                        if (i7 >= 16 || i7 > 21) {
                            z3 = i;
                        } else {
                            z3 = z2 ? 1 : 0;
                        }
                        qj1Var2.c = z3;
                        z4 = z2;
                        if (z3 == 0) {
                            z4 = z2;
                            if (i7 > 9) {
                                z4 = i;
                            }
                        }
                        qj1Var2.f = z4;
                        if (!this.e) {
                            k71Var.h(i7);
                            k71Var2.h(i7);
                            k71Var3.h(i7);
                        }
                        k71Var4.h(i7);
                        k71Var5.h(i7);
                        i5 = i;
                        i3 = i6;
                        i4 = i4;
                        bArr = bArr;
                    }
                    z2 = true;
                    if (i7 >= 16) {
                        z3 = i;
                    } else {
                        z3 = i;
                    }
                    qj1Var2.c = z3;
                    z4 = z2;
                    if (z3 == 0) {
                        z4 = z2;
                        if (i7 > 9) {
                            z4 = i;
                        }
                    }
                    qj1Var2.f = z4;
                    if (!this.e) {
                        k71Var.h(i7);
                        k71Var2.h(i7);
                        k71Var3.h(i7);
                    }
                    k71Var4.h(i7);
                    k71Var5.h(i7);
                    i5 = i;
                    i3 = i6;
                    i4 = i4;
                    bArr = bArr;
                }
                i4 = i4;
                bArr = bArr;
                z = this.e;
                k71Var = this.g;
                k71Var2 = this.h;
                k71Var3 = this.i;
                if (!z) {
                    k71Var.e(i10);
                    k71Var2.e(i10);
                    k71Var3.e(i10);
                    if (!k71Var.e) {
                    }
                }
                k71Var4 = this.j;
                zE = k71Var4.e(i10);
                jx2Var2 = this.n;
                if (zE) {
                    jx2Var2.E(jj5.j(k71Var4.c, (byte[]) k71Var4.f), (byte[]) k71Var4.f);
                    jx2Var2.H(5);
                    j66.a(j2, jx2Var2, dj4VarArr);
                }
                k71Var5 = this.k;
                if (k71Var5.e(i10)) {
                    jx2Var2.E(jj5.j(k71Var5.c, (byte[]) k71Var5.f), (byte[]) k71Var5.f);
                    jx2Var2.H(5);
                    j66.a(j2, jx2Var2, dj4VarArr);
                }
                long j4 = this.m;
                qj1 qj1Var3 = this.d;
                boolean z7 = this.e;
                qj1Var3.g = false;
                qj1Var3.h = false;
                qj1Var3.e = j4;
                qj1Var3.d = 0;
                qj1Var3.b = j;
                if (i7 >= 32) {
                    i = 0;
                    z2 = true;
                } else {
                    i = 0;
                    z2 = true;
                }
                if (i7 >= 16) {
                    z3 = i;
                } else {
                    z3 = i;
                }
                qj1Var3.c = z3;
                z4 = z2;
                if (z3 == 0) {
                    z4 = z2;
                    if (i7 > 9) {
                        z4 = i;
                    }
                }
                qj1Var3.f = z4;
                if (!this.e) {
                    k71Var.h(i7);
                    k71Var2.h(i7);
                    k71Var3.h(i7);
                }
                k71Var4.h(i7);
                k71Var5.h(i7);
                i5 = i;
                i3 = i6;
                i4 = i4;
                bArr = bArr;
            }
        }
    }

    @Override // defpackage.e11
    public final void d() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        jj5.b(this.f);
        this.g.g();
        this.h.g();
        this.i.g();
        this.j.g();
        this.k.g();
        qj1 qj1Var = this.d;
        if (qj1Var != null) {
            qj1Var.f = false;
            qj1Var.g = false;
            qj1Var.h = false;
            qj1Var.i = false;
            qj1Var.j = false;
        }
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
        r26.h(this.c);
        int i = lw4.a;
        if (z) {
            qj1 qj1Var = this.d;
            long j = this.l;
            qj1Var.m = qj1Var.c;
            qj1Var.a((int) (j - qj1Var.b));
            qj1Var.k = qj1Var.b;
            qj1Var.b = j;
            qj1Var.a(0);
            qj1Var.i = false;
        }
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.b = cl4Var.e;
        cl4Var.b();
        dj4 dj4VarZ = w71Var.z(cl4Var.d, 2);
        this.c = dj4VarZ;
        this.d = new qj1(dj4VarZ);
        this.a.b(w71Var, cl4Var);
    }
}
