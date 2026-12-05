package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bv0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ dv0 R;

    public bv0(dv0 dv0Var) {
        this.R = dv0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dv0 dv0Var = this.R;
        Dialog dialog = dv0Var.U0;
        if (dialog != null) {
            dv0Var.onDismiss(dialog);
        }
    }
}
