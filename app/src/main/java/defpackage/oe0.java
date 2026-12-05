package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oe0 implements z22 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ oe0(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.z22
    public final void d(d32 d32Var, q22 q22Var) {
        Window window;
        View viewPeekDecorView;
        switch (this.R) {
            case 0:
                zc zcVar = (zc) this.S;
                if (q22Var == q22.ON_STOP && (window = zcVar.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                zc zcVar2 = (zc) this.S;
                if (q22Var == q22.ON_DESTROY) {
                    zcVar2.S.T = null;
                    if (!zcVar2.isChangingConfigurations()) {
                        zcVar2.b().a();
                    }
                    ue0 ue0Var = zcVar2.W;
                    zc zcVar3 = ue0Var.U;
                    zcVar3.getWindow().getDecorView().removeCallbacks(ue0Var);
                    zcVar3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ue0Var);
                }
                break;
            default:
                kc2 kc2Var = (kc2) this.S;
                if (q22Var == q22.ON_START) {
                    kc2Var.c = true;
                } else if (q22Var == q22.ON_STOP) {
                    kc2Var.c = false;
                }
                break;
        }
    }
}
