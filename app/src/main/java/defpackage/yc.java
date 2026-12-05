package defpackage;

import android.view.LayoutInflater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yc implements pu2 {
    public final /* synthetic */ zc a;

    public yc(zc zcVar) {
        this.a = zcVar;
    }

    @Override // defpackage.pu2
    public final void a(ye0 ye0Var) {
        zc zcVar = this.a;
        jd jdVarL = zcVar.l();
        xd xdVar = (xd) jdVarL;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(xdVar.b0);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(xdVar);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        ((t65) zcVar.U.S).g("androidx:appcompat");
        jdVarL.e();
    }
}
