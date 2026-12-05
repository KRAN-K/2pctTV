package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jx implements x25 {
    public Object R = ox.p;
    public f40 S;
    public final /* synthetic */ mx T;

    public jx(mx mxVar) {
        this.T = mxVar;
    }

    public final Object a(nb1 nb1Var) throws Throwable {
        e80 e80VarN;
        e80 e80VarN2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = mx.X;
        mx mxVar = this.T;
        e80 e80Var = (e80) atomicReferenceFieldUpdater.get(mxVar);
        while (!mxVar.u()) {
            long andIncrement = mx.T.getAndIncrement(mxVar);
            long j = ox.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (e80Var.c != j2) {
                e80VarN = mxVar.n(j2, e80Var);
                if (e80VarN == null) {
                    continue;
                }
            } else {
                e80VarN = e80Var;
            }
            Object objG = mxVar.G(e80VarN, i, andIncrement, null);
            y11 y11Var = ox.m;
            if (objG == y11Var) {
                throw new IllegalStateException("unreachable");
            }
            y11 y11Var2 = ox.o;
            if (objG == y11Var2) {
                if (andIncrement < mxVar.r()) {
                    e80VarN.a();
                }
                e80Var = e80VarN;
            } else {
                if (objG != ox.n) {
                    e80VarN.a();
                    this.R = objG;
                    return Boolean.TRUE;
                }
                f40 f40VarA = d66.a(bv2.d(nb1Var));
                try {
                    this.S = f40VarA;
                    try {
                        Object objG2 = mxVar.G(e80VarN, i, andIncrement, this);
                        if (objG2 != y11Var) {
                            if (objG2 == y11Var2) {
                                if (andIncrement < mxVar.r()) {
                                    e80VarN.a();
                                }
                                e80 e80Var2 = (e80) mx.X.get(mxVar);
                                while (true) {
                                    if (mxVar.u()) {
                                        f40 f40Var = this.S;
                                        xv1.c(f40Var);
                                        this.S = null;
                                        this.R = ox.l;
                                        Throwable thO = mxVar.o();
                                        if (thO != null) {
                                            f40Var.resumeWith(o56.a(thO));
                                            break;
                                        }
                                        f40Var.resumeWith(Boolean.FALSE);
                                        break;
                                    }
                                    long andIncrement2 = mx.T.getAndIncrement(mxVar);
                                    long j3 = ox.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (e80Var2.c != j4) {
                                        e80VarN2 = mxVar.n(j4, e80Var2);
                                        if (e80VarN2 == null) {
                                        }
                                    } else {
                                        e80VarN2 = e80Var2;
                                    }
                                    Object objG3 = mxVar.G(e80VarN2, i2, andIncrement2, this);
                                    if (objG3 == ox.m) {
                                        b(e80VarN2, i2);
                                        break;
                                    }
                                    if (objG3 == ox.o) {
                                        if (andIncrement2 < mxVar.r()) {
                                            e80VarN2.a();
                                        }
                                        e80Var2 = e80VarN2;
                                    } else {
                                        if (objG3 == ox.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        e80VarN2.a();
                                        this.R = objG3;
                                        this.S = null;
                                    }
                                }
                            } else {
                                e80VarN.a();
                                this.R = objG2;
                                this.S = null;
                            }
                            f40VarA.e(Boolean.TRUE, null);
                            break;
                        }
                        b(e80VarN, i);
                        Object objT = f40VarA.t();
                        tk0 tk0Var = tk0.R;
                        return objT;
                    } catch (Throwable th) {
                        th = th;
                        f40VarA.B();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        this.R = ox.l;
        Throwable thO2 = mxVar.o();
        if (thO2 == null) {
            return Boolean.FALSE;
        }
        int i3 = kz3.a;
        throw thO2;
    }

    @Override // defpackage.x25
    public final void b(dr3 dr3Var, int i) {
        f40 f40Var = this.S;
        if (f40Var != null) {
            f40Var.b(dr3Var, i);
        }
    }
}
