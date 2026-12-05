package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y34 implements u71 {
    public final u71 a;
    public final o34 b;
    public ah2 c;

    public y34(u71 u71Var, gl0 gl0Var) {
        this.a = u71Var;
        this.b = gl0Var;
    }

    @Override // defpackage.u71
    public final u71 b() {
        return this.a;
    }

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        return this.a.d(v71Var, za1Var);
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        return this.a.f(v71Var);
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        ah2 ah2Var = this.c;
        if (ah2Var != null) {
            SparseArray sparseArray = (SparseArray) ah2Var.T;
            for (int i = 0; i < sparseArray.size(); i++) {
                q34 q34Var = ((z34) sparseArray.valueAt(i)).g;
                if (q34Var != null) {
                    q34Var.reset();
                }
            }
        }
        this.a.g(j, j2);
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        ah2 ah2Var = new ah2(w71Var, this.b);
        this.c = ah2Var;
        this.a.l(ah2Var);
    }

    @Override // defpackage.u71
    public final void release() {
        this.a.release();
    }
}
