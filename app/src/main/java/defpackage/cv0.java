package defpackage;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cv0 extends ac6 {
    public final /* synthetic */ cd1 R;
    public final /* synthetic */ dv0 S;

    public cv0(dv0 dv0Var, cd1 cd1Var) {
        this.S = dv0Var;
        this.R = cd1Var;
    }

    @Override // defpackage.ac6
    public final View f(int i) {
        cd1 cd1Var = this.R;
        if (cd1Var.g()) {
            return cd1Var.f(i);
        }
        Dialog dialog = this.S.U0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // defpackage.ac6
    public final boolean g() {
        return this.R.g() || this.S.Y0;
    }
}
