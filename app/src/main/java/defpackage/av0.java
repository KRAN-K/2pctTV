package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class av0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ av0(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.R) {
            case 0:
                dv0 dv0Var = (dv0) this.S;
                Dialog dialog = dv0Var.U0;
                if (dialog != null) {
                    dv0Var.onCancel(dialog);
                }
                break;
            default:
                f40 f40Var = (f40) this.S;
                if (f40Var.a()) {
                    f40Var.resumeWith(Boolean.FALSE);
                }
                break;
        }
    }
}
