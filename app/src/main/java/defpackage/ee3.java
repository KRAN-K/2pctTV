package defpackage;

import android.util.SparseArray;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ee3 implements u71 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public xa1 i;
    public w71 j;
    public boolean k;
    public final xb4 a = new xb4(0);
    public final jx2 c = new jx2(4096);
    public final SparseArray b = new SparseArray();
    public final ce3 d = new ce3(0);

    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: e11
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: e11
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r27v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: v71
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: j70
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: j70
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r27v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: v71
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 v71, new type: v71
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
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
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        xb4 xb4Var;
        e11 jj1Var;
        long j;
        r26.h(this.j);
        long length = v71Var.getLength();
        long j2 = -9223372036854775807L;
        ce3 ce3Var = this.d;
        if (length != -1 && !ce3Var.d) {
            xb4 xb4Var2 = ce3Var.b;
            jx2 jx2Var = ce3Var.c;
            if (!ce3Var.f) {
                long length2 = v71Var.getLength();
                int iMin = (int) Math.min(20000L, length2);
                long j3 = length2 - ((long) iMin);
                if (v71Var.getPosition() != j3) {
                    za1Var.a = j3;
                    return 1;
                }
                jx2Var.D(iMin);
                v71Var.q();
                v71Var.d(0, jx2Var.a, iMin);
                int i = jx2Var.b;
                for (int i2 = jx2Var.c - 4; i2 >= i; i2--) {
                    if (ce3.b(i2, jx2Var.a) == 442) {
                        jx2Var.G(i2 + 4);
                        long jC = ce3.c(jx2Var);
                        if (jC != -9223372036854775807L) {
                            j2 = jC;
                            break;
                        }
                    }
                }
                ce3Var.h = j2;
                ce3Var.f = true;
                return 0;
            }
            if (ce3Var.h == -9223372036854775807L) {
                ce3Var.a(v71Var);
                return 0;
            }
            if (ce3Var.e) {
                long j4 = ce3Var.g;
                if (j4 == -9223372036854775807L) {
                    ce3Var.a(v71Var);
                    return 0;
                }
                ce3Var.i = xb4Var2.c(ce3Var.h) - xb4Var2.b(j4);
                ce3Var.a(v71Var);
                return 0;
            }
            int iMin2 = (int) Math.min(20000L, v71Var.getLength());
            long j5 = 0;
            if (v71Var.getPosition() != j5) {
                za1Var.a = j5;
                return 1;
            }
            jx2Var.D(iMin2);
            v71Var.q();
            v71Var.d(0, jx2Var.a, iMin2);
            int i3 = jx2Var.c;
            for (int i4 = jx2Var.b; i4 < i3 - 3; i4++) {
                if (ce3.b(i4, jx2Var.a) == 442) {
                    jx2Var.G(i4 + 4);
                    long jC2 = ce3.c(jx2Var);
                    if (jC2 != -9223372036854775807L) {
                        j = jC2;
                        ce3Var.g = j;
                        ce3Var.e = true;
                        return 0;
                    }
                }
            }
            j = -9223372036854775807L;
            ce3Var.g = j;
            ce3Var.e = true;
            return 0;
        }
        if (!this.k) {
            this.k = true;
            long j6 = ce3Var.i;
            if (j6 != -9223372036854775807L) {
                xa1 xa1Var = new xa1(new jv5(19), new t65(ce3Var.b), j6, j6 + 1, 0L, length, 188L, 1000);
                this.i = xa1Var;
                this.j.A(xa1Var.a);
            } else {
                this.j.A(new cn(j6));
            }
        }
        xa1 xa1Var2 = this.i;
        if (xa1Var2 != null && xa1Var2.c != null) {
            return xa1Var2.b(v71Var, za1Var);
        }
        v71Var.q();
        long jK = length != -1 ? length - v71Var.k() : -1L;
        if (jK != -1 && jK < 4) {
            return -1;
        }
        jx2 jx2Var2 = this.c;
        if (!v71Var.j(jx2Var2.a, 0, r9, true)) {
            return -1;
        }
        jx2Var2.G(0);
        int iG = jx2Var2.g();
        if (iG == 441) {
            return -1;
        }
        if (iG == 442) {
            v71Var.d(0, jx2Var2.a, 10);
            jx2Var2.G(9);
            v71Var.s((jx2Var2.u() & 7) + 14);
            return 0;
        }
        if (iG == 443) {
            v71Var.d(0, jx2Var2.a, 2);
            jx2Var2.G(0);
            v71Var.s(jx2Var2.A() + 6);
            return 0;
        }
        if (((iG & (-256)) >> 8) != 1) {
            v71Var.s(1);
            return 0;
        }
        int i5 = iG & 255;
        SparseArray sparseArray = this.b;
        de3 de3Var = (de3) sparseArray.get(i5);
        if (!this.e) {
            if (de3Var == null) {
                if (i5 == 189) {
                    jj1Var = new k2();
                    this.f = true;
                    this.h = v71Var.getPosition();
                } else if ((iG & 224) == 192) {
                    jj1Var = new jn2(null, 0);
                    this.f = true;
                    this.h = v71Var.getPosition();
                } else if ((iG & 240) == 224) {
                    jj1Var = new jj1(null);
                    this.g = true;
                    this.h = v71Var.getPosition();
                } else {
                    jj1Var = null;
                }
                if (jj1Var != null) {
                    jj1Var.g(this.j, new cl4(i5, 256));
                    de3Var = new de3(jj1Var, this.a);
                    sparseArray.put(i5, de3Var);
                }
            }
            if (v71Var.getPosition() > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = true;
                this.j.r();
            }
        }
        v71Var.d(0, jx2Var2.a, 2);
        jx2Var2.G(0);
        int iA = jx2Var2.A() + 6;
        if (de3Var == null) {
            v71Var.s(iA);
            return 0;
        }
        jx2Var2.D(iA);
        v71Var.readFully(jx2Var2.a, 0, iA);
        jx2Var2.G(6);
        e11 e11Var = de3Var.a;
        j70 j70Var = de3Var.c;
        jx2Var2.e(0, j70Var.b, 3);
        j70Var.q(0);
        j70Var.t(8);
        de3Var.d = j70Var.h();
        de3Var.e = j70Var.h();
        j70Var.t(6);
        jx2Var2.e(0, j70Var.b, j70Var.i(8));
        j70Var.q(0);
        xb4 xb4Var3 = de3Var.b;
        de3Var.g = 0L;
        if (de3Var.d) {
            j70Var.t(r9);
            long jI = ((long) j70Var.i(3)) << 30;
            j70Var.t(1);
            long jI2 = jI | ((long) (j70Var.i(15) << 15));
            j70Var.t(1);
            long jI3 = jI2 | ((long) j70Var.i(15));
            j70Var.t(1);
            if (de3Var.f || !de3Var.e) {
                xb4Var = xb4Var3;
            } else {
                j70Var.t(4);
                long jI4 = ((long) j70Var.i(3)) << 30;
                j70Var.t(1);
                xb4Var = xb4Var3;
                long jI5 = ((long) (j70Var.i(15) << 15)) | jI4;
                j70Var.t(1);
                long jI6 = jI5 | ((long) j70Var.i(15));
                j70Var.t(1);
                xb4Var.b(jI6);
                de3Var.f = true;
            }
            de3Var.g = xb4Var.b(jI3);
        }
        e11Var.f(r9, de3Var.g);
        e11Var.b(jx2Var2);
        e11Var.e(false);
        jx2Var2.F(jx2Var2.a.length);
        return 0;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        mq0 mq0Var = (mq0) v71Var;
        mq0Var.j(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            mq0Var.a(bArr[13] & 7, false);
            mq0Var.j(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        long j3;
        SparseArray sparseArray = this.b;
        xb4 xb4Var = this.a;
        synchronized (xb4Var) {
            j3 = xb4Var.b;
        }
        boolean z = j3 == -9223372036854775807L;
        if (!z) {
            long jD = xb4Var.d();
            z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
        }
        if (z) {
            xb4Var.f(j2);
        }
        xa1 xa1Var = this.i;
        if (xa1Var != null) {
            xa1Var.d(j2);
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            de3 de3Var = (de3) sparseArray.valueAt(i);
            de3Var.f = false;
            de3Var.a.d();
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.j = w71Var;
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
