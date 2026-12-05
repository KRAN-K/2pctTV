package defpackage;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jj1 implements e11 {
    public static final double[] q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public dj4 b;
    public final mr3 c;
    public final jx2 d;
    public final k71 e;
    public final boolean[] f = new boolean[4];
    public final ij1 g;
    public long h;
    public boolean i;
    public boolean j;
    public long k;
    public long l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;

    /* JADX WARN: Type inference failed for: r1v1, types: [byte[], java.io.Serializable] */
    public jj1(mr3 mr3Var) {
        this.c = mr3Var;
        ij1 ij1Var = new ij1();
        ij1Var.d = new byte[128];
        this.g = ij1Var;
        if (mr3Var != null) {
            this.e = new k71(178);
            this.d = new jx2();
        } else {
            this.e = null;
            this.d = null;
        }
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0117  */
    /* JADX WARN: Code duplicated, block: B:63:0x0189  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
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
        ij1 ij1Var;
        k71 k71Var;
        int i;
        boolean z;
        boolean z2;
        int i2;
        float f;
        int i3;
        float f2;
        int i4;
        long j;
        r26.h(this.b);
        int i5 = jx2Var.b;
        int i6 = jx2Var.c;
        byte[] bArr = jx2Var.a;
        this.h += (long) jx2Var.a();
        boolean z3 = false;
        this.b.b(jx2Var, jx2Var.a(), 0);
        while (true) {
            int iD = jj5.d(bArr, i5, i6, this.f);
            ij1Var = this.g;
            k71Var = this.e;
            if (iD == i6) {
                break;
            }
            int i7 = iD + 3;
            int i8 = jx2Var.a[i7] & 255;
            int i9 = iD - i5;
            if (this.j) {
                i = i6;
            } else {
                if (i9 > 0) {
                    ij1Var.b(i5, bArr, iD);
                }
                ?? r12 = i9 < 0 ? -i9 : z3;
                if (ij1Var.c) {
                    ?? r15 = ij1Var.a - r12;
                    ij1Var.a = r15;
                    if (ij1Var.b == 0 && i8 == 181) {
                        ij1Var.b = r15;
                        i = i6;
                    } else {
                        ij1Var.c = z3;
                        String str = this.a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf((byte[]) ij1Var.d, ij1Var.a);
                        int i10 = bArrCopyOf[4] & 255;
                        byte b = bArrCopyOf[5];
                        i = i6;
                        int i11 = ((b & 255) >> 4) | (i10 << 4);
                        int i12 = (bArrCopyOf[6] & 255) | ((b & 15) << 8);
                        int i13 = (bArrCopyOf[7] & 240) >> 4;
                        if (i13 == 2) {
                            f = i12 * 4;
                            i3 = i11 * 3;
                        } else if (i13 != 3) {
                            if (i13 != 4) {
                                f2 = 1.0f;
                            } else {
                                f = i12 * 121;
                                i3 = i11 * 100;
                            }
                            lc1 lc1Var = new lc1();
                            lc1Var.a = str;
                            lc1Var.l = nl2.n("video/mpeg2");
                            lc1Var.r = i11;
                            lc1Var.s = i12;
                            lc1Var.v = f2;
                            lc1Var.o = Collections.singletonList(bArrCopyOf);
                            mc1 mc1Var = new mc1(lc1Var);
                            i4 = (bArrCopyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j = 0;
                            } else {
                                double d = q[i4];
                                byte b2 = bArrCopyOf[ij1Var.b + 9];
                                int i14 = (b2 & 96) >> 5;
                                int i15 = b2 & 31;
                                if (i14 != i15) {
                                    d *= (((double) i14) + 1.0d) / ((double) (i15 + 1));
                                }
                                j = (long) (1000000.0d / d);
                            }
                            Pair pairCreate = Pair.create(mc1Var, Long.valueOf(j));
                            this.b.d((mc1) pairCreate.first);
                            this.k = ((Long) pairCreate.second).longValue();
                            this.j = true;
                        } else {
                            f = i12 * 16;
                            i3 = i11 * 9;
                        }
                        f2 = f / i3;
                        lc1 lc1Var2 = new lc1();
                        lc1Var2.a = str;
                        lc1Var2.l = nl2.n("video/mpeg2");
                        lc1Var2.r = i11;
                        lc1Var2.s = i12;
                        lc1Var2.v = f2;
                        lc1Var2.o = Collections.singletonList(bArrCopyOf);
                        mc1 mc1Var2 = new mc1(lc1Var2);
                        i4 = (bArrCopyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                            j = 0;
                        } else {
                            j = 0;
                        }
                        Pair pairCreate2 = Pair.create(mc1Var2, Long.valueOf(j));
                        this.b.d((mc1) pairCreate2.first);
                        this.k = ((Long) pairCreate2.second).longValue();
                        this.j = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        ij1Var.c = true;
                    }
                }
                ij1Var.b(0, ij1.e, 3);
            }
            if (k71Var == null) {
                z = true;
            } else {
                if (i9 > 0) {
                    k71Var.a(i5, bArr, iD);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (k71Var.e(i2)) {
                    int iJ = jj5.j(k71Var.c, (byte[]) k71Var.f);
                    int i16 = lw4.a;
                    byte[] bArr2 = (byte[]) k71Var.f;
                    jx2 jx2Var2 = this.d;
                    jx2Var2.E(iJ, bArr2);
                    this.c.a(this.n, jx2Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (jx2Var.a[iD + 2] == 1) {
                        k71Var.h(i8);
                    }
                } else {
                    z = true;
                }
            }
            if (i8 == 0 || i8 == 179) {
                int i17 = i - iD;
                if (this.p && this.j) {
                    long j2 = this.n;
                    if (j2 != -9223372036854775807L) {
                        this.b.a(j2, this.o ? 1 : 0, ((int) (this.h - this.m)) - i17, i17, null);
                    }
                }
                if (!this.i || this.p) {
                    this.m = this.h - ((long) i17);
                    long j3 = this.l;
                    if (j3 == -9223372036854775807L) {
                        long j4 = this.n;
                        j3 = j4 != -9223372036854775807L ? j4 + this.k : -9223372036854775807L;
                    }
                    this.n = j3;
                    z3 = false;
                    this.o = false;
                    this.l = -9223372036854775807L;
                    z2 = true;
                    this.i = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                this.p = i8 == 0 ? z2 : z3;
            } else {
                if (i8 == 184) {
                    this.o = z;
                }
                z3 = false;
            }
            i5 = i7;
            i6 = i;
        }
        if (!this.j) {
            ij1Var.b(i5, bArr, i6);
        }
        if (k71Var != null) {
            k71Var.a(i5, bArr, i6);
        }
    }

    @Override // defpackage.e11
    public final void d() {
        jj5.b(this.f);
        ij1 ij1Var = this.g;
        ij1Var.c = false;
        ij1Var.a = 0;
        ij1Var.b = 0;
        k71 k71Var = this.e;
        if (k71Var != null) {
            k71Var.g();
        }
        this.h = 0L;
        this.i = false;
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
    }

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
    public final void e(boolean z) {
        r26.h(this.b);
        if (z) {
            boolean z2 = this.o;
            this.b.a(this.n, z2 ? 1 : 0, (int) (this.h - this.m), 0, null);
        }
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.l = j;
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.a = cl4Var.e;
        cl4Var.b();
        this.b = w71Var.z(cl4Var.d, 2);
        mr3 mr3Var = this.c;
        if (mr3Var != null) {
            mr3Var.b(w71Var, cl4Var);
        }
    }
}
