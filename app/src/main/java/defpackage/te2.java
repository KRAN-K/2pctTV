package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class te2 implements View.OnClickListener {
    public final /* synthetic */ int R = 1;
    public final Object S;
    public final /* synthetic */ Object T;

    public te2(li4 li4Var) {
        this.T = li4Var;
        Context context = li4Var.a.getContext();
        CharSequence charSequence = li4Var.h;
        c4 c4Var = new c4();
        c4Var.V = 4096;
        c4Var.X = 4096;
        c4Var.c0 = null;
        c4Var.d0 = null;
        c4Var.e0 = false;
        c4Var.f0 = false;
        c4Var.g0 = 16;
        c4Var.Z = context;
        c4Var.R = charSequence;
        this.S = c4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                ue2 ue2Var = (ue2) this.T;
                we2 we2Var = ue2Var.e.g;
                tf2 tf2Var = (tf2) this.S;
                we2Var.e0 = tf2Var;
                tf2Var.l();
                ue2Var.b.setVisibility(4);
                ue2Var.c.setVisibility(0);
                break;
            default:
                li4 li4Var = (li4) this.T;
                Window.Callback callback = li4Var.k;
                if (callback != null && li4Var.l) {
                    callback.onMenuItemSelected(0, (c4) this.S);
                    break;
                }
                break;
        }
    }

    public te2(ue2 ue2Var, tf2 tf2Var) {
        this.T = ue2Var;
        this.S = tf2Var;
    }
}
