package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d4 extends uc1 {
    public final /* synthetic */ int a0 = 0;
    public final /* synthetic */ View b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.b0 = actionMenuItemView;
    }

    @Override // defpackage.uc1
    public final nv3 b() {
        f4 f4Var;
        switch (this.a0) {
            case 0:
                e4 e4Var = ((ActionMenuItemView) this.b0).g0;
                if (e4Var == null || (f4Var = ((g4) e4Var).a.l0) == null) {
                    return null;
                }
                return f4Var.a();
            default:
                f4 f4Var2 = ((h4) this.b0).U.k0;
                if (f4Var2 == null) {
                    return null;
                }
                return f4Var2.a();
        }
    }

    @Override // defpackage.uc1
    public final boolean c() {
        nv3 nv3VarB;
        switch (this.a0) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.b0;
                yj2 yj2Var = actionMenuItemView.e0;
                return yj2Var != null && yj2Var.a(actionMenuItemView.b0) && (nv3VarB = b()) != null && nv3VarB.a();
            default:
                ((h4) this.b0).U.n();
                return true;
        }
    }

    @Override // defpackage.uc1
    public boolean d() {
        switch (this.a0) {
            case 1:
                k4 k4Var = ((h4) this.b0).U;
                if (k4Var.m0 != null) {
                    return false;
                }
                k4Var.f();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(h4 h4Var, h4 h4Var2) {
        super(h4Var2);
        this.b0 = h4Var;
    }
}
