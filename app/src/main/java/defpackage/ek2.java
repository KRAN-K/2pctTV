package defpackage;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ek2 implements ActionProvider.VisibilityListener {
    public ze1 a;
    public final ActionProvider b;

    public ek2(hk2 hk2Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ze1 ze1Var = this.a;
        if (ze1Var != null) {
            zj2 zj2Var = ((dk2) ze1Var.S).e0;
            zj2Var.Y = true;
            zj2Var.p(true);
        }
    }
}
