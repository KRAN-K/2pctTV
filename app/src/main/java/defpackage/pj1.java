package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pj1 implements e11 {
    public final mr3 a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public dj4 j;
    public oj1 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final k71 d = new k71(7);
    public final k71 e = new k71(8);
    public final k71 f = new k71(6);
    public long m = -9223372036854775807L;
    public final jx2 o = new jx2();

    public pj1(mr3 mr3Var, boolean z, boolean z2) {
        this.a = mr3Var;
        this.b = z;
        this.c = z2;
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137  */
    public final void a(int i, byte[] bArr, int i2) {
        boolean zH;
        boolean zH2;
        boolean z;
        boolean z2;
        int iM;
        int i3;
        int iN;
        int iN2;
        int i4;
        int iN3;
        if (!this.l || this.k.c) {
            this.d.a(i, bArr, i2);
            this.e.a(i, bArr, i2);
        }
        this.f.a(i, bArr, i2);
        oj1 oj1Var = this.k;
        SparseArray sparseArray = oj1Var.e;
        j70 j70Var = oj1Var.f;
        if (oj1Var.k) {
            int i5 = i2 - i;
            byte[] bArr2 = oj1Var.g;
            int length = bArr2.length;
            int i6 = oj1Var.h + i5;
            if (length < i6) {
                oj1Var.g = Arrays.copyOf(bArr2, i6 * 2);
            }
            System.arraycopy(bArr, i, oj1Var.g, oj1Var.h, i5);
            int i7 = oj1Var.h + i5;
            oj1Var.h = i7;
            j70Var.b = oj1Var.g;
            j70Var.d = 0;
            j70Var.c = i7;
            j70Var.e = 0;
            j70Var.a();
            if (j70Var.d(8)) {
                j70Var.s();
                int i8 = j70Var.i(2);
                j70Var.t(5);
                if (j70Var.e()) {
                    j70Var.m();
                    if (j70Var.e()) {
                        int iM2 = j70Var.m();
                        if (!oj1Var.c) {
                            oj1Var.k = false;
                            nj1 nj1Var = oj1Var.n;
                            nj1Var.e = iM2;
                            nj1Var.b = true;
                            return;
                        }
                        if (j70Var.e()) {
                            int iM3 = j70Var.m();
                            if (sparseArray.indexOfKey(iM3) < 0) {
                                oj1Var.k = false;
                                return;
                            }
                            bp2 bp2Var = (bp2) sparseArray.get(iM3);
                            SparseArray sparseArray2 = oj1Var.d;
                            int i9 = bp2Var.a;
                            boolean z3 = bp2Var.b;
                            cp2 cp2Var = (cp2) sparseArray2.get(i9);
                            boolean z4 = cp2Var.j;
                            int i10 = cp2Var.n;
                            int i11 = cp2Var.l;
                            if (z4) {
                                if (!j70Var.d(2)) {
                                    return;
                                } else {
                                    j70Var.t(2);
                                }
                            }
                            if (j70Var.d(i11)) {
                                int i12 = j70Var.i(i11);
                                if (!cp2Var.k) {
                                    if (j70Var.d(1)) {
                                        zH = j70Var.h();
                                        if (!zH) {
                                            zH2 = false;
                                        } else {
                                            if (!j70Var.d(1)) {
                                                return;
                                            }
                                            zH2 = j70Var.h();
                                            z = true;
                                        }
                                        if (oj1Var.i == 5) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            iM = 0;
                                        } else if (!j70Var.e()) {
                                            return;
                                        } else {
                                            iM = j70Var.m();
                                        }
                                        i3 = cp2Var.m;
                                        if (i3 == 0) {
                                            if (i3 == 1 || cp2Var.o) {
                                                iN = 0;
                                                iN2 = 0;
                                                i4 = 0;
                                            } else {
                                                if (!j70Var.e()) {
                                                    return;
                                                }
                                                iN3 = j70Var.n();
                                                if (!z3 || zH) {
                                                    iN = 0;
                                                    iN2 = 0;
                                                } else {
                                                    if (!j70Var.e()) {
                                                        return;
                                                    }
                                                    iN2 = j70Var.n();
                                                    iN = 0;
                                                }
                                                i4 = 0;
                                            }
                                            nj1 nj1Var2 = oj1Var.n;
                                            nj1Var2.c = cp2Var;
                                            nj1Var2.d = i8;
                                            nj1Var2.e = iM2;
                                            nj1Var2.f = i12;
                                            nj1Var2.g = iM3;
                                            nj1Var2.h = zH;
                                            nj1Var2.i = z;
                                            nj1Var2.j = zH2;
                                            nj1Var2.k = z2;
                                            nj1Var2.l = iM;
                                            nj1Var2.m = i4;
                                            nj1Var2.n = iN;
                                            nj1Var2.o = iN3;
                                            nj1Var2.p = iN2;
                                            nj1Var2.a = true;
                                            nj1Var2.b = true;
                                            oj1Var.k = false;
                                        }
                                        if (!j70Var.d(i10)) {
                                            return;
                                        }
                                        i4 = j70Var.i(i10);
                                        if (z3 || zH) {
                                            iN = 0;
                                        } else if (!j70Var.e()) {
                                            return;
                                        } else {
                                            iN = j70Var.n();
                                        }
                                        iN2 = 0;
                                        iN3 = 0;
                                        nj1 nj1Var3 = oj1Var.n;
                                        nj1Var3.c = cp2Var;
                                        nj1Var3.d = i8;
                                        nj1Var3.e = iM2;
                                        nj1Var3.f = i12;
                                        nj1Var3.g = iM3;
                                        nj1Var3.h = zH;
                                        nj1Var3.i = z;
                                        nj1Var3.j = zH2;
                                        nj1Var3.k = z2;
                                        nj1Var3.l = iM;
                                        nj1Var3.m = i4;
                                        nj1Var3.n = iN;
                                        nj1Var3.o = iN3;
                                        nj1Var3.p = iN2;
                                        nj1Var3.a = true;
                                        nj1Var3.b = true;
                                        oj1Var.k = false;
                                    }
                                    return;
                                }
                                zH = false;
                                zH2 = false;
                                z = zH2;
                                if (oj1Var.i == 5) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    iM = 0;
                                } else if (!j70Var.e()) {
                                    return;
                                } else {
                                    iM = j70Var.m();
                                }
                                i3 = cp2Var.m;
                                if (i3 == 0) {
                                    if (i3 == 1) {
                                    }
                                    iN = 0;
                                    iN2 = 0;
                                    i4 = 0;
                                } else {
                                    if (!j70Var.d(i10)) {
                                        return;
                                    }
                                    i4 = j70Var.i(i10);
                                    if (z3) {
                                        iN = 0;
                                    } else {
                                        iN = 0;
                                    }
                                    iN2 = 0;
                                }
                                iN3 = 0;
                                nj1 nj1Var4 = oj1Var.n;
                                nj1Var4.c = cp2Var;
                                nj1Var4.d = i8;
                                nj1Var4.e = iM2;
                                nj1Var4.f = i12;
                                nj1Var4.g = iM3;
                                nj1Var4.h = zH;
                                nj1Var4.i = z;
                                nj1Var4.j = zH2;
                                nj1Var4.k = z2;
                                nj1Var4.l = iM;
                                nj1Var4.m = i4;
                                nj1Var4.n = iN;
                                nj1Var4.o = iN3;
                                nj1Var4.p = iN2;
                                nj1Var4.a = true;
                                nj1Var4.b = true;
                                oj1Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:89:0x026a  */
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
        int i;
        int i2;
        byte[] bArr;
        int i3;
        long j;
        boolean z;
        long j2;
        int i4;
        long j3;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        r26.h(this.j);
        int i9 = lw4.a;
        int i10 = jx2Var.b;
        int i11 = jx2Var.c;
        byte[] bArr2 = jx2Var.a;
        this.g += (long) jx2Var.a();
        int i12 = 0;
        this.j.b(jx2Var, jx2Var.a(), 0);
        while (true) {
            int iD = jj5.d(bArr2, i10, i11, this.h);
            if (iD == i11) {
                a(i10, bArr2, i11);
                return;
            }
            int i13 = iD + 3;
            int i14 = bArr2[i13] & 31;
            int i15 = iD - i10;
            if (i15 > 0) {
                a(i10, bArr2, iD);
            }
            int i16 = i11 - iD;
            long j4 = this.g - ((long) i16);
            int i17 = i15 < 0 ? -i15 : i12;
            long j5 = this.m;
            boolean z3 = this.l;
            k71 k71Var = this.d;
            k71 k71Var2 = this.e;
            if (!z3 || this.k.c) {
                k71Var.e(i17);
                k71Var2.e(i17);
                if (this.l) {
                    i = i16;
                    i2 = i11;
                    bArr = bArr2;
                    i3 = i13;
                    j = j4;
                    if (k71Var.e) {
                        cp2 cp2VarG = jj5.g(3, (byte[]) k71Var.f, k71Var.c);
                        this.k.d.append(cp2VarG.d, cp2VarG);
                        k71Var.g();
                    } else if (k71Var2.e) {
                        j70 j70Var = new j70((byte[]) k71Var2.f, 4, k71Var2.c);
                        int iM = j70Var.m();
                        int iM2 = j70Var.m();
                        j70Var.s();
                        this.k.e.append(iM, new bp2(iM, iM2, j70Var.h()));
                        k71Var2.g();
                    }
                } else if (k71Var.e && k71Var2.e) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf((byte[]) k71Var.f, k71Var.c));
                    arrayList.add(Arrays.copyOf((byte[]) k71Var2.f, k71Var2.c));
                    i = i16;
                    cp2 cp2VarG2 = jj5.g(3, (byte[]) k71Var.f, k71Var.c);
                    i2 = i11;
                    bArr = bArr2;
                    j70 j70Var2 = new j70((byte[]) k71Var2.f, 4, k71Var2.c);
                    int iM3 = j70Var2.m();
                    int iM4 = j70Var2.m();
                    j70Var2.s();
                    bp2 bp2Var = new bp2(iM3, iM4, j70Var2.h());
                    i3 = i13;
                    String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(cp2VarG2.a), Integer.valueOf(cp2VarG2.b), Integer.valueOf(cp2VarG2.c));
                    dj4 dj4Var = this.j;
                    lc1 lc1Var = new lc1();
                    j = j4;
                    lc1Var.a = this.i;
                    lc1Var.l = nl2.n("video/avc");
                    lc1Var.i = str;
                    lc1Var.r = cp2VarG2.e;
                    lc1Var.s = cp2VarG2.f;
                    lc1Var.y = new rc0(cp2VarG2.p, cp2VarG2.q, cp2VarG2.r, cp2VarG2.h + 8, cp2VarG2.i + 8, null);
                    lc1Var.v = cp2VarG2.g;
                    lc1Var.o = arrayList;
                    lc1Var.n = cp2VarG2.s;
                    cd2.x(lc1Var, dj4Var);
                    this.l = true;
                    this.k.d.append(cp2VarG2.d, cp2VarG2);
                    this.k.e.append(iM3, bp2Var);
                    k71Var.g();
                    k71Var2.g();
                } else {
                    i = i16;
                    i2 = i11;
                    bArr = bArr2;
                    i3 = i13;
                    j = j4;
                }
            } else {
                i = i16;
                i2 = i11;
                bArr = bArr2;
                i3 = i13;
                j = j4;
            }
            k71 k71Var3 = this.f;
            if (k71Var3.e(i17)) {
                int iJ = jj5.j(k71Var3.c, (byte[]) k71Var3.f);
                byte[] bArr3 = (byte[]) k71Var3.f;
                jx2 jx2Var2 = this.o;
                jx2Var2.E(iJ, bArr3);
                jx2Var2.G(4);
                j66.a(j5, jx2Var2, this.a.c);
            }
            oj1 oj1Var = this.k;
            boolean z4 = this.l;
            if (oj1Var.i == 9) {
                if (z4 && oj1Var.o) {
                    j2 = oj1Var.j;
                    i4 = i + ((int) (j - j2));
                    j3 = oj1Var.q;
                    if (j3 != -9223372036854775807L) {
                        oj1Var.a.a(j3, oj1Var.r ? 1 : 0, (int) (j2 - oj1Var.p), i4, null);
                    }
                }
                oj1Var.p = oj1Var.j;
                oj1Var.q = oj1Var.l;
                z = false;
                oj1Var.r = false;
                oj1Var.o = true;
            } else {
                if (oj1Var.c) {
                    nj1 nj1Var = oj1Var.n;
                    nj1 nj1Var2 = oj1Var.m;
                    if (nj1Var.a) {
                        if (nj1Var2.a) {
                            cp2 cp2Var = nj1Var.c;
                            r26.h(cp2Var);
                            cp2 cp2Var2 = nj1Var2.c;
                            r26.h(cp2Var2);
                            int i18 = cp2Var2.m;
                            if (nj1Var.f != nj1Var2.f || nj1Var.g != nj1Var2.g || nj1Var.h != nj1Var2.h || ((nj1Var.i && nj1Var2.i && nj1Var.j != nj1Var2.j) || (((i6 = nj1Var.d) != (i7 = nj1Var2.d) && (i6 == 0 || i7 == 0)) || (((i8 = cp2Var.m) == 0 && i18 == 0 && (nj1Var.m != nj1Var2.m || nj1Var.n != nj1Var2.n)) || ((i8 == 1 && i18 == 1 && (nj1Var.o != nj1Var2.o || nj1Var.p != nj1Var2.p)) || (z2 = nj1Var.k) != nj1Var2.k || (z2 && nj1Var.l != nj1Var2.l)))))) {
                            }
                        }
                        if (z4) {
                            j2 = oj1Var.j;
                            i4 = i + ((int) (j - j2));
                            j3 = oj1Var.q;
                            if (j3 != -9223372036854775807L) {
                                oj1Var.a.a(j3, oj1Var.r ? 1 : 0, (int) (j2 - oj1Var.p), i4, null);
                            }
                        }
                        oj1Var.p = oj1Var.j;
                        oj1Var.q = oj1Var.l;
                        z = false;
                        oj1Var.r = false;
                        oj1Var.o = true;
                    }
                }
                z = false;
            }
            oj1Var.a();
            if (oj1Var.r) {
                this.n = z;
            }
            long j6 = this.m;
            if (!this.l || this.k.c) {
                k71Var.h(i14);
                k71Var2.h(i14);
            }
            k71Var3.h(i14);
            oj1 oj1Var2 = this.k;
            boolean z5 = this.n;
            oj1Var2.i = i14;
            oj1Var2.l = j6;
            oj1Var2.j = j;
            oj1Var2.s = z5;
            if ((oj1Var2.b && i14 == 1) || (oj1Var2.c && (i14 == 5 || i14 == 1 || i14 == 2))) {
                nj1 nj1Var3 = oj1Var2.m;
                oj1Var2.m = oj1Var2.n;
                oj1Var2.n = nj1Var3;
                i5 = 0;
                nj1Var3.b = false;
                nj1Var3.a = false;
                oj1Var2.h = 0;
                oj1Var2.k = true;
            } else {
                i5 = 0;
            }
            i12 = i5;
            i11 = i2;
            bArr2 = bArr;
            i10 = i3;
        }
    }

    @Override // defpackage.e11
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        jj5.b(this.h);
        this.d.g();
        this.e.g();
        this.f.g();
        oj1 oj1Var = this.k;
        if (oj1Var != null) {
            oj1Var.k = false;
            oj1Var.o = false;
            nj1 nj1Var = oj1Var.n;
            nj1Var.b = false;
            nj1Var.a = false;
        }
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
        r26.h(this.j);
        int i = lw4.a;
        if (z) {
            oj1 oj1Var = this.k;
            long j = this.g;
            oj1Var.a();
            oj1Var.j = j;
            long j2 = oj1Var.q;
            if (j2 != -9223372036854775807L) {
                boolean z2 = oj1Var.r;
                oj1Var.a.a(j2, z2 ? 1 : 0, (int) (j - oj1Var.p), 0, null);
            }
            oj1Var.o = false;
        }
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.m = j;
        this.n = ((i & 2) != 0) | this.n;
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.i = cl4Var.e;
        cl4Var.b();
        dj4 dj4VarZ = w71Var.z(cl4Var.d, 2);
        this.j = dj4VarZ;
        this.k = new oj1(dj4VarZ, this.b, this.c);
        this.a.b(w71Var, cl4Var);
    }
}
