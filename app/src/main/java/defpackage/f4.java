package defpackage;

import android.content.Context;
import android.view.View;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f4 extends kk2 {
    public final /* synthetic */ int l = 0;
    public final /* synthetic */ k4 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(k4 k4Var, Context context, zj2 zj2Var, View view) {
        super(context, zj2Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = k4Var;
        this.f = 8388613;
        m35 m35Var = k4Var.o0;
        this.h = m35Var;
        ik2 ik2Var = this.i;
        if (ik2Var != null) {
            ik2Var.h(m35Var);
        }
    }

    @Override // defpackage.kk2
    public final void c() {
        switch (this.l) {
            case 0:
                k4 k4Var = this.m;
                k4Var.l0 = null;
                k4Var.p0 = 0;
                super.c();
                break;
            default:
                k4 k4Var2 = this.m;
                zj2 zj2Var = k4Var2.T;
                if (zj2Var != null) {
                    zj2Var.c(true);
                }
                k4Var2.k0 = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(k4 k4Var, Context context, t24 t24Var, View view) {
        super(context, t24Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = k4Var;
        if ((t24Var.r0.o0 & 32) != 32) {
            View view2 = k4Var.a0;
            this.e = view2 == null ? (View) k4Var.Y : view2;
        }
        m35 m35Var = k4Var.o0;
        this.h = m35Var;
        ik2 ik2Var = this.i;
        if (ik2Var != null) {
            ik2Var.h(m35Var);
        }
    }
}
