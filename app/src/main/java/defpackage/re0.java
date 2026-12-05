package defpackage;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re0 implements z22 {
    public final /* synthetic */ hu2 R;
    public final /* synthetic */ zc S;

    public /* synthetic */ re0(hu2 hu2Var, zc zcVar) {
        this.R = hu2Var;
        this.S = zcVar;
    }

    @Override // defpackage.z22
    public final void d(d32 d32Var, q22 q22Var) {
        if (q22Var == q22.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = se0.a.a(this.S);
            xv1.f(onBackInvokedDispatcherA, "invoker");
            hu2 hu2Var = this.R;
            hu2Var.e = onBackInvokedDispatcherA;
            hu2Var.e(hu2Var.g);
        }
    }
}
