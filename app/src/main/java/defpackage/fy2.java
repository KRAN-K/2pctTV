package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fy2 implements dl4 {
    public final e11 a;
    public final j70 b = new j70(new byte[10], 10);
    public int c = 0;
    public int d;
    public xb4 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    public fy2(e11 e11Var) {
        this.a = e11Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [j70] */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [e11] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.dl4
    public final void a(int i, jx2 jx2Var) {
        int i2;
        ?? r6;
        int i3;
        r26.h(this.e);
        int i4 = i & 1;
        ?? r3 = this.a;
        int i5 = 2;
        ?? r7 = 0;
        if (i4 != 0) {
            int i6 = this.c;
            if (i6 != 0 && i6 != 1) {
                if (i6 == 2) {
                    qi5.g("Unexpected start indicator reading extended header");
                } else {
                    if (i6 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.j != -1) {
                        qi5.g("Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    r3.e(jx2Var.c == 0);
                }
            }
            this.c = 1;
            this.d = 0;
        }
        int i7 = i;
        while (jx2Var.a() > 0) {
            int i8 = this.c;
            if (i8 != 0) {
                ?? r10 = this.b;
                if (i8 != 1) {
                    if (i8 == i5) {
                        if (b(jx2Var, r10.b, Math.min(10, this.i)) && b(jx2Var, null, this.i)) {
                            r10.q(r7);
                            this.l = -9223372036854775807L;
                            if (this.f) {
                                r10.t(4);
                                long jI = ((long) r10.i(3)) << 30;
                                r10.t(1);
                                long jI2 = ((long) (r10.i(15) << 15)) | jI;
                                r10.t(1);
                                long jI3 = jI2 | ((long) r10.i(15));
                                r10.t(1);
                                if (!this.h && this.g) {
                                    r10.t(4);
                                    long jI4 = ((long) r10.i(3)) << 30;
                                    r10.t(1);
                                    long jI5 = jI4 | ((long) (r10.i(15) << 15));
                                    r10.t(1);
                                    long jI6 = jI5 | ((long) r10.i(15));
                                    r10.t(1);
                                    this.e.b(jI6);
                                    this.h = true;
                                }
                                this.l = this.e.b(jI3);
                            }
                            i7 |= this.k ? 4 : 0;
                            r3.f(i7, this.l);
                            this.c = 3;
                            this.d = 0;
                            r7 = 0;
                            i5 = 2;
                        }
                    } else {
                        if (i8 != 3) {
                            throw new IllegalStateException();
                        }
                        int iA = jx2Var.a();
                        int i9 = this.j;
                        ?? r11 = i9 == -1 ? r7 : iA - i9;
                        if (r11 > 0) {
                            iA -= r11;
                            jx2Var.F(jx2Var.b + iA);
                        }
                        r3.b(jx2Var);
                        int i10 = this.j;
                        if (i10 != -1) {
                            int i11 = i10 - iA;
                            this.j = i11;
                            if (i11 == 0) {
                                r3.e(r7);
                                this.c = 1;
                                this.d = r7;
                            }
                        }
                    }
                    i2 = i5;
                    r6 = r7;
                } else {
                    ?? r8 = r7;
                    if (b(jx2Var, r10.b, 9)) {
                        r10.q(r8 == true ? 1 : 0);
                        int i12 = r10.i(24);
                        if (i12 != 1) {
                            cd2.w(i12, "Unexpected start code prefix: ");
                            this.j = -1;
                            i3 = 0;
                            i2 = 2;
                        } else {
                            r10.t(8);
                            int i13 = r10.i(16);
                            r10.t(5);
                            this.k = r10.h();
                            i2 = 2;
                            r10.t(2);
                            this.f = r10.h();
                            this.g = r10.h();
                            r10.t(6);
                            int i14 = r10.i(8);
                            this.i = i14;
                            if (i13 == 0) {
                                this.j = -1;
                            } else {
                                int i15 = (i13 - 3) - i14;
                                this.j = i15;
                                if (i15 < 0) {
                                    qi5.g("Found negative packet payload size: " + this.j);
                                    this.j = -1;
                                }
                            }
                            i3 = 2;
                        }
                        this.c = i3;
                        r6 = 0;
                        this.d = 0;
                    } else {
                        i2 = 2;
                        r6 = r8;
                    }
                }
            } else {
                i2 = i5;
                r6 = r7;
                jx2Var.H(jx2Var.a());
            }
            r7 = r6;
            i5 = i2;
        }
    }

    public final boolean b(jx2 jx2Var, byte[] bArr, int i) {
        int iMin = Math.min(jx2Var.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            jx2Var.H(iMin);
        } else {
            jx2Var.e(this.d, bArr, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    @Override // defpackage.dl4
    public final void c(xb4 xb4Var, w71 w71Var, cl4 cl4Var) {
        this.e = xb4Var;
        this.a.g(w71Var, cl4Var);
    }

    @Override // defpackage.dl4
    public final void d() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }
}
