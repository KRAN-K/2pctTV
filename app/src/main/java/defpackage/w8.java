package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w8 implements e11 {
    public static final byte[] w = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public String f;
    public dj4 g;
    public dj4 h;
    public boolean l;
    public boolean m;
    public int p;
    public boolean q;
    public int s;
    public dj4 u;
    public long v;
    public final j70 b = new j70(new byte[7], 7);
    public final jx2 c = new jx2(Arrays.copyOf(w, 10));
    public int i = 0;
    public int j = 0;
    public int k = 256;
    public int n = -1;
    public int o = -1;
    public long r = -9223372036854775807L;
    public long t = -9223372036854775807L;

    public w8(String str, int i, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.e11
    public final void b(jx2 jx2Var) {
        byte b;
        int i;
        int i2;
        char c;
        int i3;
        char c2;
        int i4;
        int i5;
        int i6;
        this.g.getClass();
        int i7 = lw4.a;
        while (jx2Var.a() > 0) {
            int i8 = this.i;
            byte b2 = -1;
            jx2 jx2Var2 = this.c;
            int i9 = 3;
            j70 j70Var = this.b;
            int i10 = 4;
            int i11 = 0;
            int i12 = 1;
            if (i8 == 0) {
                byte[] bArr = jx2Var.a;
                int i13 = jx2Var.b;
                int i14 = jx2Var.c;
                while (true) {
                    if (i13 < i14) {
                        int i15 = i13 + 1;
                        int i16 = i9;
                        byte b3 = bArr[i13];
                        int i17 = b3 & 255;
                        if (this.k == 512 && ((65280 | (((byte) i17) & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520) {
                            if (!this.m) {
                                int i18 = i13 - 1;
                                jx2Var.G(i13);
                                byte[] bArr2 = j70Var.b;
                                if (jx2Var.a() < i12) {
                                    b = -1;
                                } else {
                                    jx2Var.e(i11, bArr2, i12);
                                    j70Var.q(i10);
                                    int i19 = j70Var.i(i12);
                                    int i20 = this.n;
                                    if (i20 == -1 || i19 == i20) {
                                        if (this.o != -1) {
                                            byte[] bArr3 = j70Var.b;
                                            if (jx2Var.a() >= i12) {
                                                jx2Var.e(i11, bArr3, i12);
                                                j70Var.q(2);
                                                i4 = 4;
                                                if (j70Var.i(4) != this.o) {
                                                    b = -1;
                                                } else {
                                                    jx2Var.G(i15);
                                                }
                                            }
                                        } else {
                                            i4 = 4;
                                        }
                                        byte[] bArr4 = j70Var.b;
                                        if (jx2Var.a() >= i4) {
                                            jx2Var.e(i11, bArr4, i4);
                                            j70Var.q(14);
                                            int i21 = j70Var.i(13);
                                            if (i21 < 7) {
                                                b = -1;
                                            } else {
                                                byte[] bArr5 = jx2Var.a;
                                                int i22 = jx2Var.c;
                                                int i23 = i18 + i21;
                                                if (i23 < i22) {
                                                    byte b4 = bArr5[i23];
                                                    b = -1;
                                                    if (b4 == -1) {
                                                        int i24 = i23 + 1;
                                                        if (i24 != i22) {
                                                            byte b5 = bArr5[i24];
                                                            if (((65280 | (b5 & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520 && ((b5 & 8) >> 3) == i19) {
                                                            }
                                                        }
                                                    } else if (b4 == 73 && ((i5 = i23 + 1) == i22 || (bArr5[i5] == 68 && ((i6 = i23 + 2) == i22 || bArr5[i6] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b = -1;
                                    }
                                }
                                i = 1;
                            }
                            this.p = (b3 & 8) >> 3;
                            this.l = (b3 & 1) == 0;
                            if (this.m) {
                                this.i = i16;
                                this.j = 0;
                            } else {
                                this.i = 1;
                                this.j = 0;
                            }
                            jx2Var.G(i15);
                        } else {
                            b = b2;
                            i = i12;
                        }
                        int i25 = this.k;
                        int i26 = i17 | i25;
                        if (i26 == 329) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.k = 768;
                        } else if (i26 == 511) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.k = 512;
                        } else if (i26 == 836) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.k = 1024;
                        } else if (i26 != 1075) {
                            c = 256;
                            if (i25 != 256) {
                                this.k = 256;
                                i2 = 3;
                                i3 = 0;
                                c2 = 2;
                            } else {
                                i2 = 3;
                                i3 = 0;
                                c2 = 2;
                            }
                            i12 = i;
                            b2 = b;
                            i10 = 4;
                            i11 = i3;
                            i9 = i2;
                        } else {
                            this.i = 2;
                            this.j = 3;
                            this.s = 0;
                            jx2Var2.G(0);
                            jx2Var.G(i15);
                        }
                        i13 = i15;
                        i12 = i;
                        b2 = b;
                        i10 = 4;
                        i11 = i3;
                        i9 = i2;
                    } else {
                        jx2Var.G(i13);
                    }
                }
            } else if (i8 != 1) {
                if (i8 == 2) {
                    byte[] bArr6 = jx2Var2.a;
                    int iMin = Math.min(jx2Var.a(), 10 - this.j);
                    jx2Var.e(this.j, bArr6, iMin);
                    int i27 = this.j + iMin;
                    this.j = i27;
                    if (i27 == 10) {
                        this.h.b(jx2Var2, 10, 0);
                        jx2Var2.G(6);
                        dj4 dj4Var = this.h;
                        int iT = jx2Var2.t() + 10;
                        this.i = 4;
                        this.j = 10;
                        this.u = dj4Var;
                        this.v = 0L;
                        this.s = iT;
                    }
                } else if (i8 == 3) {
                    int i28 = this.l ? 7 : 5;
                    byte[] bArr7 = j70Var.b;
                    int iMin2 = Math.min(jx2Var.a(), i28 - this.j);
                    jx2Var.e(this.j, bArr7, iMin2);
                    int i29 = this.j + iMin2;
                    this.j = i29;
                    if (i29 == i28) {
                        j70Var.q(0);
                        if (this.q) {
                            j70Var.t(10);
                        } else {
                            int i30 = j70Var.i(2) + 1;
                            if (i30 != 2) {
                                qi5.g("Detected audio object type: " + i30 + ", but assuming AAC LC.");
                                i30 = 2;
                            }
                            j70Var.t(5);
                            int i31 = j70Var.i(3);
                            int i32 = this.o;
                            byte[] bArr8 = {(byte) (((i30 << 3) & 248) | ((i32 >> 1) & 7)), (byte) (((i31 << 3) & 120) | ((i32 << 7) & 128))};
                            f fVarE = s55.e(bArr8);
                            lc1 lc1Var = new lc1();
                            lc1Var.a = this.f;
                            lc1Var.l = nl2.n("audio/mp4a-latm");
                            lc1Var.i = fVarE.a;
                            lc1Var.z = fVarE.c;
                            lc1Var.A = fVarE.b;
                            lc1Var.o = Collections.singletonList(bArr8);
                            lc1Var.d = this.d;
                            lc1Var.f = this.e;
                            mc1 mc1Var = new mc1(lc1Var);
                            this.r = 1024000000 / ((long) mc1Var.B);
                            this.g.d(mc1Var);
                            this.q = true;
                        }
                        j70Var.t(4);
                        int i33 = j70Var.i(13);
                        int i34 = i33 - 7;
                        if (this.l) {
                            i34 = i33 - 9;
                        }
                        dj4 dj4Var2 = this.g;
                        long j = this.r;
                        this.i = 4;
                        this.j = 0;
                        this.u = dj4Var2;
                        this.v = j;
                        this.s = i34;
                    }
                } else {
                    if (i8 != 4) {
                        throw new IllegalStateException();
                    }
                    int iMin3 = Math.min(jx2Var.a(), this.s - this.j);
                    this.u.b(jx2Var, iMin3, 0);
                    int i35 = this.j + iMin3;
                    this.j = i35;
                    if (i35 == this.s) {
                        r26.g(this.t != -9223372036854775807L);
                        this.u.a(this.t, 1, this.s, 0, null);
                        this.t += this.v;
                        this.i = 0;
                        this.j = 0;
                        this.k = 256;
                    }
                }
            } else if (jx2Var.a() != 0) {
                j70Var.b[0] = jx2Var.a[jx2Var.b];
                j70Var.q(2);
                int i36 = j70Var.i(4);
                int i37 = this.o;
                if (i37 == -1 || i36 == i37) {
                    if (!this.m) {
                        this.m = true;
                        this.n = this.p;
                        this.o = i36;
                    }
                    this.i = 3;
                    this.j = 0;
                } else {
                    this.m = false;
                    this.i = 0;
                    this.j = 0;
                    this.k = 256;
                }
            }
        }
    }

    @Override // defpackage.e11
    public final void d() {
        this.t = -9223372036854775807L;
        this.m = false;
        this.i = 0;
        this.j = 0;
        this.k = 256;
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.t = j;
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.f = cl4Var.e;
        cl4Var.b();
        dj4 dj4VarZ = w71Var.z(cl4Var.d, 1);
        this.g = dj4VarZ;
        this.u = dj4VarZ;
        if (!this.a) {
            this.h = new sv0();
            return;
        }
        cl4Var.a();
        cl4Var.b();
        dj4 dj4VarZ2 = w71Var.z(cl4Var.d, 5);
        this.h = dj4VarZ2;
        lc1 lc1Var = new lc1();
        cl4Var.b();
        lc1Var.a = cl4Var.e;
        lc1Var.l = nl2.n("application/id3");
        cd2.x(lc1Var, dj4VarZ2);
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
    }
}
