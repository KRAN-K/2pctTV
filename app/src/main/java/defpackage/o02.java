package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o02 implements rz, iu2 {
    public final /* synthetic */ f40 R;

    public /* synthetic */ o02(f40 f40Var) {
        this.R = f40Var;
    }

    @Override // defpackage.iu2
    public void b() {
        this.R.p(null);
    }

    @Override // defpackage.rz
    public void o(mz mzVar, Throwable th) {
        this.R.resumeWith(o56.a(th));
    }

    @Override // defpackage.rz
    public void z(mz mzVar, tl3 tl3Var) {
        boolean zF = tl3Var.a.f();
        f40 f40Var = this.R;
        if (!zF) {
            f40Var.resumeWith(o56.a(new sp1(tl3Var)));
            return;
        }
        Object obj = tl3Var.b;
        if (obj != null) {
            f40Var.resumeWith(obj);
            return;
        }
        dk3 dk3VarK = mzVar.k();
        dk3VarK.getClass();
        Object objCast = gw1.class.cast(dk3VarK.e.get(gw1.class));
        xv1.c(objCast);
        gw1 gw1Var = (gw1) objCast;
        f40Var.resumeWith(o56.a(new r02("Response from " + gw1Var.a.getName() + '.' + gw1Var.c.getName() + " was null but response body type was declared as non-null")));
    }
}
