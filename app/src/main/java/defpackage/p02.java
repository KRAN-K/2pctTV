package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p02 implements rz, qu2, mu2 {
    public final /* synthetic */ f40 R;

    public /* synthetic */ p02(f40 f40Var) {
        this.R = f40Var;
    }

    @Override // defpackage.rz
    public void o(mz mzVar, Throwable th) {
        this.R.resumeWith(o56.a(th));
    }

    @Override // defpackage.mu2
    public void onComplete(g94 g94Var) {
        Exception excI = g94Var.i();
        if (excI != null) {
            this.R.resumeWith(o56.a(excI));
        } else if (((pi6) g94Var).d) {
            this.R.p(null);
        } else {
            this.R.resumeWith(g94Var.j());
        }
    }

    @Override // defpackage.qu2
    public void onFailure(Exception exc) {
        this.R.resumeWith(o56.a(exc));
    }

    @Override // defpackage.rz
    public void z(mz mzVar, tl3 tl3Var) {
        this.R.resumeWith(tl3Var);
    }
}
