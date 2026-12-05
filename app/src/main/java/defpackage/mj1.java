package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mj1 implements e11 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final mr3 a;
    public final jx2 b;
    public final boolean[] c = new boolean[4];
    public final kj1 d;
    public final k71 e;
    public lj1 f;
    public long g;
    public String h;
    public dj4 i;
    public boolean j;
    public long k;

    public mj1(mr3 mr3Var) {
        this.a = mr3Var;
        kj1 kj1Var = new kj1();
        kj1Var.e = new byte[128];
        this.d = kj1Var;
        this.k = -9223372036854775807L;
        this.e = new k71(178);
        this.b = new jx2();
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0233  */
    @Override // defpackage.e11
    public final void b(jx2 jx2Var) {
        boolean z;
        int i;
        int i2;
        float f;
        r26.h(this.f);
        r26.h(this.i);
        int i3 = jx2Var.b;
        int i4 = jx2Var.c;
        byte[] bArr = jx2Var.a;
        this.g += (long) jx2Var.a();
        int i5 = 0;
        this.i.b(jx2Var, jx2Var.a(), 0);
        while (true) {
            int iD = jj5.d(bArr, i3, i4, this.c);
            kj1 kj1Var = this.d;
            k71 k71Var = this.e;
            if (iD == i4) {
                if (!this.j) {
                    kj1Var.a(i3, bArr, i4);
                }
                this.f.a(i3, bArr, i4);
                if (k71Var != null) {
                    k71Var.a(i3, bArr, i4);
                    return;
                }
                return;
            }
            int i6 = iD + 3;
            byte b = jx2Var.a[i6];
            int i7 = b & 255;
            int i8 = iD - i3;
            if (this.j) {
                i4 = i4;
            } else {
                if (i8 > 0) {
                    kj1Var.a(i3, bArr, iD);
                }
                int i9 = i8 < 0 ? -i8 : i5;
                int i10 = kj1Var.b;
                if (i10 == 0) {
                    i4 = i4;
                    i2 = 0;
                    if (i7 == 176) {
                        kj1Var.b = 1;
                        kj1Var.a = true;
                    }
                } else if (i10 == 1) {
                    i4 = i4;
                    i2 = 0;
                    if (i7 != 181) {
                        qi5.g("Unexpected start code value");
                        kj1Var.a = false;
                        kj1Var.c = 0;
                        kj1Var.b = 0;
                    } else {
                        kj1Var.b = 2;
                    }
                } else if (i10 == 2) {
                    i4 = i4;
                    i2 = 0;
                    if (i7 > 31) {
                        qi5.g("Unexpected start code value");
                        kj1Var.a = false;
                        kj1Var.c = 0;
                        kj1Var.b = 0;
                    } else {
                        kj1Var.b = 3;
                    }
                } else if (i10 == 3) {
                    i4 = i4;
                    if ((b & 240) != 32) {
                        qi5.g("Unexpected start code value");
                        i2 = 0;
                        kj1Var.a = false;
                        kj1Var.c = 0;
                        kj1Var.b = 0;
                    } else {
                        i2 = 0;
                        kj1Var.d = kj1Var.c;
                        kj1Var.b = 4;
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    if (i7 == 179 || i7 == 181) {
                        kj1Var.c -= i9;
                        kj1Var.a = false;
                        dj4 dj4Var = this.i;
                        int i11 = kj1Var.d;
                        String str = this.h;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(kj1Var.e, kj1Var.c);
                        j70 j70Var = new j70(bArrCopyOf, bArrCopyOf.length);
                        j70Var.u(i11);
                        j70Var.u(4);
                        j70Var.s();
                        j70Var.t(8);
                        if (j70Var.h()) {
                            j70Var.t(4);
                            j70Var.t(3);
                        }
                        int i12 = j70Var.i(4);
                        if (i12 == 15) {
                            int i13 = j70Var.i(8);
                            int i14 = j70Var.i(8);
                            if (i14 == 0) {
                                qi5.g("Invalid aspect ratio");
                                f = 1.0f;
                            } else {
                                f = i13 / i14;
                            }
                        } else if (i12 < 7) {
                            f = l[i12];
                        } else {
                            qi5.g("Invalid aspect ratio");
                            f = 1.0f;
                        }
                        if (j70Var.h()) {
                            j70Var.t(2);
                            j70Var.t(1);
                            if (j70Var.h()) {
                                j70Var.t(15);
                                j70Var.s();
                                j70Var.t(15);
                                j70Var.s();
                                j70Var.t(15);
                                j70Var.s();
                                j70Var.t(3);
                                j70Var.t(11);
                                j70Var.s();
                                j70Var.t(15);
                                j70Var.s();
                            }
                        }
                        if (j70Var.i(2) != 0) {
                            qi5.g("Unhandled video object layer shape");
                        }
                        j70Var.s();
                        int i15 = j70Var.i(16);
                        j70Var.s();
                        if (j70Var.h()) {
                            if (i15 == 0) {
                                qi5.g("Invalid vop_increment_time_resolution");
                            } else {
                                int i16 = 0;
                                for (int i17 = i15 - 1; i17 > 0; i17 >>= 1) {
                                    i16++;
                                }
                                j70Var.t(i16);
                            }
                        }
                        j70Var.s();
                        int i18 = j70Var.i(13);
                        j70Var.s();
                        int i19 = j70Var.i(13);
                        j70Var.s();
                        j70Var.s();
                        lc1 lc1Var = new lc1();
                        lc1Var.a = str;
                        lc1Var.l = nl2.n("video/mp4v-es");
                        lc1Var.r = i18;
                        lc1Var.s = i19;
                        lc1Var.v = f;
                        lc1Var.o = Collections.singletonList(bArrCopyOf);
                        cd2.x(lc1Var, dj4Var);
                        this.j = true;
                    } else {
                        i4 = i4;
                        i2 = 0;
                    }
                }
                kj1Var.a(i2, kj1.f, 3);
            }
            this.f.a(i3, bArr, iD);
            if (k71Var == null) {
                z = true;
            } else {
                if (i8 > 0) {
                    k71Var.a(i3, bArr, iD);
                    i = 0;
                } else {
                    i = -i8;
                }
                if (k71Var.e(i)) {
                    int iJ = jj5.j(k71Var.c, (byte[]) k71Var.f);
                    int i20 = lw4.a;
                    byte[] bArr2 = (byte[]) k71Var.f;
                    jx2 jx2Var2 = this.b;
                    jx2Var2.E(iJ, bArr2);
                    this.a.a(this.k, jx2Var2);
                }
                if (i7 == 178) {
                    z = true;
                    if (jx2Var.a[iD + 2] == 1) {
                        k71Var.h(i7);
                    }
                } else {
                    z = true;
                }
            }
            int i21 = i4 - iD;
            this.f.b(i21, this.g - ((long) i21), this.j);
            lj1 lj1Var = this.f;
            long j = this.k;
            lj1Var.e = i7;
            lj1Var.d = false;
            lj1Var.b = (i7 == 182 || i7 == 179) ? z : false;
            lj1Var.c = i7 == 182 ? z : false;
            i5 = 0;
            lj1Var.f = 0;
            lj1Var.h = j;
            i3 = i6;
            i4 = i4;
        }
    }

    @Override // defpackage.e11
    public final void d() {
        jj5.b(this.c);
        kj1 kj1Var = this.d;
        kj1Var.a = false;
        kj1Var.c = 0;
        kj1Var.b = 0;
        lj1 lj1Var = this.f;
        if (lj1Var != null) {
            lj1Var.b = false;
            lj1Var.c = false;
            lj1Var.d = false;
            lj1Var.e = -1;
        }
        k71 k71Var = this.e;
        if (k71Var != null) {
            k71Var.g();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
        r26.h(this.f);
        if (z) {
            this.f.b(0, this.g, this.j);
            lj1 lj1Var = this.f;
            lj1Var.b = false;
            lj1Var.c = false;
            lj1Var.d = false;
            lj1Var.e = -1;
        }
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.h = cl4Var.e;
        cl4Var.b();
        dj4 dj4VarZ = w71Var.z(cl4Var.d, 2);
        this.i = dj4VarZ;
        this.f = new lj1(dj4VarZ);
        this.a.b(w71Var, cl4Var);
    }
}
