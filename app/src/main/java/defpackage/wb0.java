package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wb0 extends c75 {
    public final long S;
    public final long T;
    public final boolean U;
    public final boolean V;
    public final boolean W;
    public final ArrayList X;
    public final pb4 Y;
    public ub0 Z;
    public vb0 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb0(cj2 cj2Var, long j, long j2, boolean z, boolean z2, boolean z3) {
        super(cj2Var);
        cj2Var.getClass();
        r26.c(j >= 0);
        this.S = j;
        this.T = j2;
        this.U = z;
        this.V = z2;
        this.W = z3;
        this.X = new ArrayList();
        this.Y = new pb4();
    }

    @Override // defpackage.cj2
    public final boolean canUpdateMediaItem(tc2 tc2Var) {
        cj2 cj2Var = this.R;
        return cj2Var.getMediaItem().e.equals(tc2Var.e) && cj2Var.canUpdateMediaItem(tc2Var);
    }

    @Override // defpackage.cj2
    public final jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        tb0 tb0Var = new tb0(this.R.createPeriod(aj2Var, p9Var, j), this.U, this.b0, this.c0);
        this.X.add(tb0Var);
        return tb0Var;
    }

    @Override // defpackage.c75
    public final void l(qb4 qb4Var) {
        if (this.a0 != null) {
            return;
        }
        p(qb4Var);
    }

    @Override // defpackage.lf0, defpackage.cj2
    public final void maybeThrowSourceInfoRefreshError() throws vb0 {
        vb0 vb0Var = this.a0;
        if (vb0Var != null) {
            throw vb0Var;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    public final void p(qb4 qb4Var) {
        long j;
        long j2;
        long j3;
        pb4 pb4Var = this.Y;
        qb4Var.getWindow(0, pb4Var);
        long j4 = pb4Var.p;
        ub0 ub0Var = this.Z;
        long j5 = this.T;
        ArrayList arrayList = this.X;
        if (ub0Var == null || arrayList.isEmpty() || this.V) {
            boolean z = this.W;
            j = this.S;
            if (z) {
                long j6 = pb4Var.l;
                j += j6;
                j2 = j6 + j5;
            } else {
                j2 = j5;
            }
            this.b0 = j4 + j;
            this.c0 = j5 != Long.MIN_VALUE ? j4 + j2 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                tb0 tb0Var = (tb0) arrayList.get(i);
                long j7 = this.b0;
                long j8 = this.c0;
                tb0Var.V = j7;
                tb0Var.W = j8;
            }
            j3 = j2;
        } else {
            j = this.b0 - j4;
            j3 = j5 != Long.MIN_VALUE ? this.c0 - j4 : Long.MIN_VALUE;
        }
        try {
            ub0 ub0Var2 = new ub0(qb4Var, j, j3);
            this.Z = ub0Var2;
            refreshSourceInfo(ub0Var2);
        } catch (vb0 e) {
            this.a0 = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((tb0) arrayList.get(i2)).X = this.a0;
            }
        }
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        ArrayList arrayList = this.X;
        r26.g(arrayList.remove(jd2Var));
        this.R.releasePeriod(((tb0) jd2Var).R);
        if (!arrayList.isEmpty() || this.V) {
            return;
        }
        ub0 ub0Var = this.Z;
        ub0Var.getClass();
        p(ub0Var.timeline);
    }

    @Override // defpackage.lf0, defpackage.fs
    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.a0 = null;
        this.Z = null;
    }
}
