package defpackage;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pd implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pd(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() {
        switch (this.a) {
            case 0:
                ((xd) this.b).F();
                break;
            case 1:
                ((g92) this.b).a();
                break;
            case 2:
                bf1 bf1Var = (bf1) this.b;
                xv1.f(bf1Var, "$onBackInvoked");
                bf1Var.invoke();
                break;
            default:
                ((Runnable) this.b).run();
                break;
        }
    }
}
