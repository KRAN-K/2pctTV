package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gw3 implements jd2, u52 {
    public final in0 R;
    public final an0 S;
    public final pj4 T;
    public final q52 U;
    public final fj2 V;
    public final bj4 W;
    public final long Y;
    public final mc1 a0;
    public final boolean b0;
    public boolean c0;
    public byte[] d0;
    public int e0;
    public final ArrayList X = new ArrayList();
    public final a62 Z = new a62("SingleSampleMediaPeriod");

    public gw3(in0 in0Var, an0 an0Var, pj4 pj4Var, mc1 mc1Var, long j, q52 q52Var, fj2 fj2Var, boolean z) {
        this.R = in0Var;
        this.S = an0Var;
        this.T = pj4Var;
        this.a0 = mc1Var;
        this.Y = j;
        this.U = q52Var;
        this.V = fj2Var;
        this.b0 = z;
        this.W = new bj4(new aj4("", mc1Var));
    }

    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < p71VarArr.length; i++) {
            no3 no3Var = no3VarArr[i];
            ArrayList arrayList = this.X;
            if (no3Var != null && (p71VarArr[i] == null || !zArr[i])) {
                arrayList.remove(no3Var);
                no3VarArr[i] = null;
            }
            if (no3VarArr[i] == null && p71VarArr[i] != null) {
                ew3 ew3Var = new ew3(this);
                arrayList.add(ew3Var);
                no3VarArr[i] = ew3Var;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // defpackage.zr3
    public final long d() {
        return (this.c0 || this.Z.d()) ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.zr3
    public final boolean h() {
        return this.Z.d();
    }

    @Override // defpackage.jd2
    public final long i(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X;
            if (i >= arrayList.size()) {
                return j;
            }
            ew3 ew3Var = (ew3) arrayList.get(i);
            if (ew3Var.R == 2) {
                ew3Var.R = 1;
            }
            i++;
        }
    }

    @Override // defpackage.jd2
    public final long m() {
        return -9223372036854775807L;
    }

    @Override // defpackage.jd2
    public final void n(id2 id2Var, long j) {
        id2Var.f(this);
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        return this.W;
    }

    @Override // defpackage.u52
    public final void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
        fw3 fw3Var = (fw3) x52Var;
        k04 k04Var = fw3Var.T;
        r52 r52Var = new r52(fw3Var.R, k04Var.T, k04Var.U, j2, k04Var.S);
        this.U.getClass();
        this.V.c(r52Var, 1, -1, null, 0, null, 0L, this.Y);
    }

    @Override // defpackage.u52
    public final void onLoadCompleted(x52 x52Var, long j, long j2) {
        fw3 fw3Var = (fw3) x52Var;
        this.e0 = (int) fw3Var.T.S;
        byte[] bArr = fw3Var.U;
        bArr.getClass();
        this.d0 = bArr;
        this.c0 = true;
        k04 k04Var = fw3Var.T;
        r52 r52Var = new r52(fw3Var.R, k04Var.T, k04Var.U, j2, this.e0);
        this.U.getClass();
        this.V.e(r52Var, 1, -1, this.a0, 0, null, 0L, this.Y);
    }

    @Override // defpackage.u52
    public final v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        v52 v52Var;
        fw3 fw3Var = (fw3) x52Var;
        k04 k04Var = fw3Var.T;
        r52 r52Var = new r52(fw3Var.R, k04Var.T, k04Var.U, j2, k04Var.S);
        lw4.e0(this.Y);
        jf4 jf4Var = new jf4(iOException, i, 7);
        q52 q52Var = this.U;
        long j3 = q52Var.j(jf4Var);
        boolean z = j3 == -9223372036854775807L || i >= q52Var.m(1);
        if (this.b0 && z) {
            qi5.h("Loading failed, treating as end-of-stream.", iOException);
            this.c0 = true;
            v52Var = a62.e;
        } else {
            v52Var = j3 != -9223372036854775807L ? new v52(0, j3) : a62.f;
        }
        v52 v52Var2 = v52Var;
        this.V.g(r52Var, 1, -1, this.a0, 0, null, 0L, this.Y, iOException, !v52Var2.a());
        return v52Var2;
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
    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        if (this.c0) {
            return false;
        }
        a62 a62Var = this.Z;
        if (a62Var.d() || a62Var.c()) {
            return false;
        }
        bn0 bn0VarI = this.S.I();
        pj4 pj4Var = this.T;
        if (pj4Var != null) {
            bn0VarI.f(pj4Var);
        }
        in0 in0Var = this.R;
        fw3 fw3Var = new fw3(bn0VarI, in0Var);
        a62Var.f(fw3Var, this, this.U.m(1));
        this.V.j(new r52(fw3Var.R, in0Var), 1, -1, this.a0, 0, null, 0L, this.Y);
        return true;
    }

    @Override // defpackage.zr3
    public final long q() {
        return this.c0 ? Long.MIN_VALUE : 0L;
    }

    @Override // defpackage.jd2
    public final void g() {
    }

    @Override // defpackage.jd2
    public final void j(long j) {
    }

    @Override // defpackage.zr3
    public final void t(long j) {
    }

    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        return j;
    }
}
