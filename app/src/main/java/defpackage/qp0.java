package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qp0 implements mz {
    public final Executor R;
    public final mz S;

    public qp0(Executor executor, mz mzVar) {
        this.R = executor;
        this.S = mzVar;
    }

    @Override // defpackage.mz
    public final void cancel() {
        this.S.cancel();
    }

    @Override // defpackage.mz
    public final void d(rz rzVar) {
        this.S.d(new t65(this, rzVar, 6));
    }

    @Override // defpackage.mz
    public final boolean f() {
        return this.S.f();
    }

    @Override // defpackage.mz
    public final dk3 k() {
        return this.S.k();
    }

    @Override // defpackage.mz
    public final mz clone() {
        return new qp0(this.R, this.S.clone());
    }
}
